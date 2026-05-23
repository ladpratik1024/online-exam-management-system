package com.onlineexam.system.model;

public class Role {

	private int roleid;
	private String  role;
	
	
	
	public Role(String role) {
		this.role = role;
	}
	
	public int getRoleId() {
		return roleid;
	}
	
	public String getRole() {
		return role;
	}
	
	public void setRole(String role) {
		this.role = role;
	}

	@Override
	public String toString() {
		return "Role [roleid=" + roleid + ", role=" + role + "]";
	}
	
	
}
