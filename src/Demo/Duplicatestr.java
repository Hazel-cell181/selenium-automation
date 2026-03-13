package Demo;

public class Duplicatestr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String name="supriyaa";
		int l = name.length();
		
		String result="";
		for ( int i=0; i<l; i++) {
			char ch = name.charAt(i);
				if(ch != ' ') {
					result= result+ch;
				}
				 name = name.replace(ch, ' ');
		}
					
					System.out.println(result);
				}
			
		}
		


