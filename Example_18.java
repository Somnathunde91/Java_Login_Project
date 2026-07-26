//ab cd ef
//Output:
//fe dc ba

package Practice_Q1;

public class Example_18 {

	public static void main(String[] args) {
       String str = "ab cd ef";
       String str1 = "";
       String [] arr = str.split(" ");
       
       for(int i = arr.length-1; i >= 0;i--)
       {
    	  StringBuilder ref = new StringBuilder(arr[i]);
    	  StringBuilder ref1 = ref.reverse();
    	  String str2 = ref1.toString();
    	  str1 += str2 + " ";
       }
       System.out.println(str1.trim());
	}

}
