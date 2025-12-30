<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
   <link rel="stylesheet" href="message.css">

<meta charset="UTF-8">
<title>Message</title>
</head>
<body>
     <div class="container">
     <h1><%=request.getAttribute("status") %></h1>
     <h1><%=request.getAttribute("message") %></h1>
     <p>
         Click <a href="<%=request.getAttribute("redirectUrl") %>">Here</a> To Redirect
     </p>
  </div>

</body>
</html>