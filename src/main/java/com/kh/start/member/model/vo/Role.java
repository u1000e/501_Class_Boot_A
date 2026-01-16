package com.kh.start.member.model.vo;

public record Role(String value) {
	public static final Role USER = new Role("ROLE_USER");
	public static final Role ADMIN = new Role("ROLE_ADMIN");
	
	public boolean isAdmin() {
		return "ROLE_ADMIN".equals(value);
	}
	

}
