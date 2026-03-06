import java.util.ArrayList;

public class Person {
    String name;
    int id;
    int age;

    Person(String name, int id, int age){
        this.name = name;
        this.id = id;
        this.age = age;
    }

    public void displayinfo(){
        System.out.print("Name: " + name + " ID: " + id + " Age: " + age);
    }
}

class Library extends Person{
    String book;

    Library(String name, int id, int age){
        super(name, id, age);
    }
    ArrayList<String> books = new ArrayList<>();

    void addBook(String book) {
        System.out.println("This book added");
        books.add(book);
    }

    void removeBook(String book) {
        System.out.println("This book removed;");
        books.remove(book);
    }

    void issueBook(String book) {
        System.out.println("This book issued");
    }
}
class Member extends Person {

    Member(String name, int id, int age) {
        super(name, id, age);
    }

    void borrowBook(String book) {
        System.out.println("Borrowed: " + book);
    }

    void returnBook(String book) {
        System.out.println("Returned: " + book);
    }

    void viewBorrowedBooks() {
        System.out.println("Viewing borrowed books");
    }
}

class Guest extends Person {
    Library lib = new Library("levi", 322, 18);

    Guest(String name, int id, int age) {
        super(name, id, age);
    }

    void viewCatalog() {
        System.out.println("catalog:" + lib.books);
    }
}