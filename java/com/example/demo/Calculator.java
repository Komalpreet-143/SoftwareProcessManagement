package com.example.demo;

public class Calculator {

	public int add(int i, int j) {
		// TODO Auto-generated method stub
		int ans = i + j;
		return ans;
		
	}
	
	 double divide(double i, double j) {
	      // double ans= i / j;
	        //return ans;
	       // return i / j;
	       
	       //double ans=0.0;
	       if(j == 0)
	       {
	           throw new ArithmeticException("Can not divide by zero");
	       }
	       return i / j;
	    }

}
