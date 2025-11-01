<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Đăng nhập</title>
 </head>
 <body>
    <h2>Đăng nhập hệ thống</h2>
    <form action="login" methos="post">
        Tên đăng nhập: <input type="text" name="username" required><br><br>
        Mật khẩu: <input type ="password"name = "password" required><br><br>
        <input type="submit" value="Đăng nhập">
       </form>
       <p style="color:red;">
        ${errorMessage}
        </p>
 </body>
</html>