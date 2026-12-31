<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Update Patient Details</title>
</head>
<body>
    <h2>Update Patient Details</h2>

    <c:if test="${not empty message}">
        <p style="color: green;">${message}</p>
    </c:if>
    <c:if test="${not empty error}">
        <p style="color: red;">${error}</p>
    </c:if>

    <form action="update" method="post">
        <table>
            <tr>
                <td>Token:</td>
                <td><input type="number" name="token" required /></td>
            </tr>
            <tr>
                <td>Patient Name:</td>
                <td><input type="text" name="patientname" required /></td>
            </tr>
            <tr>
                <td>Age:</td>
                <td><input type="number" name="age" required /></td>
            </tr>
            <tr>
                <td>Phone No:</td>
                <td><input type="text" name="phoneno" required /></td>
            </tr>
            <tr>
                <td>Problem:</td>
                <td><input type="text" name="problem" required /></td>
            </tr>
            <tr>
                <td>Doctor Name:</td>
                <td><input type="text" name="doctorname" required /></td>
            </tr>
            <tr>
                <td>Timing:</td>
                <td><input type="text" name="timing" required /></td>
            </tr>
            <tr>
                <td colspan="2"><button type="submit">Update</button></td>
            </tr>
        </table>
    </form>
</body>
</html>
