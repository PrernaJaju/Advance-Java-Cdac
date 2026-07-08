package com.app;

public class Human {
	private Heart heart;
	
	public Human() {	
	}
	
	public Human(Heart heart) {	
		System.out.println("In para consturctor of human");
		this.heart=heart;
		}
//	
//	public void setHeart(Heart heart) {
//		System.out.println("setter of heart!");
//		this.heart=heart;
//	}
//	
	public void pump() {
		if(heart!=null) {
			heart.pumping();
		}
		else {
			System.out.println("You are Dead!");
		}
	}
	
}
