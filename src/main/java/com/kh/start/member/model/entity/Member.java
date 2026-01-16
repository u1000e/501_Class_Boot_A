package com.kh.start.member.model.entity;

import com.kh.start.member.model.vo.Password;
import com.kh.start.member.model.vo.Role;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class Member {
	private String memberId;
	private Password memberPwd;
	private String memberName;
	private Role role;
	
	public static Member createUser(String memberId, Password memberPwd, String memberName) {
		return new Member(memberId, memberPwd, memberName, Role.USER);
	}
	
	public static Member createAdmin(String memberId, Password memberPwd, String memberName) {
		return new Member(memberId, memberPwd, memberName, Role.ADMIN);
	}

}
