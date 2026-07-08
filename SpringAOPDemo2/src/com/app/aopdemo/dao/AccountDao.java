package com.app.aopdemo.dao;

import org.springframework.stereotype.Component;

@Component
public class AccountDao {
	
	public void addAccount() {
		System.out.println("Adding Account!!");
	}
	
	public void doWork() {
		System.out.println("In do work of Account Dao");
	}

}
