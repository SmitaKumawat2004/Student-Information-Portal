package com.user.backend.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.user.backend.dto.UserDTO;
import com.user.backend.util.DBUtil;

public class UserDAO {
	
	private final String INSERT_DATA = "insert into user(name, email, age, mobileNo, password) value (?, ?, ?, ?, ?)";
    private final String UPDATE_DATA = "update user set name=?, email=?, age=?, mobileNo=? where id=?";
    private final String DELETE_DATA = "delete from user where id=?";
    private final String FIND_BY_ID = "select * from user where id=?";
    private final String FIND_BY_MOBILENO = "select * from user where mobileNo=?";
    private final String FIND_BY_USERNAME_PASS = "select * from user where (email=? or mobileNo=?) and password=?";
    private final String FIND_ALL = "select * from user";
    
    		
    
	private DBUtil dbUtil;
	
	public UserDAO(DBUtil dbUtil) {
		this.dbUtil = dbUtil;
	}
	
	public int save(UserDTO userDTO) throws ClassNotFoundException, SQLException {
		Connection connection = null;
		PreparedStatement pstmt = null;
		int count;
		try {
					
			 connection = dbUtil.getConnection();
			
		     pstmt = connection.prepareStatement(INSERT_DATA);
		     pstmt.setString(1, userDTO.getName());
		     pstmt.setString(2, userDTO.getEmail());
		     pstmt.setInt(3, userDTO.getAge());
		     pstmt.setString(4, userDTO.getMobileNumber());
		     pstmt.setString(5, userDTO.getPassword());
		
		     count = pstmt.executeUpdate();
		} catch (Exception e) {
			throw e;
		} finally {
		     dbUtil.close(connection, pstmt, null);
		}
		     return count;
	   }
	
	public int update(UserDTO userDTO) throws ClassNotFoundException, SQLException {
		Connection connection = null;
		PreparedStatement pstmt = null;
		int count;
		try {
			 connection = dbUtil.getConnection();
			 
			 pstmt = connection.prepareStatement(UPDATE_DATA);
		     pstmt.setString(1, userDTO.getName());
		     pstmt.setString(2, userDTO.getEmail());
		     pstmt.setInt(3, userDTO.getAge());
		     pstmt.setString(4, userDTO.getMobileNumber());
		     pstmt.setInt(5, userDTO.getId());
		
		     count = pstmt.executeUpdate();

		} catch (Exception e) {
			throw e;
		} finally {
		     dbUtil.close(connection, pstmt, null);
		}
		     return count;
	   }
	
	
	public int deleteById(int id) throws ClassNotFoundException, SQLException {
		Connection connection = null;
		PreparedStatement pstmt = null;
		int count;
		try {
			 connection = dbUtil.getConnection();
			 
			 pstmt = connection.prepareStatement(DELETE_DATA);
			 pstmt.setInt(1, id);
		    
		     count = pstmt.executeUpdate();

		} catch (Exception e) {
			throw e;
		} finally {
		     dbUtil.close(connection, pstmt, null);
		}
		     return count;
	   }
	
	public UserDTO findById(int id) throws ClassNotFoundException, SQLException {
		Connection connection = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		UserDTO userDTO = null;
		
		try {
			 connection = dbUtil.getConnection();
			 
			 pstmt = connection.prepareStatement(FIND_BY_ID);
			 pstmt.setInt(1, id);
		    rs = pstmt.executeQuery();
		    
		    if(rs.next()) {
		    	userDTO = new UserDTO();
		    	userDTO.setId(rs.getInt("id"));
		    	userDTO.setName(rs.getString("name"));
		    	userDTO.setAge(rs.getInt("age"));;
		    	userDTO.setEmail(rs.getString("email"));
		    	userDTO.setMobileNumber(rs.getString("mobileNo"));
		    }

		} catch (Exception e) {
			throw e;
		} finally {
		     dbUtil.close(connection, pstmt, rs);
		}
		     return userDTO;
	   }
	
	public UserDTO findByMobileNo(String mobileNo) throws ClassNotFoundException, SQLException {
		Connection connection = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		UserDTO userDTO = null;
		
		try {
			 connection = dbUtil.getConnection();
			 
			 pstmt = connection.prepareStatement(FIND_BY_MOBILENO);
			 pstmt.setString(1, mobileNo);
		    rs = pstmt.executeQuery();
		    
		    if(rs.next()) {
		    	userDTO = new UserDTO();
		    	userDTO.setId(rs.getInt("id"));
		    	userDTO.setName(rs.getString("name"));
		    	userDTO.setAge(rs.getInt("age"));;
		    	userDTO.setEmail(rs.getString("email"));
		    	userDTO.setMobileNumber(rs.getString("mobileNo"));
		    }

		} catch (Exception e) {
			throw e;
		} finally {
		     dbUtil.close(connection, pstmt, rs);
		}
		     return userDTO;
	   }
	
	public UserDTO findByUsernamePassword(String username, String password) throws ClassNotFoundException, SQLException {
		Connection connection = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		UserDTO userDTO = null;
		
		try {
			 connection = dbUtil.getConnection();
			 
			 pstmt = connection.prepareStatement(FIND_BY_USERNAME_PASS);
			 pstmt.setString(1, username);
			 pstmt.setString(2, username);
			 pstmt.setString(3, password);

		    rs = pstmt.executeQuery();
		    
		    if(rs.next()) {
		    	userDTO = new UserDTO();
		    	userDTO.setId(rs.getInt("id"));
		    	userDTO.setName(rs.getString("name"));
		    	userDTO.setAge(rs.getInt("age"));;
		    	userDTO.setEmail(rs.getString("email"));
		    	userDTO.setMobileNumber(rs.getString("mobileNo"));
		    	userDTO.setPassword(rs.getString("password"));
		    }

		} catch (Exception e) {
			throw e;
		} finally {
		     dbUtil.close(connection, pstmt, rs);
		}
		     return userDTO;
	   }
	
	public List<UserDTO> findAll() throws ClassNotFoundException, SQLException {
		Connection connection = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		List<UserDTO> userDTOList = new ArrayList<>();
		
		try {
			 connection = dbUtil.getConnection();
			 
			 pstmt = connection.prepareStatement(FIND_ALL);
			 
		    rs = pstmt.executeQuery();
		    
		    while(rs.next()) {
		    	UserDTO userDTO = new UserDTO();
		    	userDTO = new UserDTO();
		    	userDTO.setId(rs.getInt("id"));
		    	userDTO.setName(rs.getString("name"));
		    	userDTO.setAge(rs.getInt("age"));;
		    	userDTO.setEmail(rs.getString("email"));
		    	userDTO.setMobileNumber(rs.getString("mobileNo"));
		    	userDTOList.add(userDTO);
		    }

		} catch (Exception e) {
			throw e;
		} finally {
		     dbUtil.close(connection, pstmt, rs);
		}
		     return userDTOList;
	   }
	
	

	
	
}
