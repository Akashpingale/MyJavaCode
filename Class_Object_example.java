class Car{
    String color;
    int speed;
    void drive(){
        System.out.println("car is driving at speed of:" + speed);
    }
}

public class Class_Object_example {
    public static void main(String[] args) {
        Car mycar = new Car();
        mycar.color = "Black";
        mycar.speed = 230 ;
        System.out.println("Color of my car is :" + mycar.color);
        mycar.drive();
    }}
    
