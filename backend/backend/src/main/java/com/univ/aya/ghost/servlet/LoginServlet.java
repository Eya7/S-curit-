package com.univ.aya.ghost.servlet;

import com.univ.aya.ghost.db.DBConnection;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.mindrot.jbcrypt.BCrypt;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet("/api/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        System.out.println("=== LOGIN REQUEST RECEIVED ===");

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        System.out.println("username = " + username);
        System.out.println("password null ? " + (password == null));

        if (username == null || password == null) {
            System.out.println("❌ Missing parameters");
            resp.sendError(400, "Missing parameters");
            return;
        }

        try (Connection c = DBConnection.getConnection()) {

            System.out.println("✔ DB connection OK");

            PreparedStatement ps = c.prepareStatement(
                "SELECT id, password_hash FROM users WHERE username=?");
            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("❌ User not found");
                resp.sendError(401, "Invalid credentials");
                return;
            }

            long userId = rs.getLong("id");
            String hash = rs.getString("password_hash");

            System.out.println("🔐 Hash from DB = " + hash);
            System.out.println("🔐 Hash prefix = " +
                (hash != null && hash.length() >= 4 ? hash.substring(0, 4) : "INVALID"));

            if (hash == null || !hash.startsWith("$2")) {
                System.out.println("❌ Invalid BCrypt hash format");
                resp.sendError(500, "Invalid password hash");
                return;
            }

            System.out.println("✔ Checking password with BCrypt...");
            boolean ok = BCrypt.checkpw(password, hash);
            System.out.println("Password valid ? " + ok);

            if (!ok) {
                System.out.println("❌ Invalid password");
                resp.sendError(401, "Invalid credentials");
                return;
            }

            HttpSession session = req.getSession(true);
            session.setAttribute("userId", userId);

            System.out.println("✅ LOGIN SUCCESS userId=" + userId);
            resp.setContentType("text/plain");
            resp.getWriter().write("LOGIN OK");

        } catch (Exception e) {
            System.out.println("🔥 EXCEPTION DURING LOGIN");
            e.printStackTrace();
            resp.sendError(500, "Internal server error");
        }
    }
}
