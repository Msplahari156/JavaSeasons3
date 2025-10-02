package maps;

import java.util.HashMap;

public class HashMapDemo1 {

	public static void main(String[] args) {
		
		HashMap<Integer,String> hMap=new HashMap<Integer,String>(); 
		//key value datatypes we give wrapper classes , we cant give int,so we use wrapper class Integer
		hMap.put(100,"priya");
		hMap.put(101,"lahari");
		hMap.put(102,"sri");
		hMap.put(103,"priyanka");
		
		System.out.println(hMap);
		
		System.out.println("priya".hashCode());
	}

}
