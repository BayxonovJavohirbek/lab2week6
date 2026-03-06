public class Product {

    int productID;
    String name;
    double price;

    Product(int productID, String name, double price) {
        this.productID = productID;
        this.name = name;
        this.price = price;
    }

    void displayProductDetails() {
        System.out.println("ID: " + productID + " Name: " + name + " Price: " + price);
    }
}

class Electronics extends Product {
    String warranty;
    String brand;

    Electronics(int id, String name, double price, String warranty, String brand) {
        super(id, name, price);
        this.warranty = warranty;
        this.brand = brand;
    }

    void getWarrantyDetails() {
        System.out.println("Brand: " + brand + " Warranty: " + warranty);
    }
}

class Clothing extends Product {
    String size;
    String color;

    Clothing(int id, String name, double price, String size, String color) {
        super(id, name, price);
        this.size = size;
        this.color = color;
    }

    void checkSizeAvailability() {
        System.out.println("Size available: " + size);
    }
}

class Book extends Product {
    String author;
    String ISBN;

    Book(int id, String name, double price, String author, String ISBN) {
        super(id, name, price);
        this.author = author;
        this.ISBN = ISBN;
    }

    void getAuthorInfo() {
        System.out.println("Author: " + author + " ISBN: " + ISBN);
    }
}

