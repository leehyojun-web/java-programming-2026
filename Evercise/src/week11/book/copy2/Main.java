
package week11.book.copy2;

import week11.book.Ebook;
import week11.book.PrintedBook;

public class Main {

    public static void main(String[] args) {

        Library library = new Library();

        library.addBook(new Ebook(
                1, "자바 프로그래밍", "홍길동",
                "한빛출판사", 2025, "111111111",
                2.5, "PDF"));

        library.addBook(new PrintedBook(
                2, "해리포터", "롤링",
                "길벗", 2024, "2222222222",
                false, "A-1 서가"));

        library.printAll();
    }
}
