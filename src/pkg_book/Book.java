package pkg_book;

import java.io.Serializable;

public class Book implements Serializable {

    private static final long serialVersionUID = 1L;

    private int isbn;
    private String title;
    private String auther;
    private String publisher;
    private int adition;
    private String subject;
    private int available_quantity;

    public int getIsbn() {
        return isbn;
    }
    public void setIsbn(int isbn) {
        this.isbn = isbn;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getAuther() {
        return auther;
    }
    public void setAuther(String auther) {
        this.auther = auther;
    }
    public String getPublisher() {
        return publisher;
    }
    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }
    public int getAdition() {
        return adition;
    }
    public void setAdition(int adition) {
        this.adition = adition;
    }
    public String getSubject() {
        return subject;
    }
    public void setSubject(String subject) {
        this.subject = subject;
    }
    public int getAvailable_quantity() {
        return available_quantity;
    }
    public void setAvailable_quantity(int available_quantity) {
        this.available_quantity = available_quantity;
    }

    public Book(int isbn, String title, String auther, String publisher, int adition, String subject,
                int available_quantity) {
        super();
        this.isbn = isbn;
        this.title = title;
        this.auther = auther;
        this.publisher = publisher;
        this.adition = adition;
        this.subject = subject;
        this.available_quantity = available_quantity;
    }

    public Book() {
        super();
    }

    @Override
    public String toString() {
        return "Book [isbn=" + isbn + ", title=" + title + ", auther=" + auther + ", publisher=" + publisher
                + ", adition=" + adition + ", subject=" + subject + ", available_quantity=" + available_quantity + "]";
    }

}
