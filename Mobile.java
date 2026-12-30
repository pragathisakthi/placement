package methods;
class Mbl{
	private String Brand;
	private String model;
	private double price;
	//setter for brand
	public void setBrand(String brand) {
		this.Brand=brand;
	}
	//getter for brand
	public String getBrand(){
		return Brand;
	}
	//setter for model
	public void setModel(String model) {
		this.model=model;
	}
	//getter for model
	public String getmodel() {
		return model;
	}
	//setter for price
	public void setPrice(double price) {
		this.price=price;
	}
	//getter for price
	public double getPrice() {
		return price;
		
	}
}

public class Mobile {
	 public static void main(String[] args) {
		 Mbl m=new Mbl();
		 m.setBrand("Samsung");
		 m.setModel("s2fhg");
		 m.setPrice(20000);
		 System.out.println("Brand: "+ m.getBrand());
		 System.out.println("Model: "+m.getmodel());
		 System.out.println("Price: " +m.getPrice());
		 
		 
	 }

}
