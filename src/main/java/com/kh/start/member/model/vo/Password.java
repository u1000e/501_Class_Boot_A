package com.kh.start.member.model.vo;

import org.springframework.security.crypto.password.PasswordEncoder;

import lombok.AllArgsConstructor;
import lombok.Getter;

//@Getter
//@AllArgsConstructor
public record Password(String password) {
	
	//private final String password;
	// 패스워드는 4자에서 12자 사이어야함
	// 요 조건을 만족하면 패스워드를 암호화해야함
	
	public static Password toEncoded(String plainPassword, PasswordEncoder encoder) {
		if(plainPassword.length() < 4 || plainPassword.length() > 12) {
			throw new IllegalArgumentException("비밀번호 길이 문제");
		}
		return new Password(encoder.encode(plainPassword));
	}
	
	public boolean matches(String rawPassword, String encodedPassword, PasswordEncoder encoder) {
		return encoder.matches(rawPassword, encodedPassword);
	}

}
