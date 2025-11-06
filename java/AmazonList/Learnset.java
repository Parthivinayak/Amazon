package AmazonList;

import java.util.LinkedHashSet;
import java.util.Set;

public class Learnset {

	public static void main(String[] args) {
		String name ="Parthiban";
		char[] CharArray =name.toCharArray();
		Set<Character> unique=new LinkedHashSet<Character>();
		Set<Character> duplicate=new LinkedHashSet<Character>();
		for(int i=0;i<CharArray.length;i++) {
			
			boolean b= unique.add(CharArray[i]);
			if(!b) {
				duplicate.add(CharArray[i]);
			}
			
		}
 System.out.println(unique);
 System.out.println(duplicate);
	}

}
