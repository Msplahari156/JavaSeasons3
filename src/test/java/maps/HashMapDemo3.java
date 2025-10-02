package maps;

import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Set;

public class HashMapDemo3 {

	public static void main(String[] args) {
		
		HashMap<String,String> hMap=new HashMap<String,String>(); 
		//key value datatypes we give wrapper classes ,String is wrapper class 
		hMap.put("Manager","priya");
		hMap.put("Developer","lahari");
		hMap.put("Tester","sri");
		hMap.put("devops","priyanka");
		hMap.put("scrum master","priyanka");
		
		Set<Entry<String,String>> entries=hMap.entrySet();  //set of entries are returned
		
		for(Entry<String,String>  temp:entries) 
		{
			System.out.println(temp.getKey()+"----"+temp.getValue());	
		}
		
		System.out.println("Manager is "+hMap.get("Manager"));
		//get(key) returns the value of the key
		//hashmap.get() is calling way
		
	}

}
