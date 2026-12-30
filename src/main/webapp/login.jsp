<html>
<body>
<h2>Staff Login</h2>
<form action="login" method="post">
    Staff ID:
    <input type="number" name="staff_id" required>
    <br><br>
    Password:
    <input type="password" name="staff_password" required>
    <br><br>
    <input type="submit" value="Login">
</form>
<h3>${msg}</h3>
<a href="registration.jsp">New Staff? Register Here</a>
</body>
</html>
