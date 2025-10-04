<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.security.Principal" %>
<html>
<head><title>Secure JSP</title></head>
<body>
<h2>Secure JSP</h2>
<p>You are logged in as: <%= request.getUserPrincipal() != null ? request.getUserPrincipal().getName() : "anonymous" %></p>
<p><a href="/logout">Logout</a></p>
</body>
</html>
