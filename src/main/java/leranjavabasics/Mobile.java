package leranjavabasics;

public class Mobile {

	
		public void mobiledetails(String callbyname) {

	        System.out.println("Car details is " + callbyname);
	        
	    }
		public void mobiledetails(int number) {

	        System.out.println("Mobile details is " + number);

	}
		// Overloaded Version
	    public void mobileDetails(String brand, int price) {
	        System.out.println("Mobile Brand: " + brand);
	        System.out.println("Mobile Price: " + price);
	    }
		
		public static void main(String[] args) {
			
			Mobile mob = new Mobile();
			mob.mobiledetails("Pradeep");
			mob.mobiledetails("98652323203");
			
		}

}
