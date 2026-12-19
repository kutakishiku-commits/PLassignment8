import java.util.Scanner;

class Book {
    String title;
    String author;
    int year;

    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    @Override
    public String toString() {
        return title + " " + author + " " + year;
    }
}

public class Task10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        Book[] books = new Book[n];

        for (int i = 0; i < n; i++) {
            String line = sc.nextLine().trim();
            String[] parts = line.split("\\s+");
            int year = Integer.parseInt(parts[parts.length - 1]);
            String author = parts[parts.length - 2];

            StringBuilder titleBuilder = new StringBuilder();
            for (int j = 0; j < parts.length - 2; j++) {
                if (j > 0) titleBuilder.append(" ");
                titleBuilder.append(parts[j]);
            }

            books[i] = new Book(titleBuilder.toString(), author, year);
        }

        for (Book b : books) {
            if (b.year > 2000) {
                System.out.println(b);
            }
        }
        sc.close();
    }
}