package com.staff.controller;

import com.staff.service.StaffService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/login")
public class StaffLoginServlet extends HttpServlet {
    private final StaffService staffService = new StaffService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String staffId = req.getParameter("staffId");
        String staffPassword = req.getParameter("staffPassword");

        String result = staffService.loginStaff(staffId, staffPassword);

        resp.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = resp.getWriter()) {
            out.println("<!DOCTYPE html><html><head><title>Login Result</title></head><body>");
            out.println("<h2>" + result + "</h2>");
            out.println("<p><a href='login.html'>Back to Login</a> | <a href='register.html'>Register New Staff</a></p>");
            out.println("</body></html>");
        }
    }
}
