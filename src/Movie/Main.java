package Movie;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Movie movie1=new Movie("Interstaller",2014,"Science fiction");
        System.out.println(movie1.title);
        System.out.println(movie1.year);
        System.out.println(movie1.genre);
        System.out.println("======");
        Movie movie2=new Movie("Titanic",1997,"Drama");
        System.out.println(movie2.title);
        System.out.println(movie2.year);
        System.out.println(movie2.genre);
        System.out.println("======");
        Movie movie3=new Movie("Avatar",2009);
        System.out.println(movie3.title);
        System.out.println(movie3.year);
        System.out.println(movie3.genre);
    }
}