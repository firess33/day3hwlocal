package GiftSwap;

public class GiftSwap {
	
	public static void main(String[] args) {
	String boxA = "MacBook";
	String boxB = "iPhone";
	String temp;

	System.out.print("交換前:A箱是") ;
	System.out.print(boxA);
	System.out.print(" B箱是") ;
	System.out.println(boxB);
	
	temp=boxA;
	boxA=boxB;
	boxB=temp;
	
	System.out.print("交換後:A箱是") ;
	System.out.print(boxA);
	System.out.print(" B箱是") ;
	System.out.print(boxB);

	}
	

}
