package fileio;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class BookFile {

    public static void main(String[] args) {

        File file = new File("book.txt");
        Book[] books = new Book[10];
        int bookCount = 0;

        try (Scanner scanner = new Scanner(file);
             FileWriter writer = new FileWriter("book_result.txt")) {

            while (scanner.hasNextLine()) {

                String line = scanner.nextLine();
                String[] split = line.split(",");

                if (split.length < 6) {
                    continue;
                }

                int bookNo = Integer.parseInt(split[0].trim());
                String title = split[1].trim();
                String author = split[2].trim();
                String publisher = split[3].trim();
                int publishYear = Integer.parseInt(split[4].trim());
                String isbn = split[5].trim();

                Book book = new Book(bookNo, title, author,
                        publisher, publishYear, isbn) {
                };

                if (bookCount < books.length) {
                    books[bookCount++] = book;
                }
            }

            for (int i = 0; i < bookCount; i++) {
                books[i].printInfo();
                System.out.println();
            }

            //새로운 책 정보 추가
            books[bookCount++] = new Book(5, "새로운 책", "저자이름", "출판사이릅", 2026, "1111-11111-1111");
            
            //수정된 책 정보포함해서 쓰기
            
            for (int i = 0; i < bookCount; i++) {
                writer.write(
                        books[i].getBookNo() + "," +
                        books[i].getTitle() + "," +
                        books[i].getAuthor() + "," +
                        books[i].getPublisher() + "," +
                        books[i].getPublishYear() + "," +
                        books[i].getIsbn() + "\n"
                );
            }

        } catch (FileNotFoundException e) {
            e.printStackTrace();

        } catch (IOException e) {
            e.printStackTrace();

        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
    }
}
