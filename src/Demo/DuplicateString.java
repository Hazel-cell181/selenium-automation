package Demo;

import java.util.LinkedHashSet;

import com.google.common.primitives.Chars;

public class DuplicateString {

	public static void main(String []args) {
		String duplicate = "abcadaadd";
//		 LinkedHashSet<Character> set = new LinkedHashSet<>();
//		for(int i=0; i<duplicate.length(); i++) {
//			 set.add(duplicate.charAt(i));
//		}
//		
//		for(Character ch : set)   
//            System.out.print(ch); 
		
		char[] charArray;
		for(int i=0; i<duplicate.length(); i++) {
			if(!Chars.contains(charArray, duplicate.charAt(i))) {
				charArray[i] = duplicate.charAt(i);
			}
		}
		System.out.print(charArray);
		
	}
}
