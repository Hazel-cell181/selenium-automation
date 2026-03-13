package Demo;

public class programTable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*int table=5;
		
		for ( int i=1; i<=10;i++)
		{
			System.out.println(table+ " * " + i +"= "+table*i);
		}*/
		
		
		/*int a=1;
		int b=1;
		
if(a==b)
{
	System.out.println("The Nuber is same");
}
	else {
		System.out.println("The Number is not same" );
	}*/
		Number n = 10;
		String name = "Supriya";
		System.out.println("total name length = " + name.length());
		String reverse="";
		
		for (int i=(name.length()-1); i>=0; i--)
		{
			// System.out.print(name.charAt(i));
			reverse= reverse + name.charAt(i);
		}
		System.out.println("reverse =======>"+ reverse);
}
	}





