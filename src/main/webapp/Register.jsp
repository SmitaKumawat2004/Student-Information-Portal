<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
 <link rel="stylesheet" href="login.css">
<meta charset="UTF-8">
<title>User Register Page</title>
</head>
<body>
  
    <form action="userServlet" method="post">
      <h1 class="form-title">Register Page</h1>
    <input type="hidden" name="task" value="register">
    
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
         <td>Email :</td>
         <td><input type="email" name="email" required></td>
       </tr>
       <tr>
         <td>MobileNo :</td>
         <td><input type="number" name="mobileNo" required></td>
       </tr>
       <tr>
         <td></td>
         <td> <input type="submit" value="Register">
         <a href="index.html" class="home-button">Back to Home</a>
         </td>
       </tr>

     </table>
  
  </form>

</body>
</html>