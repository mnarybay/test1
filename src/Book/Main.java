package Book;

public class Main {
    public static void main(String[] args) {
        Book b1 = new Book("Harry Potter", "JKR", 2096);
        Book b2 = new Book("Harry Potter", "JKR", 2096);
        b1.showInfo();
        System.out.println("======");
        b2.showInfo();

    }
}