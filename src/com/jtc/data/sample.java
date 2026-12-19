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
		
		List<Integer>Nums=Arrays.asList(1,2,2,4,5,5,6);
		
		List<Integer>Res=Nums.stream().filter(e->Collections.frequency(Nums,e)>1).toList();
		
		System.out.println(Res);
		
		
		
		
		
		
			
	}
}
