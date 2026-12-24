package com.eventmanagement.DTO;

public class User {
	private int userId;
	private String userName;
	private String phone;
	private String email;
	private String password;
	
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		if(phone.length()==10)
			this.phone = phone;
		else {
			System.err.println("Mobile No should be 10 digits");
			System.exit(0);
		}
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	@Override
	public String toString() {
		return "User [ userName=" + userName + ", phone=" + phone + ", email=" + email + "]";
	}
	
	
}
