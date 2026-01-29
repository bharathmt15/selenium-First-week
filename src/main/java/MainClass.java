class Toyota implements Car{
    @Override
    public void drive(){
        System.out.println("FORTUNER is love");
    }
}

public class MainClass {
    public static void main(String[] args) {
    Car obj = new Toyota(); // Abstraction of drive method
    obj.drive();

    // Hidden inner class
    Car c1 = new Car() {
        @Override
        public void drive() {
            System.out.println("This is hidden car method");
        }
    };
    c1.drive();

    // lambda expression
    Car c2=()-> System.out.println("Hidden class2 object");
    c2.drive();
    }
}
