

package Practice_Q1;

public class Example_08 {

	public static void main(String[] args) {
       String str = "tom tomato milk";
       String arr[] = str.split(" ");
       int count = 0 ;
       for(int i = 1 ; i<arr.length;i++)
       {
    	   if(arr[i].contains(arr[0])){
    		   count++;
    	   }
       }
       System.out.println(count);
       		
	}

}
