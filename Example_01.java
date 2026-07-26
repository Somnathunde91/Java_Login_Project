package Practice_Q1;

public class Example_01 {

	public static void main(String[] args) {
   String str = "Java Is Powerfull proggramming Language";
   String [] arr = str.split(" ");
   String max = "" ;
   for(int i = 0 ;i<arr.length;i++)
   {
	   if(arr[i].length() >= max.length())
	   {
		   max = arr[i];
	   }
   }
   System.out.println("Largest String -->> "+max);
	}

}
