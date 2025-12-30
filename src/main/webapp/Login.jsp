<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
 <link rel="stylesheet" href="login.css">
<meta charset="UTF-8">
<title>User Login Page</title>
</head>
<body>

     <form action="userServlet" method="post">
           <h1 class="form-title">Login Page</h1>
       <input type="hidden" name="task" value="Login"/>
        <table>
         <tr>
           <td>Username :</td>
           <td><input type="text" name="username" required></td>
         </tr>
         <tr>
           <td>Password :</td>
           <td><input type="password" name="password" required></td>
         </tr>
         <tr>
          <td></td>
          <td> <input type="submit" value="Login">
          <a href="index.html" class="home-button">Back to Home</a>
          </td>
        </tr>

     </table>
  
  </form>

</body>
</html>