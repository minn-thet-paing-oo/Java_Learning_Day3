class Human{
    private String name;
    private int age;

    public Human(){ //default constructor
        name = "John Doe";
        age = 30;
    }

    public Human(String name, int age){ //parameterized constructor
        this.name = name;
        this.age = age;
    }

    //getter method for name
    public String getName(){
        return name;
    }

    //setter method for name
    public void setName(String name){
        this.name = name;
    }

    //getter method for age
    public int getAge(){
        return age;
    }

    //setter method for age
    public void setAge(int age){
        if(age > 0){ //simple validation
            this.age = age;
        }else{
            System.out.println("Invalid age");
        }
    }
}

public class Encapsulation {
    public static void main(String[] args) {
        Human human = new Human();
        Human human2 = new Human("Bob", 40);
        System.out.println("Default Name: " + human.getName());
        System.out.println("Default Age: " + human.getAge());
        System.out.println("Parameterized Name: " + human2.getName());
        System.out.println("Parameterized Age: " + human2.getAge());
        human.setName("Alice");
        human.setAge(25);
        System.out.println("Name: " + human.getName());
        System.out.println("Age: " + human.getAge());
    }
}
