<%@ page import="java.util.*" %>
<%@ page import="com.watercan.CartServlet" %>
<!DOCTYPE html>
<html>
<head>
  <title>Your Cart</title>
  <link rel="stylesheet" href="assets/css/styles.css">
</head>
<body>
  <h1>🛒 Your Cart</h1>
  <p>Items you’ve added will appear below:</p>
  <jsp:include page="/cart"/>
  <p><a href="index.jsp">⬅ Back to Store</a></p>
</body>
</html>

