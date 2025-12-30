<%@page import="java.util.List"%>
<%@page import="com.user.backend.dto.UserDTO" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
   <link rel="stylesheet" href="home.css">
<meta charset="UTF-8">
<title>Home Page</title>
</head>
<body>
     <div class="container">
     <%
     if (request.getAttribute("loginUserDTO") != null){
     UserDTO userdto = (UserDTO) request.getAttribute("loginUserDTO");
     %>
     <h1>
      Welcome
      <%=userdto.getName()%>....
      </h1>
      <%
      }
      %>
      </div>
      
      <form action="userServlet" method="get">
        <input type="hidden" name="task" value="findByMobileNo"/>
        <table>
            <tr>
              <td><input type="text" name="mobileNumber" placeholder="Mobile Number"/></td>
              <td><input type="submit" name="Find" value="Find"/></td>
            </tr>
        </table >
      </form>
      <h1>OR</h1>
      <form action="userServlet" method="get">
        <input type="hidden" name="task" value="findAll"/>
        <table>
            <tr>
              <td><input type="submit" name="Find All" value="Find All"/></td>
            </tr>
        </table>
      </form>
      <table>
          <tr>
             <th>#</th>
             <th>Name</th>
             <th>Email</th>
             <th>Mobile</th>
             <th>Action</th>
          <tr> 
          
            <%
            if (request.getAttribute("userDTO") != null){
                UserDTO userDTO = (UserDTO) request.getAttribute("userDTO");
            %> 
            
           <tr>
              <td><%=userDTO.getId()%></td>
              <td><%=userDTO.getName()%></td>
              <td><%=userDTO.getEmail()%></td>
              <td><%=userDTO.getMobileNumber()%></td>
              <td><form action="userServlet" method="get">
                <input type="hidden" name="task" value="findById">
                <input type="hidden" name="userId" value="<%=userDTO.getId()%>">
                <input type="submit" name="Edit" value="Edit">
              </form>
              
              <form action="userServlet" method="get">
                <input type="hidden" name="task" value="deleteById">
                <input type="hidden" name="userId" value="<%=userDTO.getId()%>">
                <input type="submit" name="Delete" value="Delete">
              </form></td>
           
           <tr>
              <%
              }
              %>
              
              <%
              if(request.getAttribute("userDTOList") != null) {
            	  List<UserDTO> userDTOList = (List) request.getAttribute("userDTOList");
            	  for(UserDTO userDTO : userDTOList) {
              %>
              
              <tr>
                 <td><%=userDTO.getId()%></td>
                 <td><%=userDTO.getName()%></td>
                 <td><%=userDTO.getEmail()%></td>
                 <td><%=userDTO.getMobileNumber()%></td>
                 <td>
                   <form action="userServlet" method="get">
                     <input type="hidden" name="task" value="findById">
                     <input type="hidden" name="userId" value="<%=userDTO.getId()%>">
                     <input type="submit" name="Edit" value="Edit">
                   </form>
                   
                   <form action="userServlet" method="get">
                     <input type="hidden" name="task" value="deleteById">
                     <input type="hidden" name="userId" value="<%=userDTO.getId()%>">
                     <input type="submit" name="Delete" value="Delete">
                   </form>
                   
                   </td>
                   
                 <tr>
                 
                  <%
            	  }
                  } 
                  %>
            	  
        </table>

</body>
</html>