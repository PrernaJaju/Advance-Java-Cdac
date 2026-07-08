package com.app.aopdemo.dao;

import org.springframework.stereotype.Component;

@Component
public class UserDao {
	public void addAccount(int i , int b) {
		System.out.println("Adding User Account!!");
	}
	
	public void doWork(String uname , String pwd) {
		System.out.println("In do work of User Dao");
	}
}
