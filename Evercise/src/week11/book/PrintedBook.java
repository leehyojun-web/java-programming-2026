package week11.book;

import week11.book.borrow.Borrow;
import week11.book.copy2.Book;

public class PrintedBook extends Book implements Borrow {

    private boolean Borrowed;
    private String location;

    public PrintedBook(int bookNo, String title, String author,
                       String publisher, int publishYear, String isbn,
                       boolean isBorrowed, String location) {

        super(bookNo, title, author, publisher, publishYear, isbn);
        this.Borrowed = isBorrowed;
        this.location = location;
    }

    @Override
    public void printInfo() {
        System.out.println("=== 종이책 ===");
        super.printInfo();
        System.out.println("대여여부: " + (Borrowed ? "대여중" : "대여가능"));
        System.out.println("보관위치: " + location);
    }

	@Override
	public void checkOut() {
		this.Borrowed = true;
	}

	@Override
	public void checkIn() {
		this.Borrowed = false;
	}
}
