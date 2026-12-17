package Phone;

public class Phone {
    private String brand;
    private String model;
    private int price;

    public Phone(String brand,String model,int price){
        this.brand = brand;
        this.model = model;
        this.price = price;
    }
    public void showInfo(){
        System.out.println(brand);
        System.out.println(model);
        System.out.println(price);
    }
}
