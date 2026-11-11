
package week11.book.copy2;

public class Library {

    private static final int MAX_BOOK_COUNT = 10;
    private Book[] books = new Book[MAX_BOOK_COUNT];
    private int bookCount = 0;

    public void addBook(Book book) {
        if (bookCount < MAX_BOOK_COUNT) {
            books[bookCount] = book;
            bookCount++;
        } 
    }

    public void printAll() {
        for (int i = 0; i < bookCount; i++) {
            books[i].printInfo();
            System.out.println();
        }
    }
}
