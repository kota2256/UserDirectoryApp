package com.example.service;

import java.util.List;

import com.example.model.MUser;

public interface UserService {

	// ユーザー全件取得（ページネーション用）
	public List<MUser> getUsers(int pageSize, int offset);
	
	// 総件数取得
	public int getUserCount();
}
