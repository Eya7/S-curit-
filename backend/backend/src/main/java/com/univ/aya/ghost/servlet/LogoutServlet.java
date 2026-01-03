package com.univ.aya.ghost.servlet;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/api/logout")
public class LogoutServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        if (req.getSession(false) != null) {
            req.getSession(false).invalidate();
        }

        resp.setContentType("text/plain");
        resp.getWriter().write("LOGGED OUT");
    }
}
