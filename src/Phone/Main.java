package Phone;

public class Main {
    public static void main(String[]args){
        Phone p1 = new Phone("Iphone","Super",17000000);
        Phone p2 = new Phone("Samsung","SuperDuper",17000000);
        Phone p3 = new Phone("Huawei","VeryCool",17000000);
        p1.showInfo();
        System.out.println("----------");
        p2.showInfo();
        System.out.println("----------");
        p3.showInfo();
    }
}
