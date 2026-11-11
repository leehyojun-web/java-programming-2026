
package week11.book.copy2;

public abstract class Book {

    public int bookNo;
    public String title;
    public String author;
    public String publisher;
    public int publishYear;
    public String isbn;

    public Book(int bookNo, String title, String author,
                String publisher, int publishYear, String isbn) {
        this.bookNo = bookNo;
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.publishYear = publishYear;
        this.isbn = isbn;
    }

    public void printInfo() {
        System.out.println("도서번호: " + bookNo);
        System.out.println("제목: " + title);
        System.out.println("저자: " + author);
        System.out.println("출판사: " + publisher);
        System.out.println("출판년도: " + publishYear);
        System.out.println("ISBN: " + isbn);
    }
}
