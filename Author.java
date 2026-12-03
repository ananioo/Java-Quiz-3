import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Author {

    private static final Logger logger = LogManager.getLogger(Author.class);
    private String name;
    private String lastName;
    private String birthPlace;
    private int birthYear;
    private Book book;

    public Author(String name, String lastName, String birthPlace, int birthYear, Book book) {
        this.name = name;
        this.lastName = lastName;
        this.birthPlace = birthPlace;
        this.birthYear = birthYear;
        this.book = book;
    }

    public void authorAndBookInfo() {
        logger.info(
                "author: " + name + " " + lastName +
                        "birthplace: " + birthPlace +
                        "birthyear: " + birthYear +
                        "book: " + book.getTitle() +
                        "publisher: " + book.getPublisher() +
                        "publihs year: " + book.getReleaseYear() +
                        "pages: " + book.getPageCount() +
                        "genre: " + book.getGenre()
        );
    }

    public static void main(String[] args) {
        Book mybook = new Book("ნუ მოკლავ ჯაფარას", "j.b liooincnott & co", 1960, 296, Genre.Novel);
        Author author = new Author("ჰარპერ", "ლი", "ალაბამა", 1926, mybook);
        author.authorAndBookInfo();
    }


}
