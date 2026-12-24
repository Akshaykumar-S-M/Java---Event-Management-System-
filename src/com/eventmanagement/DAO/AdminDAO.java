package com.eventmanagement.DAO;

import com.eventmanagement.DTO.Admin;

public interface AdminDAO {
	  	public boolean registerAdmin(Admin admin);
	    public Admin getAdmin(String phone, String password);
	    public Admin getAdminById(int adminId);
}
