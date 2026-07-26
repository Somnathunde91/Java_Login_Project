package Practice_Q1;

public class Example_17 {

	public static void main(String[] args) {
     String str = "Madam level noon racecar java";
     String str1 = "";
     int count = 0 ;
     String[] arr = str.split(" ");
     for(int i = 0 ; i < arr.length;i++)
     {
    	 String origanel = arr[i];
    	StringBuilder rev1 = new StringBuilder(arr[i]);
    	StringBuilder rev = rev1.reverse();
    	 str1 = rev.toString() ;
    	 if(origanel.equalsIgnoreCase(str1))
         {
        	 count++ ;
         }
     }
    System.out.println("Total Pallindrom -->>"+count);
	}

}
