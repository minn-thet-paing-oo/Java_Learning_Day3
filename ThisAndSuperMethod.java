class A{
    public A(){
        super(); //call parent class constructor Object class //automatically added by compiler if not present
        System.out.println("Constructor of A");
    }
    public A(int x){
        super(); //call parent class constructor Object class
        System.out.println("Parameterized Constructor of A: " + x);
    }
}

class B extends A{
    public B(){
        super(); //call parent class constructor Object class
        System.out.println("Constructor of B");
    }
    public B(int y){
        this(); //call current class constructor B()
        System.out.println("Parameterized Constructor of B: " + y);
    }
}

public class ThisAndSuperMethod {
    public static void main(String[] args) {
        B b = new B(3);
    }
}
