package com.codegnan.collections;

import java.util.Comparator;

public class MyComparator implements Comparator{
//public int compare(Object o1, Object o2) {
//	Integer obj1=(Integer)o1;
//	Integer obj2=(Integer)02;
////	if(obj1 < obj2) {
////		return 100;
////	}else {
////		if(obj1 > obj2) {
////			return -1;
////		}else {
////			return 0;
////		}
////	}
//	return obj2.compareTo(obj1);
//}
public int compare(Object n1, Object n2) {
	String s1=n1.toString();
	String s2=n2.toString();
	return s1.compareTo(s2);
}
}