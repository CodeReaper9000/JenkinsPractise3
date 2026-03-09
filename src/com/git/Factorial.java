package com.git;

import java.math.BigInteger;

public class Factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BigInteger i = BigInteger.ONE;
		
		for(int j=1;j<100;j++)
			i = i.multiply(BigInteger.valueOf(j));
		
		System.out.println(i);
	}

}
