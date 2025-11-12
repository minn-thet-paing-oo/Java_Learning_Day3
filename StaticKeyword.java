class Phone{
    String brand;//instance variable, belong to object
    int price;
    static String country; //static variable, belong to class not to object

    public void displayInfo(){ //instance method
        System.out.println("Brand: " + brand + ", Price: " + price + ", Country: " + country);
    }    
    public static void displayCountry(){ //static method belong to class
        System.out.println("Country: " + country);
    }
    public static void displayInfo1(Phone phone1){ //static method can't access instance variable directly //make instance method by passing object reference
        System.out.println("Brand: " + phone1.brand + ", Price: " + phone1.price + ", Country: " + Phone.country);
    }

}
public class StaticKeyword {
    public static void main(String[] args) {
        Phone phone1 = new Phone();
        phone1.brand = "Apple";
        phone1.price = 999;
        Phone.country = "USA";

        Phone phone2 = new Phone();
        phone2.brand = "Samsung";
        phone2.price = 899;
        Phone.country = "South Korea";//static variable is shared among all objects

        phone1.displayInfo(); //calling instance method
        phone2.displayInfo(); //calling instance method
        Phone.displayCountry(); //calling static method
        Phone.displayInfo1(phone1); //calling instance method by static method
    }
}
