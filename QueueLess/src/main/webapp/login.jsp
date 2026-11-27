<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>QueueLess - Login</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css?v=20261118">
</head>
<body class="login-page">
    <main class="login-container">
        <div class="login-icon"><span>Q</span></div>
        <h1>Welcome Back</h1>
        <p class="login-subtitle">Login to continue managing your queue.</p>

        <%
            String successMessage = (String) session.getAttribute("successMessage");
            if (successMessage != null) {
                session.removeAttribute("successMessage");
            }
        %>
        <% if (successMessage != null) { %>
            <div class="auth-alert auth-alert-success" role="status"><%= successMessage %></div>
        <% } %>

        <form action="${pageContext.request.contextPath}/login" method="post">
            <div class="form-group">
                <label for="email">Email Address</label>
                <input type="email" id="email" name="email" placeholder="Enter your email" autocomplete="email" required>
            </div>
            <div class="form-group">
                <label for="password">Password</label>
                <input type="password" id="password" name="password" placeholder="Enter your password" autocomplete="current-password" required>
            </div>
            <button type="submit" class="login-button">Login to QueueLess</button>
        </form>
        <p class="register-link">Don't have an account? <a href="${pageContext.request.contextPath}/register.jsp">Create account</a></p>
    </main>
</body>
</html>
