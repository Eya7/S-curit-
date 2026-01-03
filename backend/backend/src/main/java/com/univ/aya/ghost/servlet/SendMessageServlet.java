package com.univ.aya.ghost.servlet;



import com.univ.aya.ghost.db.DBConnection;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

@WebServlet("/api/messages/send")
public class SendMessageServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        Long userId = (Long) req.getSession(false).getAttribute("userId");
        String content = req.getParameter("content");

        try (Connection c = DBConnection.getConnection()) {

            PreparedStatement ps = c.prepareStatement(
                "INSERT INTO messages(sender_id, content) VALUES (?,?)");
            ps.setLong(1, userId);
            ps.setString(2, content);
            ps.executeUpdate();

            resp.getWriter().write("MESSAGE SENT");

        } catch (Exception e) {
            resp.sendError(500);
        }
    }
}
