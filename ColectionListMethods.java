/*1. boolean add(int index, Object o);

2. boolean addAll(int index, Collectio c);

3. Object get(int index);

4. Object remove(int index);

5. Object set(int index, Object new);//to replace

6. Int indexOf(Object o);

Returns index of first occurrence of "o".

7. Int lastIndexOf(Object o);

8. ListIterator listIterator();
*/
package com.codegnan.collections;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class ColectionListMethods {

	public static void main(String[] args) {
		List<String> fruits=new ArrayList<String>();
		System.out.println("----------add()--------");
		fruits.add(0,"apple");
		fruits.add(1,"banana");
		fruits.add(2,"cherry");
		System.out.println("Fruits after add() : "+fruits);
		System.out.println("----------addAll()-----------");
		List<String> moreFruits=new ArrayList<String>();
		moreFruits.add(0,"mango");
		moreFruits.add(1,"grapes");
		
		fruits.addAll(3,moreFruits);
		System.out.println("Fruits after addAll() : "+fruits);
		
		System.out.println("-----------get()------------");
		System.out.println("Fruits after get() : "+fruits.get(2));
		
		System.out.println("---------remove()---------");
		fruits.remove(1);
		System.out.println("Fruits aftre remove(1) : "+fruits);
		
		System.out.println("----------set()-----------");
		fruits.set(2, "gauva");
		
		System.out.println("----------indexOf() --------");
		System.out.println("Fruits of indexOf(grapes) : "+fruits.indexOf("grapes"));
		
		System.out.println("---------lastIndexOf()---------");
		System.out.println("Fruits of lastIndexOf(mango) : "+fruits.lastIndexOf("mango"));
		
		System.out.println("--------listIterator()-----------");
		ListIterator<String>itr=fruits.listIterator();
		while(itr.hasNext()) {
			System.out.println(itr.next()+" ");
		}
		
	}

}
