package com.example;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/process-form")
public class FormServlet  extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // lấy dữ liệu từ form
        String name = req.getParameter("name");
        String email = req.getParameter("email");

        // thiết lập kiểu nội dung phản hồi
        resp.setContentType("text/html;charset=UTF-8");

        PrintWriter out = resp.getWriter();
        out.println("<html><body>");
        out.println("<h2>Thông tin bạn vừa nhập:</h2>");
        out.println("<p><b>Họ tên:</b> " + name +"</p>");
        out.println("<p><b>Email: " +email+ "</p>");
        out.println("</body><html>");
    }
}
