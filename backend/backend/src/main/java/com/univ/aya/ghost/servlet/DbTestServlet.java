package com.univ.aya.ghost.servlet;

import com.univ.aya.ghost.db.DBConnection;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;

@WebServlet("/dbtest")
public class DbTestServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        try (Connection c = DBConnection.getConnection()) {
            resp.getWriter().write("DB CONNECTION OK");
        } catch (Exception e) {
            e.printStackTrace();
            resp.getWriter().write("DB ERROR");
        }
    }
}
