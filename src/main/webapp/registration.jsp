<html>
<body>
<h2>Staff Registration</h2>
<form action="register" method="post">
    Staff ID:
    <input type="number" name="staff_id" required>
    <br><br>
    Staff Name:
    <input type="text" name="staff_name" required>
    <br><br>
    Staff Role:
    <input type="text" name="staff_role" required>
    <br><br>
    Staff Password:
    <input type="password" name="staff_password" required>
    <br><br>
    Staff Email:
    <input type="email" name="staff_email" required>
    <br><br>
    <input type="submit" value="Register">
</form>
<h3>${msg}</h3>
<a href="login.jsp">Go to Login</a>
</body>
</html>
