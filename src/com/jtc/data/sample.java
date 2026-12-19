package com.jtc.data;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class sample {

	public static void main(String[] args) {

		
		String name="Akshay";
		
		for(int i=0;i<=name.length()-1;i++) {
			
			char ch=name.charAt(i);
			
			System.out.println(ch);
		}
		
		System.out.println("\n");
		
		List<Integer>Nums=Arrays.asList(1,12,22,14,15,25,6);
		
		List<Integer>Res=Nums.stream().filter(e->Collections.frequency(Nums,e)>1).toList();
		
		System.out.println(Res);
		
		System.out.println("Sum of squares\n");
		
		int Sum=Nums.stream().mapToInt(e->e * e).sum();
		System.out.println(Sum);

		System.out.println("Starts with 1\n");
		
		
		List<Integer>Data=Nums.stream().filter(e->String.valueOf(e).startsWith("1"))
				.toList();
		
		System.out.println(Data);
		
		
		
			
	}
}
