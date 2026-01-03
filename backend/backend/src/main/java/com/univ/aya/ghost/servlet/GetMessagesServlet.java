package com.univ.aya.ghost.servlet;

import com.univ.aya.ghost.db.DBConnection;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet("/api/messages")
public class GetMessagesServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        Long userId = (Long) req.getSession(false).getAttribute("userId");

        resp.setContentType("application/json");

        StringBuilder json = new StringBuilder("[");
        boolean first = true;

        try (Connection c = DBConnection.getConnection()) {

            PreparedStatement ps = c.prepareStatement(
                "SELECT id, content, sender_id FROM messages WHERE sender_id=? ORDER BY id DESC"
            );
            ps.setLong(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                if (!first) json.append(",");
                first = false;

                json.append("{")
                    .append("\"id\":").append(rs.getLong("id")).append(",")
                    .append("\"content\":\"")
                    .append(rs.getString("content").replace("\"", "\\\""))
                    .append("\",")
                    .append("\"senderId\":").append(rs.getLong("sender_id"))
                    .append("}");
            }

            json.append("]");
            resp.getWriter().write(json.toString());

        } catch (Exception e) {
            e.printStackTrace();
            resp.sendError(500);
        }
    }
}
