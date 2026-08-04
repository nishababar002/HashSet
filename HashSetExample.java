package Set;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetExample {
	
	public static void main(String[] args) {
		
		HashSet<Integer> HS = new HashSet<>();
		
		HS.add(10);
		HS.add(20);
		HS.add(30);
		HS.add(40);
		HS.add(50);
		
		System.out.println(HS);
		
		HS.remove(1);
		System.out.println(HS);
		
		// Iterator Traversal
		Iterator<Integer> iterator = HS.iterator();
		
		while(iterator.hasNext()) {
			
			System.out.println(iterator.next());
		}
		
		System.out.println();
		
	}

}
