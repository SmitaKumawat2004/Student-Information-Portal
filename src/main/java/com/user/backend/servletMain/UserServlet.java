package com.user.backend.servletMain;

import java.util.List;

import com.user.backend.dao.UserDAO;
import com.user.backend.dto.UserDTO;
import com.user.backend.service.UserService;
import com.user.backend.util.DBUtil;

public class UserServlet {
	
	private UserService userService; 
	
	public UserServlet() {
		DBUtil dbUtil = new DBUtil();
		UserDAO userDAO = new UserDAO(dbUtil);
		this.userService = new UserService(userDAO);
	}
	
	public void save() {
		try {
			UserDTO userDTO = new UserDTO();
			userDTO.setName("Ram");
			userDTO.setEmail("ram@g.com");
			userDTO.setAge(20);
			userDTO.setMobileNumber("9978450012");
			
			int count = userService.save(userDTO);
			if(count > 0) {
				System.out.println("User Created Successfully");
			} else {
				System.out.println("Failed to create user");
			}
			
		} catch (Exception e) {
				e.printStackTrace();
			}
		}
	
	public void deleteById() {
		try {
			int id = 19;
			
			int count = userService.deleteById(id);
			if(count > 0) {
				System.out.println("User deleted Successfully");
			} else {
				System.out.println("Failed to delete user");
			}
			
		} catch (Exception e) {
				e.printStackTrace();
			}
		}
	
	public void update() {
		try {
			UserDTO userDTO = new UserDTO();
			userDTO.setId(2);
			userDTO.setName("Shyam");
			userDTO.setEmail("shyam@g.com");
			userDTO.setAge(29);
			userDTO.setMobileNumber("9965239921");
			
			int count = userService.update(userDTO);
			if(count > 0) {
				System.out.println("User updated Successfully");
			} else {
				System.out.println("Failed to update user");
			}
			
		} catch (Exception e) {
				e.printStackTrace();
			}
		}
	
	public void findById() {
		try {
			int id = 5;
			
			UserDTO userDTO = userService.findById(id);
			if(userDTO!=null) {
				System.out.println("User found Successfully");
				System.out.println("Name: " +userDTO.getName());

			} else {
				System.out.println("Failed to find user");
			}
			
		} catch (Exception e) {
				e.printStackTrace();
			}
		}
	
	public void findByMobileNo() {
		try {
			String mobileNo = "9956723459";
			
			UserDTO userDTO = userService.findByMobileNo(mobileNo);
			if(userDTO!=null) {
				System.out.println("User found Successfully");
				System.out.println("Name: " +userDTO.getName());

			} else {
				System.out.println("Failed to find user");
			}
			
		} catch (Exception e) {
				e.printStackTrace();
			}
		}
	
	public void findByUsernamePassword() {
		try {
			String username = "sk@gmail.com";
			String password =  "abc123";
			
			UserDTO userDTO = userService.findByUsernamePassword(username, password);
			if(userDTO!=null) {
				System.out.println("User found Successfully");
				System.out.println("Name: " +userDTO.getName());

			} else {
				System.out.println("Failed to find user");
			}
			
		} catch (Exception e) {
				e.printStackTrace();
			}
		}
	
	public void findAll() {
		try {
			
			List<UserDTO> userDTOList = userService.findAll();
			if(!userDTOList.isEmpty()) {
				System.out.println("User found Successfully");
				for(UserDTO userDTO : userDTOList) {
				System.out.println("Name: " +userDTO.getName());
				}

			} else {
				System.out.println("Failed to find user");
			}
			
		} catch (Exception e) {
				e.printStackTrace();
			}
		}
	
	  public static void main(String[] args) {
		  UserServlet servlet = new UserServlet();
//		  servlet.save();
//		  servlet.update();
//		  servlet.deleteById();
//		  servlet.findById();
//		  servlet.findByMobileNo();
        servlet.findByUsernamePassword();
//     	  servlet.findAll();                                             
	  }
}


