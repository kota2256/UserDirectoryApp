package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.model.MUser;
import com.example.service.UserService;

@Controller
public class UserListController {

	@Autowired
	private UserService userService;
	
	@GetMapping("/userList")
	public String getUserList(Model model, @RequestParam(defaultValue = "1") int page) {
		
		//ユーザーリスト取得(ページネーション用）
		int pageSize = 3;
		List<MUser> userList = userService.getUsers(page, pageSize);
		
		// 最大ページ数の計算(ページネーション用）
		int totalCount = userService.getUserCount();
		int totalPages = (int) Math.ceil((double) totalCount / pageSize);		//Math.ceilで切り上げ
		
		// モデル格納
		model.addAttribute("userList", userList);	// ユーザーリスト
		model.addAttribute("currentPage", page);		// 今いるページ
		model.addAttribute("totalPages", totalPages);		//最大ページ数
		
		return "/userList";
	}
}
