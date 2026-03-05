package com.example.repository;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.model.MUser;

@Mapper
public interface UserMapper {

	// ユーザー全件取得（ページネーション用）
	public List<MUser> findMany(
			@Param("pageSize") int pageSize, 
			@Param("offset") int offset
			);
	
	// 体重記録件数カウント
	public int countUser();
}
