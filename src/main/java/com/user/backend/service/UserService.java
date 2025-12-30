package com.user.backend.service;

import java.sql.SQLException;
import java.util.List;

import com.user.backend.dao.UserDAO;
import com.user.backend.dto.UserDTO;

public class UserService {
	
	private UserDAO userDAO;
	
	public UserService(UserDAO userDAO) {
		this.userDAO = userDAO;
	}
	
	public int save(UserDTO userDTO) throws ClassNotFoundException, SQLException {
		int count = userDAO.save(userDTO);
		if(count > 0) {
			//sending welcome email
			//sending welcome sms
			//sending welcome whatsapp
		}
		return count;
	}
	
	public int update(UserDTO userDTO) throws ClassNotFoundException, SQLException {
        return userDAO.update(userDTO);
    }
	
	public int deleteById(int id) throws ClassNotFoundException, SQLException {
        return userDAO.deleteById(id);
    }
	
	public UserDTO findById(int id) throws ClassNotFoundException, SQLException {
        return userDAO.findById(id);
    }
	
	public UserDTO findByMobileNo(String mobileNo) throws ClassNotFoundException, SQLException {
        return userDAO.findByMobileNo(mobileNo);
    }
	
	public UserDTO findByUsernamePassword(String username, String password) throws ClassNotFoundException, SQLException {
        return userDAO.findByUsernamePassword(username, password);
    }
	
	public List<UserDTO> findAll() throws ClassNotFoundException, SQLException {
        return userDAO.findAll();
    }
}
