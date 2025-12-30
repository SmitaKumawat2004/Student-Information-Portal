<%@page import="com.user.backend.dto.UserDTO" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" href="user-edit.css">
<meta charset="UTF-8">
<title>Edit User</title>
</head>
<body>
    <%
    if (request.getAttribute("editUserDTO") != null) {
    	UserDTO userDTO = (UserDTO) request.getAttribute("editUserDTO");
    %>
    
    <h1>Edit User</h1>
    <form action="userServlet" method="post">
        <input type="hidden" name="task" value="update"/>
        <input type="hidden" name="id" value="<%=userDTO.getId()%>"/>
        <table>
           <tr>
             <th>Name</th>
             <th><input type="text" name="name" value="<%=userDTO.getName()%>"/></th>
           </tr>
           <tr>
             <th>Email</th>
             <th><input type="text" name="email" value="<%=userDTO.getEmail()%>"/></th>
           </tr>
           <tr>
             <th>Mobile Number</th>
             <th><input type="text" name="mobileNumber" value="<%=userDTO.getMobileNumber()%>"/></th>
           </tr>
           <tr>
             <th><input type="submit" name="submit" /></th>
             <th><input type="reset" name="reset" /></th>
           </tr>
       	 </table>
    </form>
    
    <%
    }
    %>

</body>
</html>