package com.promineotech;

import java.util.Random;

public class TestDemo {
	public int addPositive(int a, int b) {
		if (a <= 0|| b<= 0) {
			throw new IllegalArgumentException("Both parameters must be positive!");
		}
		return a + b;
	}
	
	//this is the stocks method 
	
	public double calculateProfitPercentage(double purchasePrice, double currentPrice) {
	    if (purchasePrice < 0) {
	        throw new IllegalArgumentException("Buying Price must be greater than zero.");
	    }
	    return ((currentPrice - purchasePrice) / purchasePrice) * 100;
	}
	
	//Mocking a class
	
	public int randomNumberSquared() {
		int value = getRandomInt();
		return value * value;
		
	}

	int getRandomInt() {

		    Random random = new Random();

		    return random.nextInt(10) + 1;
	}

}

