package com.blogapp.dto;

import com.blogapp.enums.Gender;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class UserDto {

	private Long id;
    private String name;
    private String email;
    private int age;
    private Gender gender;
}
