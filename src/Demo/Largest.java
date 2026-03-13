package Demo;

public class Largest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] Number= {1,2,2,3,2,1};
		//int[] arr = null;
		int Largest= 0;
		for (int i=0;i<Number.length; i++) {
			
			if(Largest < Number [i]) {
				Largest=Number [i];
			
		}
		}
		System.out.print(Largest);
		
	}

}
