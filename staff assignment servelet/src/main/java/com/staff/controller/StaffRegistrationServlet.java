package com.staff.controller;

import com.staff.model.Staffmodel;
import com.staff.service.StaffService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/register")
public class StaffRegistrationServlet extends HttpServlet {
    private final StaffService staffService = new StaffService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Staffmodel staff = new Staffmodel();
        staff.setStaffId(req.getParameter("staffId"));
        staff.setStaffName(req.getParameter("staffName"));
        staff.setStaffRole(req.getParameter("staffRole"));
        staff.setStaffPassword(req.getParameter("staffPassword"));
        staff.setStaffEmail(req.getParameter("staffEmail"));

        String result = staffService.registerStaff(staff);

        resp.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = resp.getWriter()) {
            out.println("<!DOCTYPE html><html><head><title>Registration Result</title></head><body>");
            out.println("<h2>" + result + "</h2>");
            out.println("<p><a href='register.html'>Back to Registration</a> | <a href='login.html'>Go to Login</a></p>");
            out.println("</body></html>");
        }
    }
}
