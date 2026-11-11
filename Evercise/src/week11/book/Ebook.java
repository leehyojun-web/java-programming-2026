
package week11.book;

import week11.book.copy2.Book;

public class Ebook extends Book {

    private double fileSize;
    private String fileType;

    public Ebook(int bookNo, String title, String author,
                 String publisher, int publishYear, String isbn,
                 double fileSize, String fileType) {

        super(bookNo, title, author, publisher, publishYear, isbn);
        this.fileSize = fileSize;
        this.fileType = fileType;
    }

    @Override
    public void printInfo() {
        System.out.println("=== 전자책 ===");
        super.printInfo();
        System.out.println("파일크기: " + fileSize + "MB");
        System.out.println("파일형식: " + fileType);
    }
}
