package com.example.model;

import java.time.LocalDate;

import lombok.Data;

@Data
public class MUser {
	private int id;
	private String name;
	private String kana;
	private String email;
	private LocalDate birthday;
	private LocalDate joiningYear;
	private String comment;
	private String imagePath;
}
