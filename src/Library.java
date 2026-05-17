import java.util.HashMap;
import java.util.HashSet;

public class Library
{
    private HashMap<String , Book> books;

    private HashSet<String> borrowedBookIds ;

    public Library()
    {
        this.books = new HashMap<>();
        this.borrowedBookIds = new HashSet<>();
    }

    public void addBook ( Book book){
        if(books.containsKey(book.getBookId())){
            System.out.println(" Book already exists ");
        }else {
            books.put(book.getBookId(), book);
        }
    }

    public void displayAllBooks(){
        if(books.isEmpty()){
            System.out.println(" No books to display ");
        }else {
            for (Book book : books.values()) {
                System.out.println(book);
            }
        }
    }

    public void searchBookById (String bookID){
        if(books.containsKey(bookID)){
            System.out.println(books.get(bookID));
        }else {
            System.out.println(" book doesnt exists ");
        }
    }

    public void borrowBook(String bookID ){

        if(books.containsKey(bookID)){
            Book book = books.get(bookID);
            if(book.isAvailable()){
                borrowedBookIds.add(bookID);
                book.setAvailable(false);
                System.out.println("book was borrowed");
            }
            else{

                System.out.println("book not available at this time");
            }
        }
        else{
            System.out.println(" book doesnt exists ");
        }
    }

    public void returnBook(String bookID){
        if(books.containsKey(bookID)){
            Book book = books.get(bookID);
            if(borrowedBookIds.contains(bookID)){
                borrowedBookIds.remove(bookID);
                book.setAvailable(true);
                System.out.println(" books has been returned");
            }
            else{
                System.out.println("book was never borrowed");
            }
        }
        else {
            System.out.println("book doesnt exists ");
        }
    }

    public void displayBorrowedBooks(){
        if(borrowedBookIds.isEmpty()){
            System.out.println(" NO books to displayed ");
        }else {
            for (String id : borrowedBookIds) {
                Book book = books.get(id);
                System.out.println(book);
            }
        }
    }


}
