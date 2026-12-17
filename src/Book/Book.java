package Book;

public class Book {
    String title;
    String author;
    int pages;

    public Book(String title, String author, int pages){
        this.title = title;
        this.author = author;
        this.pages = pages;
    }
    public void showInfo(){
        System.out.println(title);
        System.out.println(author);
        System.out.println(pages);
    }
}
