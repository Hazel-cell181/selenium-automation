package Demo;

public class Duplicatearray {

	    public static void main(String []args) {
	        int arr[] = {1, 3, 2, 5, 4, 3, 5, 7, 5, 4, 6, 9, 0,};
	        //System.out.println("Duplicate elements in given array: ");
	        for (int i = 0; i < arr.length; i++) {
	        	
	            for (int j = i + 1; j < arr.length; j++) {
	                if (arr[i] == arr[j])
	                    System.out.println(arr[j]);
	            }
	            
	        }
	    }

	}
