package com.codegnan.collections;
import java.util.*;
public class SortListStrings {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		List<String>list=new ArrayList<>();
		System.out.println("Enter Strings :");
		while(sc.hasNext()) {
			String k=sc.next();
			if(!k.matches("[a-zA-Z]+"))
				break;
			list.add(k);
		}
		System.out.println("The Elements in list are: ");
		for(String i:list)
			System.out.print(i+" ");
		Collections.sort(list);
		int count=0;
		System.out.println();
		System.out.println("The sorted list elements are: ");
		for(String st:list) {
			System.out.print(st);
			count++;
			if(count<list.size())
				System.out.print(" ");
		}
		sc.close();
	}

}
