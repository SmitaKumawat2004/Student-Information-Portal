package com.user.backend.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.user.backend.dao.UserDAO;
import com.user.backend.dto.UserDTO;
import com.user.backend.service.UserService;
import com.user.backend.util.DBUtil;


@WebServlet("/userServlet"
		+ "")
public class userServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private UserService userService;
       
    
    public userServlet() {
        System.out.println("userServlet: Object Created..");       
    	DBUtil dbUtil = new DBUtil();
    	
		UserDAO userDAO = new UserDAO(dbUtil);
		this.userService = new UserService(userDAO);      
    }

	public void init(ServletConfig config) throws ServletException {
        System.out.println("userServlet: Init method..");       

	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        System.out.println("userServlet: doGet method..");       
        String task = request.getParameter("task");
        System.out.println("Task: " + task);
        if(task.equalsIgnoreCase("findAll")) {
        	findAll(request, response);
        } else if(task.equalsIgnoreCase("findById")) {
        	findById(request, response);
        } else if(task.equalsIgnoreCase("findByMobileNo")) {
        	findByMobileNo(request, response);
        } else if(task.equalsIgnoreCase("deleteById")) {
            	deleteById(request, response);
	    } else {
	    	System.out.println("No task matched.");
	    }
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("userServlet: doPost method..");       
        String task = request.getParameter("task");
        System.out.println("Task: " + task);
        if(task.equalsIgnoreCase("register")) {
        	save(request, response);
        } else if(task.equalsIgnoreCase("update")) {
        	update(request, response);
        } else if(task.equalsIgnoreCase("login")) {
        	findByUsernamePassword(request, response);
	    } else {
	    	System.out.println("No task matched.");
	    }
	}

	public void destroy() {
        System.out.println("userServlet: Destroy method..");       
	}
	
	private void save(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			UserDTO userDTO = new UserDTO();
			userDTO.setName(request.getParameter("username"));
			userDTO.setEmail(request.getParameter("email"));
			userDTO.setPassword(request.getParameter("password"));
			userDTO.setMobileNumber(request.getParameter("mobileNo"));
			
			int count = userService.save(userDTO);
			if(count > 0) {
				// resp | message
				System.out.println("User Created Successfully");
				request.setAttribute("message", "User Created Successfully");
				request.setAttribute("status", "Success");
				request.setAttribute("redirectUrl", "Login.jsp");
				RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
                rd.forward(request, response);
			} else {
				// resp | message
				System.out.println("Unable to create user");
				request.setAttribute("message", "Unable to create user");
				request.setAttribute("status", "error");
				request.setAttribute("redirectUrl", "Register.jsp");
				RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
                rd.forward(request, response);
			}
			
		} catch (Exception e) {
			   // resp | message
			   e.printStackTrace();
			   request.setAttribute("message", "Unable to create user due to: " + e.getMessage());
			   request.setAttribute("status", "Failed");
			   request.setAttribute("redirectUrl", "Register.jsp");
			   RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
               rd.forward(request, response);
			}
		}
	
	private void deleteById(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			int id = Integer.parseInt(request.getParameter("userId"));
			
			int count = userService.deleteById(id);
			if(count > 0) {
				System.out.println("User deleted Successfully");
				request.setAttribute("message", "User deleted Successfully");
				request.setAttribute("status", "Success");
				request.setAttribute("redirectUrl", "home.jsp");
				RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
                rd.forward(request, response);
			} else {
				System.out.println("User Not found.");
				request.setAttribute("message", "User not found");
				request.setAttribute("status", "Error");
				request.setAttribute("redirectUrl", "home.jsp");
				RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
                rd.forward(request, response);
			}
			
		} catch (Exception e) {
				e.printStackTrace();
				request.setAttribute("message", "Unable to delete user due to: " + e.getMessage());
				request.setAttribute("status", "Failed");
				request.setAttribute("redirectUrl", "home.jsp");
				RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
                rd.forward(request, response);
			}
		}
	
	private void update(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			UserDTO userDTO = new UserDTO();
			userDTO.setId(Integer.parseInt(request.getParameter("id")));
			userDTO.setName(request.getParameter("name"));
			userDTO.setEmail(request.getParameter("email"));
			userDTO.setMobileNumber(request.getParameter("mobileNumber"));
			
			int count = userService.update(userDTO);
			if(count > 0) {
				System.out.println("User updated Successfully");
				request.setAttribute("message", "User updated Successfully");
				request.setAttribute("status", "Success");
				request.setAttribute("redirectUrl", "home.jsp");
				RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
                rd.forward(request, response);
				
			} else {
				System.out.println("User not found");
				request.setAttribute("message", "User not found");
				request.setAttribute("status", "Error");
				request.setAttribute("redirectUrl", "home.jsp");
				RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
                rd.forward(request, response);
			}
			
		} catch (Exception e) {
				e.printStackTrace();
				request.setAttribute("message", "Unable to update user due to: " + e.getMessage());
				request.setAttribute("status", "Failed");
				request.setAttribute("redirectUrl", "home.jsp");
				RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
                rd.forward(request, response);
			}
		}
	
	private void findById(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			int id = Integer.parseInt(request.getParameter("userId"));
			
			UserDTO userDTO = userService.findById(id);
			if(userDTO!=null) {
				System.out.println("User found Successfully");
				System.out.println("Name: " +userDTO.getName());
				request.setAttribute("editUserDTO", userDTO);
				RequestDispatcher rd = request.getRequestDispatcher("user-edit.jsp");
                rd.forward(request, response);

			} else {
				System.out.println("User not found.");
				request.setAttribute("message", "User not found");
				request.setAttribute("status", "Error");
				request.setAttribute("redirectUrl", "home.jsp");
				RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
                rd.forward(request, response);
			}
			
		} catch (Exception e) {
				e.printStackTrace();
				request.setAttribute("message", "Unable to find user due to: " + e.getMessage());
				request.setAttribute("status", "Failed");
				request.setAttribute("redirectUrl", "home.jsp");
				RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
                rd.forward(request, response);
			}
		}
	
	private void findByMobileNo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			String mobileNo = request.getParameter("mobileNumber");
			
			UserDTO userDTO = userService.findByMobileNo(mobileNo);
			if(userDTO!=null) {
				System.out.println("User found Successfully");
				System.out.println("Name: " +userDTO.getName());
				request.setAttribute("userDTO", userDTO);
				RequestDispatcher rd = request.getRequestDispatcher("home.jsp");
                rd.forward(request, response);
			} else {
				System.out.println("No user found");
				request.setAttribute("message", "No user found");
				request.setAttribute("status", "Failed");
				request.setAttribute("redirectUrl", "home.jsp");
				RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
                rd.forward(request, response);
			}
			
		} catch (Exception e) {
				e.printStackTrace();
				request.setAttribute("message", "Unable to find user due to: " + e.getMessage());
				request.setAttribute("status", "Error");
				request.setAttribute("redirectUrl", "home.jsp");
				RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
                rd.forward(request, response);
			}
		}
	
	private void findByUsernamePassword(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			String username = request.getParameter("username");
			String password = request.getParameter("password");
			
			UserDTO userDTO = userService.findByUsernamePassword(username, password);
			// resp | data
			if(userDTO!=null) {
				System.out.println("User login successfully");
				request.setAttribute("loginUserDTO", userDTO);
				RequestDispatcher rd = request.getRequestDispatcher("home.jsp");
				rd.forward(request, response);
			} else {
			// resp | msg
				System.out.println("Wrong username or password");
				request.setAttribute("message", "Wrong username or password");
			    request.setAttribute("status", "Error");
				request.setAttribute("redirectUrl", "Login.jsp");
				RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
	            rd.forward(request, response);
			}
			
		} catch (Exception e) {
			// resp | msg
				e.printStackTrace();
				request.setAttribute("message", "Failed to login due to: " + e.getMessage());
			    request.setAttribute("status", "Error");
				request.setAttribute("redirectUrl", "Login.jsp");
				RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
	            rd.forward(request, response);
			}
		}
	
	private void findAll(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			
			List<UserDTO> userDTOList = userService.findAll();
			if(!userDTOList.isEmpty()) {
				System.out.println("User found Successfully");
				request.setAttribute("userDTOList", userDTOList);
				RequestDispatcher rd = request.getRequestDispatcher("home.jsp");
                rd.forward(request, response);
			} else {
				System.out.println("Failed to find user");
				request.setAttribute("message", "No user found");
				request.setAttribute("status", "Error");
				request.setAttribute("redirectUrl", "home.jsp");
				RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
                rd.forward(request, response);
			}
			
		} catch (Exception e) {
				e.printStackTrace();
				request.setAttribute("message", "Failed to find user due to: " + e.getMessage());
				request.setAttribute("status", "Failed");
				request.setAttribute("redirectUrl", "home.jsp");
				RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
                rd.forward(request, response);
			}
		}
	

}
