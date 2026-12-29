package oops;
class Mobile{
	private String brand;
    private String model;
    private double price;
    public void setBrand(String brand) {
        this.brand = brand;
    }
    public void setModel(String model) {
        this.model = model;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public String getBrand() {
        return this.brand;
    }
    public String getModel() {
        return this.model;
    }
    public double getPrice() {
        return this.price;
    }
}
public class Mobile_getdata {
	public static void main(String[] args) {
		Mobile m = new Mobile();
		m.setBrand("Samsung");
        m.setModel("Galaxy S24");
        m.setPrice(50000);
        System.out.println("Brand: " + m.getBrand());
        System.out.println("Model: " + m.getModel());
        System.out.println("Price: " + m.getPrice());
    }
}

