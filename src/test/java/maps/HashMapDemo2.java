package maps;

import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Set;

public class HashMapDemo2 {

	public static void main(String[] args) {
		
		HashMap<Integer,String> hMap=new HashMap<Integer,String>(); 
		//key value datatypes we give wrapper classes , we cant give int,so we use wrapper class Integer
		hMap.put(100,"priya");
		hMap.put(101,"lahari");
		hMap.put(102,"sri");
		hMap.put(103,"priyanka");
		
		Set<Entry<Integer,String>> entries=hMap.entrySet();  //set of entries are returned
		
		for(Entry<Integer,String>  temp:entries) 
		{
			System.out.println(temp.getKey()+"----"+temp.getValue());	
		}
		
	}

}
