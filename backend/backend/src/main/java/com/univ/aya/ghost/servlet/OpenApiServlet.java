package com.univ.aya.ghost.servlet;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/api/openapi")
public class OpenApiServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        resp.setContentType("application/json");

        String json =
            "{\n" +
            "  \"openapi\": \"3.0.0\",\n" +
            "  \"info\": {\n" +
            "    \"title\": \"Ghost Backend API\",\n" +
            "    \"version\": \"1.0.0\",\n" +
            "    \"description\": \"API du projet Ghost in the Browser\"\n" +
            "  },\n" +
            "  \"servers\": [\n" +
            "    { \"url\": \"/backend\", \"description\": \"Tomcat context path\" }\n" +
            "  ],\n" +
            "  \"paths\": {\n" +

            // ---------- LOGIN ----------
            "    \"/api/login\": {\n" +
            "      \"post\": {\n" +
            "        \"summary\": \"Authentification utilisateur\",\n" +
            "        \"description\": \"Crée une session utilisateur\",\n" +
            "        \"requestBody\": {\n" +
            "          \"required\": true,\n" +
            "          \"content\": {\n" +
            "            \"application/x-www-form-urlencoded\": {\n" +
            "              \"schema\": {\n" +
            "                \"type\": \"object\",\n" +
            "                \"required\": [\"username\", \"password\"],\n" +
            "                \"properties\": {\n" +
            "                  \"username\": { \"type\": \"string\" },\n" +
            "                  \"password\": { \"type\": \"string\", \"format\": \"password\" }\n" +
            "                }\n" +
            "              }\n" +
            "            }\n" +
            "          }\n" +
            "        },\n" +
            "        \"responses\": {\n" +
            "          \"200\": { \"description\": \"Login réussi\" },\n" +
            "          \"401\": { \"description\": \"Identifiants invalides\" }\n" +
            "        }\n" +
            "      }\n" +
            "    },\n" +

            // ---------- SEND MESSAGE ----------
            "    \"/api/messages/send\": {\n" +
            "      \"post\": {\n" +
            "        \"summary\": \"Envoyer un message\",\n" +
            "        \"description\": \"Action protégée nécessitant une session active\",\n" +
            "        \"requestBody\": {\n" +
            "          \"required\": true,\n" +
            "          \"content\": {\n" +
            "            \"application/x-www-form-urlencoded\": {\n" +
            "              \"schema\": {\n" +
            "                \"type\": \"object\",\n" +
            "                \"required\": [\"content\"],\n" +
            "                \"properties\": {\n" +
            "                  \"content\": { \"type\": \"string\" }\n" +
            "                }\n" +
            "              }\n" +
            "            }\n" +
            "          }\n" +
            "        },\n" +
            "        \"responses\": {\n" +
            "          \"200\": { \"description\": \"Message envoyé\" },\n" +
            "          \"401\": { \"description\": \"Utilisateur non authentifié\" }\n" +
            "        }\n" +
            "      }\n" +
            "    }\n" +

            "  }\n" +
            "}";

        resp.getWriter().write(json);
    }
}
