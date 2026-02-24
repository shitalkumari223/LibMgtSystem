package pkg_book;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class BookManager {

    private ArrayList<Book> blist = new ArrayList<>();
    private final String filename = "books.dat";

    public BookManager() {
        readFromFile();
    }

    public void addABook(Book b) {
        blist.add(b);
        writeToFile();
    }
    public void viewAllBooks() {
        if (blist.isEmpty()) {
            System.out.println("No Books Found!");
            return;
        }
        for (Book b : blist)
            System.out.println(b);
    }

    public Book searchByIsbn(int isbn) {
        for (Book b : blist) {
            if (b.getIsbn() == isbn)
                return b;
        }
        return null;
    }

    // ===================== LIST BY SUBJECT =====================
    public void listBooksBySubject(String subject) {
        boolean found = false;

        for (Book b : blist) {
            if (b.getSubject().equalsIgnoreCase(subject)) {
                System.out.println(b);
                found = true;
            }
        }

        if (!found)
            System.out.println("No Books Found for Subject: " + subject);
    }

    // ===================== DELETE A BOOK =====================
    public boolean deleteBook(int isbn) {
        Book b = searchByIsbn(isbn);
        if (b != null) {
            blist.remove(b);
            writeToFile();
            return true;
        }
        return false;
    }

    public boolean updateBook(int isbn, String title, String auther, String publisher,
                              int adition, String subject, int available_quantity) {

        Book b = searchByIsbn(isbn);

        if (b == null)
            return false;

        b.setTitle(title);
        b.setAuther(auther);
        b.setPublisher(publisher);
        b.setAdition(adition);
        b.setSubject(subject);
        b.setAvailable_quantity(available_quantity);

        writeToFile();
        return true;
    }

    // ===================== WRITE FILE =====================
    public void writeToFile() {
        try {
            FileOutputStream fos = new FileOutputStream(filename);
            ObjectOutputStream oos = new ObjectOutputStream(fos);

            oos.writeObject(blist);

            oos.close();
            fos.close();
        } catch (Exception e) {
            System.out.println("Error Writing File: " + e);
        }
    }

    // ===================== READ FILE =====================
    @SuppressWarnings("unchecked")
    public void readFromFile() {
        try {
            File f = new File(filename);
            if (!f.exists())
                return;

            FileInputStream fis = new FileInputStream(filename);
            ObjectInputStream ois = new ObjectInputStream(fis);

            blist = (ArrayList<Book>) ois.readObject();

            ois.close();
            fis.close();

        } catch (Exception e) {
            System.out.println("Error Reading File: " + e);
        }
    }
}
