package Practice_Q1;

public class Example_12 {

	public static void main(String[] args) {
         String str = "I love Java";
         String []arr = str.split(" ");
         for(int i = arr.length-1;i>=0;i--)
         {
        	 System.out.print(arr[i]+" ");
         }
	}

}
