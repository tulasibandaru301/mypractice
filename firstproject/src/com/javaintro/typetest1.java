package com.javaintro;

import java.math.BigInteger;
import java.math.BigDecimal;

public class typetest1 {
	String name = "sweety";

	Integer i =32;
	Character c = 'F';
	Long l = 9391457654L;
	
	Float f=5.3f;
	

	BigInteger bi = new BigInteger("1005678927542");
	BigInteger bi1 = new BigInteger("10056789275427665438976");
	int bi2 =bi1.intValue();
	long bi3 = bi1.longValue();
	float bi4 = bi1.floatValue();
	byte bi5 = bi1.byteValue();
	short bi6 = bi1.shortValue();
	double bi12 = bi1.doubleValue();

	BigDecimal bd = new BigDecimal("1234567654324567890864");
	BigDecimal bd1 = new BigDecimal("1234567654324567890864");
	int bd7 =bd1.intValue();
	long bd8 = bd1.longValue();
	float bd9 = bd1.floatValue();
	byte bd10 = bd1.byteValue();
	short bd11 = bd1.shortValue();
	double bd13= bd1.doubleValue();

	

	public static void main(String[] args) {
		typetest1 t1 = new typetest1();
		System.out.println(t1.name);
		System.out.println(t1.i);
		System.out.println(t1.c);
		System.out.println(t1.l);
		System.out.println(t1.f);
		
		System.out.println("***********main method started");
		System.out.println(t1.bi);
		System.out.println(t1.bi.add(t1.bi1));
		System.out.println(t1.bi.multiply(t1.bi1));
		System.out.println(t1.bi.subtract(t1.bi1));
		System.out.println(t1.bi.divide(t1.bi1));
		System.out.println(t1.bi.mod(t1.bi1));
		
		System.out.println(t1.bi2);
		System.out.println(t1.bi3);
		System.out.println(t1.bi4);
		System.out.println(t1.bi5);
		System.out.println(t1.bi6);
		System.out.println(t1.bi12);
		
//		System.out.println(t1.bd.divide(t1.bd1));

		System.out.println("!!!!!!!!!!!!!bigdecimal");
		System.out.println(t1.bd.add(t1.bd1));
		System.out.println(t1.bd.multiply(t1.bd1));
		System.out.println(t1.bd.subtract(t1.bd1));
		System.out.println(t1.bd.divide(t1.bd1));
		System.out.println(t1.bd.divideToIntegralValue(t1.bd1));
	
		System.out.println(t1.bd7);
		System.out.println(t1.bd8);
		System.out.println(t1.bd9);
		System.out.println(t1.bd10);
		System.out.println(t1.bd11);
		System.out.println(t1.bd13);

	}

}
