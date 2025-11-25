package com.codegnan.collections;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class CollectionMethodsDemo {

	public static void main(String[] args) {
		Collection<String> fruits=new ArrayList<String>();
		System.out.println("----------add--------");
		fruits.add("apple");
		fruits.add("banana");
		fruits.add("cherry");
		System.out.println("Fruits after add() : "+fruits);
		System.out.println("----------addAll()-----------");
		Collection<String> moreFruits=new ArrayList<String>();
		moreFruits.add("mango");
		moreFruits.add("grapes");
		
		fruits.addAll(moreFruits);
		System.out.println("Fruits after addAll() : "+fruits);
		
		System.out.println("---------remove---------");
		fruits.remove("banana");
		System.out.println("Fruits aftre remove(banana) : "+fruits);
		
		System.out.println("----------removeAll()-----------");
		Collection<String> removeList=new ArrayList<String>();
		removeList.add("mango");
		removeList.add("cherry");
		fruits.removeAll(removeList);
		System.out.println("Fruits after removeAll(mango, cherry) : "+fruits);
		
		System.out.println("----------retainAll() --------");
		Collection<String>retainList=new ArrayList<String>();
		retainList.add("apple");
		retainList.add("grape");
		fruits.retainAll(retainList);
		System.out.println("Fruits after retainAll : "+fruits);
		
		System.out.println("-----contains()--------");
		System.out.println("contains apple ? "+fruits.contains("apple"));
		System.out.println("contains banana ? "+fruits.contains("banana"));
		
		System.out.println("-----------containsAll()-------------");
		Collection<String> checkList=new ArrayList<String>();
		checkList.add("apple");
		checkList.add("grape");
		System.out.println("Contains All(apple, grape) ? "+fruits.containsAll(checkList));// returns true is all the elements are present in list.
		
		System.out.println("---------size()-------");
		System.out.println("Numbe of fruits :"+fruits.size());
		
		System.out.println("----------isEmpty()------------");
		System.out.println("is collection Empty ? "+fruits.isEmpty());
		
		System.out.println("-------toArray()----------");
		Object[] fruitArray=fruits.toArray();
		System.out.println("Fruits as array : ");
		for(int i=0;i<fruitArray.length;i++) {
			System.out.println("FruitArray["+i+"] : "+i);
		}
		System.out.println("--------iterator()-----------");
		Iterator<String>itr=fruits.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next()+" ");
		}
		System.out.println("------clear()----------");
		fruits.clear();
		System.out.println("fruits after clear ? "+fruits);
		System.out.println("is collection Empty after clear() ? "+fruits.isEmpty());
		
	}

}
