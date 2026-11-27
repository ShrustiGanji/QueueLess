<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>QueueLess - Create Account</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css?v=20261118">
</head>
<body class="login-page">
    <main class="login-container">
        <div class="login-icon"><span>Q</span></div>
        <h1>Create Account</h1>
        <p class="login-subtitle">Create your account and experience a smarter queue.</p>
        <form action="${pageContext.request.contextPath}/register" method="post">
            <div class="form-group">
                <label for="name">Full Name</label>
                <input type="text" id="name" name="name" placeholder="Enter your full name" autocomplete="name" required>
            </div>
            <div class="form-group">
                <label for="email">Email Address</label>
                <input type="email" id="email" name="email" placeholder="Enter your email" autocomplete="email" required>
            </div>
            <div class="form-group">
                <label for="password">Password</label>
                <input type="password" id="password" name="password" placeholder="Create a password" autocomplete="new-password" required>
            </div>
            <button type="submit" class="login-button">Create Account</button>
        </form>
        <p class="register-link">Already have an account? <a href="${pageContext.request.contextPath}/login.jsp">Login</a></p>
    </main>
</body>
</html>
