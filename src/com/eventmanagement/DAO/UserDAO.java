package com.eventmanagement.DAO;




import com.eventmanagement.DTO.User;


public interface UserDAO {
		public boolean insertUser(User u);
		public boolean updateUser(User u);
		public User getUserDetails(String phone,String password);
		public boolean deleteUser(int uid);		
}
