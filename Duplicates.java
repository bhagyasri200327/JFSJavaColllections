package com.codegnan.collections;
import java.util.*;
public class Duplicates {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		List<Integer>list=new ArrayList<>();
		System.out.println("Enter the elemnets of list :");
		while(sc.hasNextInt()) {
			list.add(sc.nextInt());
		}
		for(Integer i:list) {
			System.out.println(i+" ");
		}
		List<Integer>list2=new ArrayList<>();
	  	for(Integer i:list) {
			if(!list2.contains(i))
				list2.add(i);
		}
		for(Integer j:list2) {
			System.out.print(j+" "); 
		}

	}

}
