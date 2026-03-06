void main(){
    Guest guest = new Guest("lev", 322, 18);
    guest.viewCatalog();



    Manager man =  new Manager("John", 101, 4999);
    Developer dev = new Developer("Java", 111, 7000);
    Intern i = new Intern("Lobanov", 1111, 2000);

    man.assignTask("Build app");

    dev.writeCode();
    dev.fixBug();

    i.attendTraining();
    i.submitReport();


    Electronics el1 = new Electronics(1, "Laptop", 1200, "2 years", "Dell");
    Clothing cloth = new Clothing(2, "T-shirt", 25, "M", "Black");
    Book book = new Book(3, "Java Basics", 40, "John Smith", "12345");

    el1.displayProductDetails();
    el1.getWarrantyDetails();

    cloth.displayProductDetails();
    cloth.checkSizeAvailability();

    book.displayProductDetails();
    book.getAuthorInfo();
}