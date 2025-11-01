package com.example;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        // lập tài khoản
        if ("admin".equals(username)&&"123".equals(password)){
            //tạo session lưu tên người dùng
            HttpSession session = req.getSession();
            session.setAttribute("username", username);

            // chuyển hướng tới trang cahof mừng
            resp.sendRedirect("welcom.jsp");
        }else{
            //sai tài khoản -> báo lỗi
            req.setAttribute("errorMessage","Tên đang nhập hoặc mật khẩu sai!");
            RequestDispatcher dispatcher = req.getRequestDispatcher("login.jsp");
            dispatcher.forward(req,resp);
        }
    }
}

