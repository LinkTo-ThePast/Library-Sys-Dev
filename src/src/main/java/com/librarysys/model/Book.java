package src.main.java.com.librarysys.model;

public class Book {
    private int id;
    private String title;
    private String author;
    private String publisher;
    private String genre;
    private String isbn;
    private int releaseYear;
    // represent physical quantity on current library
    private int stock;
    
    /*
    Accessor methods
    */
    
    // returning book id
    public int getBookId() {
        return this.id;
    }
    
    // returning book title
    public String getBookTitle() {
        return this.title;
    }
    
    // returning book publihser
    public String getBookPublisher() {
        return this.publisher;
    }
    
    // returning book genre
    public String getBookGenre() {
        return this.genre;
    }
    
    // returning book isbn
    public String getBookISBN() {
        return this.isbn;
    }
    
    // returning book release year
    public int getBookReleaseYear() {
        return this.releaseYear;
    }
    
    // returning book stock
    public int getBookStock() {
        return this.stock;
    }
    
    
    /*
    Mutator methods
    */
    public void setBookTitle(String title) {
        this.title = title;
    }
    
} 