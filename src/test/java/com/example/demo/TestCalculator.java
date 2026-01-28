package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TestCalculator {
	
	@Test
	void testAddition() {
		Calculator calculator = new Calculator();
		int result = calculator.add(2, 3);
		assertEquals(5, result);
		
		
	}
	
	@Test
	   void testDivideTwoPositiveNumbers(){
	      //arrange
	       Calculator calc=new Calculator();
	      
	      //act
	      double result=calc.divide(6,2);
	      
	      //assert      
	      assertEquals(3,result);
	      
	   }
	   
	   @Test
	   void testDivideByZero(){
	       Calculator calc=new Calculator();
	       Assertions.assertThrows(ArithmeticException.class, ()->calc.divide(6, 0));
	   }

}
