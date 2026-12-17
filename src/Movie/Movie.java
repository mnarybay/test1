package Movie;

public class Movie {
    String title;
    int year;
    String genre;
    public Movie(){
    }
    public Movie( String title,int year, String genre){
        this.title = title;
        this.year = year;
        this.genre = genre;
    }
    public Movie(String title, int year){
        this.title = title;
        this.year = year;
        this.genre = "Unknown";
    }
}
