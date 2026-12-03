


public class Book {
    private String title;
    private String publisher;
    private int releaseYear;
    private int pageCount;
    private Genre genre;


    public Book(String title, String publisher, int releaseYear, int pageCount, Genre genre) {
        this.title = title;
        this.publisher = publisher;
        this.releaseYear = releaseYear;
        this.pageCount = pageCount;
        this.genre = genre;
    }

    public String getTitle() {
        return title;
    }

    public String getPublisher() {
        return publisher;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public int getPageCount() {
        return pageCount;
    }

    public Genre getGenre() {
        return genre;
    }
}
