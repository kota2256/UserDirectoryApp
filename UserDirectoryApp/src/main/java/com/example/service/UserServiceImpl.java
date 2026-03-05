package com.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.model.MUser;
import com.example.repository.UserMapper;

@Service
public class UserServiceImpl implements UserService {
	@Autowired
	private UserMapper mapper;
	
	// ユーザー全件取得（ページネーション用）
	public List<MUser> getUsers(int page, int pageSize) {
		int offset = (page - 1) * pageSize;
		return mapper.findMany(pageSize, offset);
	}
		
	// 総件数取得
	public int getUserCount() {
		return mapper.countUser();
	}
}
