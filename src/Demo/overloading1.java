package Demo;

public class overloading1 extends overloading {

	public static void main(String[] args) {
		
		overloading1 obj1= new overloading1();
		//int sum=obj1.add(2, 3, 1);
		//int sum= obj1.add(1, 2);
		double sum= obj1.add(1, 1.5);
		System.out.print(sum);

	}

}
