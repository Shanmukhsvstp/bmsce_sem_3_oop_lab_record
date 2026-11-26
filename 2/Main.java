
class Book {
    int id;
    String title, author;
    double price;
    static int count = 0;

    Book(int i, String t, String a, double p) {
        id = i; title = t; author = a; price = p;
        count++;
    }

    void display() {
        System.out.println(id+" "+title+" "+author+" "+price);
    }

    void search(int i) {
        if(id == i) display();
    }

    void search(String t) {
        if(title.equalsIgnoreCase(t)) display();
    }

    Book costlier(Book b) {
        return price > b.price ? this : b;
    }
}

public class Main {
    public static void main(String[] args) {
        Book b1 = new Book(1, "Java", "James", 500);
        Book b2 = new Book(2, "Python", "Guido", 600);

        b1.display();
        b2.display();

        b1.search(1);
        b2.search("Python");

        b1.costlier(b2).display();

        System.out.println("Total Books: " + Book.count);
    }
}

