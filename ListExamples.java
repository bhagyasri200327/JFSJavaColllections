package com.codegnan.collections;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Vector;
//import java.util.Stack;
//import java.util.Vector;

public class ListExamples {

	public static void main(String[] args) {
//		Vector<Student> stu=new Vector<Student>();
//		List<Student> stu=new LinkedList<Student>();
		ArrayList<Student> stu=new ArrayList<Student>();
//		Stack<Student> stu2=new Stack<Student>();
		stu.add(new Student(1,"HEMA",22));
		stu.add(new Student(2,"NIHA",21));
		stu.add(new Student(3,"VINNS",21));
		stu.add(new Student(4,"SNEHA",22));
		System.out.println(stu);
		stu.addFirst(new Student(5,"CHARAN",23));
        System.out.println(stu);
        stu.addLast(new Student(6,"MANUU",23));
        System.out.println(stu);
        
        System.out.println();
        System.out.println("----------enumeration----------");
        Vector<Student> stu_vec=new Vector<Student>(stu);
        Enumeration<Student> e=stu_vec.elements();
        while(e.hasMoreElements()) {
        	Student s=e.nextElement();
        	System.out.println(s);
        }
        System.out.println();
        System.out.println("-----------using iterator-----------");
        Iterator<Student> itr=stu.iterator();
        while(itr.hasNext()) {
        	Student s1=itr.next();
        	System.out.println(s1);
        }
	}

}