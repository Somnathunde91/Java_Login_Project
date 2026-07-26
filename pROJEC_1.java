package Practice_Q1;
import java.util.Scanner ;
 

interface  LoginPage {
    void UserName(String UserName);
    void passWord(String passWord);
    void email(String email);
    void createCapture();
    boolean capture(String capture);
    boolean Verification(String UserName ,String passWord , String email);
}
class LoginLogic implements LoginPage
{   private String UserName = "Somnath_unde_92";
	private String passWord = "somnathunde2007";
	private String email = "somnathunde902@gmail.com" ;
	private String capture  = "";
	public void UserName(String UserName)
	 {
		 
		System.out.println("User Nme >>>> "+this.UserName); 
	 }
	public void passWord(String passWord)
	{
		 
		System.out.println("PassWord >>>> "+this.passWord);
	}
	 public void email(String email)
	 {
		 
		 System.out.println("Email >>>> "+this.email);
	 }
	 public void createCapture()
	 {
		 String str = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz123456789";
			
		 for(int i=0;i<=4;i++)
		 {
			
			     int ch = (int)(Math.random()*str.length());
			   
			     capture+=str.charAt(ch) ;
			  
		 }
		 System.out.println("Genarete Capture -->> "+capture);
	 }
	 public boolean capture(String capture)
	 {
		 if(capture.equals(this.capture))
		 {
			 System.out.println("<< Verifaction Is Successfuly ! >>");
			 return true ;
			
		 }
		 else
		 {
			
			 System.out.println("<< Invalid Capture ! >>");
			 return false ;
			
		 }
		 
	 }
	 public  boolean Verification(String UserName ,String passWord , String email)
	 {
		 if(this.UserName.equals(UserName)&&this.passWord.equals(passWord)&&this.email.equals(email))
		 {
			 System.out.println("<< Login Successfuly Complited !>>");
			 return true ;
		 }
		 else
		 {
			 System.out.println("<< \"Invalid Username or Password and email !>>");
			 return false ;
		 }
	 }
}

abstract class Product 
{
	
	private int productId ;
	private String productName ;
	private double price ;
	private int stock ;
	
	 public Product(int productId, String productName, double price, int stock ) {
		 
		this.productId = productId;
		this.productName = productName;
		this.price = price;
		this.stock = stock;
 	}
	 public double getprice()
	 {
		 return price ;
	 }
	abstract void calculateDiscount();
	
	void Display()
	{
		System.out.println("ProductId : "+this.productId+" productName : "+this.productName);
		System.out.println("Price : "+this.price+" stock : "+this.stock);
	}
	
	void buyProduct(int quantity)
	{
		if(quantity <= stock)
		{
			stock -= quantity ;
			System.out.println("<<< Product Is Purhesd >>>");
		    System.out.println("Remaning Stock >>>> "+stock);
		}
		else 
		{
			System.out.println("<< Out Of Stock ! >> ");
		}
	}
}
interface Warranty 
{
	void warrantyPeriod(int Warranty);
 	void claimWarranty(String claim);

}
interface Discount extends Warranty
{
	void festivalDiscount();
	void exchangeOffer();
}
class Mobile extends Product implements Discount
{
	 int everyMobileWarrant ;
 	public Mobile(int productId, String productName, double price, int stock ) 
 	{
		super(productId,productName,price,stock);
 	}
 	public void calculateDiscount()
 	{
 		double discount = (getprice() * 20) / 100 ;
 		double finalDiscount = getprice() - discount ;
 		System.out.println("Discount In Mobile  >>>> "+finalDiscount);
 	}
 	public void warrantyPeriod(int Warranty)
 	{
 		System.out.println("Warranty Period >>>>  "+Warranty);
 	}
 	public void claimWarranty(String claim)
 	{
 		if(claim.equalsIgnoreCase("Problem"))
 		{
 			System.out.println("Warranty Is claim Mobile >>>>");
 		}
 		else if(claim.equals("NoProblem"))
 		{
 			System.out.println("Warranty Is Not claim Mobile >>>>");
 		}
 	}
 	public  void festivalDiscount()
 	{
 		 System.out.println("Festival Discount In Mobile >> 25%");
 	}
 	public void exchangeOffer()
 	{ 
 		System.out.println("Exchange Offer Is >>>> One AirBurds Free");
 	}
}
class Laptop extends Product implements Discount
{
	 
	int AccidentWarrant = 1 ;
	public Laptop(int productId, String productName, double price, int stock )
	{
		super(productId,productName,price,stock);
 	}
	public void calculateDiscount()
 	{
 		double discount = (getprice()* 33) / 100 ;
 		double finalDiscount = getprice() - discount ;
 		System.out.println("Discount Is  Laptop >>>> "+finalDiscount);
 	}
	public void warrantyPeriod(int Warranty)
 	{
 		System.out.println("Warranty Period >>>>  "+Warranty);
 		System.out.println("Accident Warranty >>>> "+AccidentWarrant);
 	}
	public void claimWarranty(String claim)
 	{
 		if(claim.equals("Problem"))
 		{
 			System.out.println("Warranty Is claim Laptop >>>>");
 		}
 		else if(claim.equalsIgnoreCase("NoProblem"))
 		{
 			System.out.println("Warranty Is Not claim Laptop >>>>");
 		}
 	}
	public  void festivalDiscount()
 	{
 		 System.out.println("Festival Discount In Laptop  >> 50%");
 	}
 	public void exchangeOffer()
 	{ 
 		System.out.println("Exchange Offer Is >>>> One Year AntiViros Free");
 	}
}

class TV extends Product implements Discount
{
	public TV(int productId, String productName, double price, int stock ) 
 	{
		super(productId,productName,price,stock);
 	}
	public void calculateDiscount()
 	{
 		double discount = getprice() * 20 / 100 ;
 		double finalDiscount = getprice() - discount ;
 		System.out.println("Discount In TV  >>>> "+finalDiscount);
 	}
	public void warrantyPeriod(int Warranty)
 	{
 		System.out.println("Warranty Period >>>>  "+Warranty);
 	}
	public void claimWarranty(String claim)
 	{
 		if(claim.equalsIgnoreCase("Problem"))
 		{
 			System.out.println("Warranty Is claim TV >>>>");
 		}
 		else if(claim.equals("NoProblem"))
 		{
 			System.out.println("Warranty Is Not claim TV >>>>");
 		}
 	}
	public  void festivalDiscount()
 	{
 		 System.out.println("Festival Discount In TV >> 10%");
 	}
 	public void exchangeOffer()
 	{ 
 		System.out.println("Exchange Offer Is >>>> Not Avalible ");
 	}
	
}
class Refrigerator extends Product implements Discount
{
	int everyeveryTVWarrantWarrant = 10 ;
	public Refrigerator(int productId, String productName, double price, int stock ) 
 	{
		super(productId,productName,price,stock);
 	}
	public void calculateDiscount()
 	{
 		double discount = getprice() * 50 / 100 ;
 		double finalDiscount = getprice() - discount ;
 		System.out.println("Discount Is  Refrigerator >>>> "+finalDiscount);
 	}
	public void warrantyPeriod(int Warranty)
 	{
 		System.out.println("Warranty Period >>>>  "+Warranty);
 	}
	public void claimWarranty(String claim)
 	{
 		if(claim.equalsIgnoreCase("Problem"))
 		{
 			System.out.println("Warranty Is claim Refrigerator >>>>");
 		}
 		else if(claim.equals("NoProblem"))
 		{
 			System.out.println("Warranty Is Not claim Refrigerator >>>>");
 		}
 	}
	public  void festivalDiscount()
 	{
 		 System.out.println("Festival Discount In TV >> 50%");
 	}
 	public void exchangeOffer()
 	{ 
 		System.out.println("Exchange Offer Is >>>> One Tiffine Free ");
 	}
}
public class pROJEC_1 {

	public static void main(String[] args)
	{
	   System.out.println("<< Login Page >> ");
		Scanner ref = new Scanner(System.in);
		LoginPage obj = new LoginLogic();
		System.out.println("Enter Youre User Name Somthing.... >> ");
	    String UserName = ref.nextLine();
	    
		
	    System.out.println("Enter PassWord >> ");
	    String password = ref.nextLine();
	    
		
	    System.out.println("Enter Youre Email Somthing.... >> ");
	    String email = ref.nextLine();
	  
		
		obj.createCapture();
		
		System.out.println("Capture >> ");
		String capture = ref.nextLine();
		
		  obj.UserName(UserName);
		  obj.passWord(password);
		  obj.email(email);
		  
		  if(obj.capture(capture))
		  {
			  if(!obj.Verification(UserName, password, email))
			  {
				  System.out.println("<< You Can Not Purrcheced Any Produst >>");
				  return ;
			  }
		  }
		  else
		  {
			  System.out.println("Login faild");
			  return ;
		  }
	
	      System.out.println();
		
		 
		 System.out.println("Wrrite Youre Quantity >>>> ");
		 int num = ref.nextInt();
		 ref.nextLine();
		 Product [] arr = new Product[num];
         System.out.println("<< Available Product >>");
         System.out.println("Buy Product : Mobile");
         System.out.println("Buy Product : Laptop");
         System.out.println("Buy Product : TV");
         System.out.println("Buy Product : Refrigerator");
         
         System.out.println("<< Which Product Buy >>");
         int Choice = ref.nextInt();
         
         switch(Choice)
         {
         case 1 :
        	
        	 for(int i = 0 ; i<arr.length;i++)
        	 {
        		 System.out.println("Product Id     >>");
        		 int productId = ref.nextInt();
        		 ref.nextLine();

        		 System.out.println("Product Name   >>");
        		 String productName = ref.nextLine();
        		 
        		 System.out.println("Product Price   >>");   // NoProblem
        		 double price = ref.nextDouble();
        		 System.out.println("Product Stock   >>");
        		 int stock = ref.nextInt();
                 
        		 arr[i] = new Mobile(productId,productName,price,stock);       		 
         	 }
        	 for (int j = 0; j < arr.length; j++)
        	 {
        	     System.out.println("\nAny Problem In Product (Problem / NoProblem) >> ");
        	     String Problem = ref.next();   // <-- Use next() instead of nextLine()

        	     Discount d = (Discount) arr[j];

        	     System.out.println("----------------------------");
        	     System.out.println("Product Warranty      >>>>");
        	     int Warranty = ref.nextInt();
        	     System.out.println("Enter Quantity To Buy >> ");
        	     int quantity = ref.nextInt();
        	     
        	     arr[j].Display();
        	     arr[j].calculateDiscount();
        	     arr[j].buyProduct(quantity);
        	     d.warrantyPeriod(Warranty);
        	     d.claimWarranty(Problem);
        	     d.festivalDiscount();
        	     d.exchangeOffer();

        	     System.out.println("----------------------------");
        	 }
        	 break ;
        	 
        	 
        	 
         case 2  :
        	 for(int i = 0 ; i<arr.length;i++)
        	 {
        		 System.out.println("Product Id     >>");
        		 int productId = ref.nextInt();
        		 ref.nextLine();

        		 System.out.println("Product Name   >>");
        		 String productName = ref.nextLine();
        		 
        		 System.out.println("Product Price   >>");
        		 double price = ref.nextDouble();
        		 System.out.println("Product Stock   >>");
        		 int stock = ref.nextInt();

        		 arr[i] = new Laptop(productId,productName,price,stock);       		 
         	 }
        	 for (int j = 0; j < arr.length; j++)
        	 {
        	     System.out.println("\nAny Problem In Product (Problem / NoProblem) >> ");
        	     String Problem = ref.next();   // <-- Use next() instead of nextLine()

        	     Discount d = (Discount) arr[j];

        	     System.out.println("----------------------------");
        	     System.out.println("Product Warranty      >>>>");
        	     int Warranty = ref.nextInt();
        	     System.out.println("Enter Quantity To Buy >> ");
        	     int quantity = ref.nextInt();
        	     
        	     arr[j].Display();
        	     arr[j].calculateDiscount();
        	     arr[j].buyProduct(quantity);
        	     d.warrantyPeriod(Warranty);
        	     d.claimWarranty(Problem);
        	     d.festivalDiscount();
        	     d.exchangeOffer();

        	     System.out.println("----------------------------");
        	 }
        	 break ;
        	 
        	 
         case 3  :
        	 for(int i = 0 ; i<arr.length;i++)
        	 {
        		 System.out.println("Product Id     >>");
        		 int productId = ref.nextInt();
        		 ref.nextLine();
        		 System.out.println("Product Name   >>");
        		 String productName = ref.nextLine();
        		 
        		 System.out.println("Product Price   >>");
        		 double price = ref.nextDouble();
        		 System.out.println("Product Stock   >>");
        		 int stock = ref.nextInt();

        		 arr[i] = new TV(productId,productName,price,stock);       		 
         	 }
        	 for (int j = 0; j < arr.length; j++)
        	 {
        	     System.out.println("\nAny Problem In Product (Problem / NoProblem) >> ");
        	     String Problem = ref.next();   // <-- Use next() instead of nextLine()

        	     Discount d = (Discount) arr[j];

        	     System.out.println("----------------------------");
        	     System.out.println("Product Warranty      >>>>");
        	     int Warranty = ref.nextInt();
        	     System.out.println("Enter Quantity To Buy >> ");
        	     int quantity = ref.nextInt();
        	     
        	     arr[j].Display();
        	     arr[j].calculateDiscount();
        	     arr[j].buyProduct(quantity);
        	     d.warrantyPeriod(Warranty);
        	     d.claimWarranty(Problem);
        	     d.festivalDiscount();
        	     d.exchangeOffer();

        	     System.out.println("----------------------------");
        	 }
        	 break ;
        	 
        	 
        	 
         case 4 : 
        	 for(int i = 0 ; i<arr.length;i++)
        	 {
        		 System.out.println("Product Id     >>");
        		 int productId = ref.nextInt();
        		 ref.nextLine();
        		 System.out.println("Product Name   >>");
        		 String productName = ref.nextLine();
          		 
        		 System.out.println("Product Price   >>");
        		 double price = ref.nextDouble();
        		 System.out.println("Product Stock   >>");
        		 int stock = ref.nextInt();

        		 arr[i] = new Refrigerator(productId,productName,price,stock);       		 
         	 }
        	 for (int j = 0; j < arr.length; j++)
        	 {
        	     System.out.println("\nAny Problem In Product (Problem / NoProblem) >> ");
        	     String Problem = ref.next();   // <-- Use next() instead of nextLine()

        	     Discount d = (Discount) arr[j];

        	     System.out.println("----------------------------");
        	     System.out.println("Product Warranty      >>>>");
        	     int Warranty = ref.nextInt();
        	     System.out.println("Enter Quantity To Buy >> ");
        	     int quantity = ref.nextInt();

        	     
        	     arr[j].Display();
        	     arr[j].calculateDiscount();
        	     arr[j].buyProduct(quantity);
        	     d.warrantyPeriod(Warranty);
        	     d.claimWarranty(Problem);
        	     d.festivalDiscount();
        	     d.exchangeOffer();

        	     System.out.println("----------------------------");
        	 }
        	 break ;
        	 
        	 
        	 
         default :
        	   System.out.println("<< Do Not Avalible This Product >>");
         }
	}

}
