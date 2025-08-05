<!-- login.jsp -->
<%@ page session="false" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Login</title>
</head>
<body>
    <h2>Admin Login</h2>
    <form action="login" method="post">
        <label>Username:</label><br>
        <input type="text" name="username" required><br><br>
        <label>Password:</label><br>
        <input type="password" name="password" required><br><br>
        <input type="submit" value="Login">
    </form>

    <% 
        String error = request.getParameter("error");
        if ("invalid".equals(error)) {
    %>
        <p style="color:red;">Invalid username or password</p>
    <% } %>
</body>
</html>
