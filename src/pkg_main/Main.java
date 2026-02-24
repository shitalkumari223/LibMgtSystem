package pkg_main;

import java.util.Scanner;

import pkg_book.Book;
import pkg_book.BookManager;
import pkg_exception.BookNotFoundException;
import pkg_exception.StudentNotFoundException;
import pkg_person.Student;
import pkg_person.StudentManager;
import pkg_transaction.BookTransactionManager;
public class Main {
	public static void main(String[] args) {

        int choice;
        Scanner sc = new Scanner(System.in);
        BookManager bm = new BookManager();
        StudentManager sm = new StudentManager();
        BookTransactionManager btm = new BookTransactionManager();

        do {
            System.out.println("Enter 1 is Student\nEnter 2 if Librarian\nEnter 3 if want to exit");
            choice = sc.nextInt();

            if (choice == 1) {
                System.out.println("Enter Your Roll Number");
                int rollNo = sc.nextInt();
                try {

                    Student s = sm.searchByRoll(rollNo);
                    if (s == null)
                        throw new StudentNotFoundException();

                    int stud_choice;
                    do {
                        System.out.println(
                            "Enter 1 to View All Books\nEnter 2 to search Book by ISBN\nEnter 3 to List Books By Subject\nEnter 4 to Issue a Book\nEnter 5 Return a Book\nEnter 99 to Exit"
                        );
                        stud_choice = sc.nextInt();

                        switch (stud_choice) {
                        case 1:
                            System.out.println("All Books:");
                            bm.viewAllBooks();
                            break;

                            case 2:
                                System.out.println("Enter ISBN to Search");
                                int s_isbn = sc.nextInt();
                                Book b2 = bm.searchByIsbn(s_isbn);

                                if (b2 == null)
                                    System.out.println("Book Not Found");
                                else
                                    System.out.println(b2);
                                break;


                            case 3:
                                System.out.println("Enter Subject");
                                sc.nextLine(); // buffer clear
                                String sub = sc.nextLine();

                                bm.listBooksBySubject(sub);
                                break;


                            case 4:
                                System.out.println("Enter the ISBN to Issue of Book ");
                                int issue_isbn = sc.nextInt();
                                Book book = bm.searchByIsbn(issue_isbn);
                              try {
                                if(book == null) {
                                	throw new BookNotFoundException();
                                	
                                }
                                if(book.getAvailable_quantity()>0) {
                                	if(btm.issueBook(rollNo, issue_isbn)) {
                                		book.setAvailable_quantity(book.getAvailable_quantity()-1);
                                		 bm.writeToFile();   // book list save
                                		    btm.writeToFile();
                                		System.out.println("Book has been issue");
                                	}
                                }
                                else {
                                	System.out.println("The book has Been Issued...");
                                }
                              }
                              catch(BookNotFoundException bnfe) {
                            	  System.out.println(bnfe);
                              }
                                break;

                            case 5:
                                System.out.println("Please enter the ISBN to Return a Book");
                                int return_isbn = sc.nextInt();
                                book = bm.searchByIsbn(return_isbn);
                                if(book != null) {
                                if(btm.returnBook(rollNo, return_isbn)) {
                                	book.setAvailable_quantity(book.getAvailable_quantity()+1);
                                	 bm.writeToFile();   // book list save
                                	    btm.writeToFile();
                                	System.out.println("Thank you for returning in the book");
                                }else
                                	System.out.println("Could not return the book");
                                }else
                                	System.out.println("Book with this ISBN does not exists ");
                                break;
                           
                            case 99:
                                System.out.println("Thank You for Using Library");
                                break;

                            default:
                                System.out.println("Invalid Choice");
                        }
                    } while (stud_choice != 99);

                } catch (StudentNotFoundException snfe) {
                    System.out.println(snfe);
                }
            }

            else if (choice == 2) { // user is a librarain
            	 int lib_choice;
            	do {
               
                System.out.println(
                    "Enter 11 to View all Student\nEnter 12 to Print a Student by Roll Number\nEnter 13 to Register a Student\nEnter 14 to Update a Student\nEnter 15 to Delete a Student"
                );
                System.out.println(
                    "Enter 21 to View all Books\nEnter 22 to Print a Book by ISBN\nEnter 23 to Add a New Book\nEnter 24 to Update a Book\nEnter 25 to Delete a Book"
                );
                System.out.println("Enter 31 to View all Transactions");
                System.out.println("Enter 99 to Exit");

                lib_choice = sc.nextInt();
                switch (lib_choice) {
                    case 11:
                    	System.out.println("All he Student Records");
                        sm.viewAllStudents();
                        break;

                    case 12:
                        System.out.println("Enter Roll Number to Fetch Student's Record");
                        int get_rollNo = sc.nextInt();
                        Student student = sm.searchByRoll(get_rollNo);
                        if (student == null)
                            System.out.println("No Record Matches this Roll Number");
                        else
                            System.out.println(student);
                        break;

                    case 13:
                    	System.out.println("Enter Student Details to Add");
                    	String name;
                    	String emailId;
                    	String phoneNumber;
                        String address;
                        String dob;
                        int std;
                        String division;
                        sc.nextLine();
                        System.out.println("Name");
                         name = sc.nextLine();

                        System.out.println("EmailId");
                        String emailId1 = sc.nextLine();

                        System.out.println("Phone Number");
                         phoneNumber = sc.nextLine();

                        System.out.println("Address");
                         address = sc.nextLine();

                        System.out.println("Date of Birth");
                         dob = sc.nextLine();

                        System.out.println("Roll Number as Integer");
                        int rollno = sc.nextInt();

                        System.out.println("Standard as Integer");
                         std = sc.nextInt();
                        sc.nextLine();

                        System.out.println("Division");
                         division = sc.nextLine();

                        student = new Student(name, emailId1, phoneNumber, address, dob, rollno, std, division);
                        sm.addAStudent(student);
                        sm.saveStudents();
                        System.out.println("Student is Added");
                        break;

                    case 14:// update a student
                        System.out.println("Enter the Roll Number to Modify the Record");
                        int modify_rollNo = sc.nextInt();
                        student = sm.searchByRoll(modify_rollNo);
                        if (student == null) {
                            System.out.println("Student Not Found!");
                            break;
                        }
                        sc.nextLine();

                        System.out.println("Name");
                        name = sc.nextLine();

                        System.out.println("EmailId");
                        emailId1 = sc.nextLine();

                        System.out.println("Phone Number");
                        phoneNumber = sc.nextLine();

                        System.out.println("Address");
                        address = sc.nextLine();

                        System.out.println("Date of Birth");
                        dob = sc.nextLine();

                        System.out.println("Standard as Integer");
                        std = sc.nextInt();
                        sc.nextLine();

                        System.out.println("Division");
                        division = sc.nextLine();

                        sm.updateStudent(modify_rollNo, name, emailId1, phoneNumber, address, dob, std, division);
                        sm.saveStudents();
                        System.out.println("Student Updated Successfully!");
                        break;

                    case 15:
                        System.out.println("Enter Roll Number to Delete a Student");
                        int delete_rollNo = sc.nextInt();
                        if (sm.deleteStudent(delete_rollNo))
                        	sm.saveStudents();
                            System.out.println("Student Record is Removed");
             
                        break;
// completed 1
                    case 21://view all book
                        bm.viewAllBooks();
                        break;

                    case 22://search a book by isbn
                    	int search_isbn;
                        System.out.println("Enter ISBN of the Book to search");
                        search_isbn = sc.nextInt();
                        Book book = bm.searchByIsbn(search_isbn);

                        if (book == null)
                            System.out.println("No book with this ISBN exists in our library");
                        else
                            System.out.println(book);
                        break;

                    case 23:// add a book
                    	
                        System.out.println("Please enter book details to add");

                        System.out.println("ISBN");
                        int isbn = sc.nextInt(); sc.nextLine();

                        System.out.println("Title");
                        String title = sc.nextLine();

                        System.out.println("Author");
                        String auther = sc.nextLine();

                        System.out.println("Publisher");
                        String publisher = sc.nextLine();

                        System.out.println("Edition");
                        int adition = sc.nextInt(); sc.nextLine();

                        System.out.println("Subject");
                        String subject = sc.nextLine();

                        System.out.println("Available Quantity");
                        int available_quantity = sc.nextInt();

                        Book nb = new Book(isbn, title, auther, publisher, adition, subject, available_quantity);
                        bm.addABook(nb);

                        System.out.println("Book Added Successfully!");
                        break;

                    case 24:// update a record of book
                        System.out.println("Enter ISBN to update the record");
                        int update_isbn = sc.nextInt(); sc.nextLine();

                        try {
                            book = bm.searchByIsbn(update_isbn);
                            if (book == null)
                                throw new BookNotFoundException();

                            System.out.println("Enter new book details");

                            System.out.println("Title");
                            title = sc.nextLine();

                            System.out.println("Author");
                            auther = sc.nextLine();

                            System.out.println("Publisher");
                            publisher = sc.nextLine();

                            System.out.println("Edition");
                            adition = sc.nextInt(); sc.nextLine();

                            System.out.println("Subject");
                            subject = sc.nextLine();

                            System.out.println("Available Quantity");
                            available_quantity = sc.nextInt();

                            bm.updateBook(update_isbn, title, auther, publisher, adition, subject, available_quantity);

                            System.out.println("Book Updated Successfully!");

                        } catch (BookNotFoundException e) {
                            System.out.println(e);
             }
                        break;

                    case 25:
                        System.out.println("Enter ISBN to delete a book");
                        int disbn = sc.nextInt();

                        boolean deleted = bm.deleteBook(disbn);
                        if (deleted)
                            System.out.println("Book Deleted Successfully!");
                        else
                            System.out.println("No Book Found!");
                        break;
                        
                    case 31:// to view all transaction
                    	System.out.println("All the transaction are");
                    	btm.showAll();
                    	break;
                    case 99:
                        System.out.println("Exiting... Thank You!");
                        break;

                    default:
                        System.out.println("Invalid Choice");
                }
            	}while(lib_choice != 99);
            }

        } while (choice != 3);

        sm.writeToFile();
        bm.writeToFile();
        btm.writeToFile();

        sc.close();
    }
}