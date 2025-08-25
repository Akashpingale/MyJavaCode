public class Method_overloading1 {
    int Square (int side){
        return side*side;
    }

    double  Square (double side){
        return side*side;
    }
    public static void main(String[] args){
        Method_overloading1 area = new Method_overloading1();
        System.out.println("Area of square ininteger:" + area.Square(5));
        System.out.println("Area of square in double value:" + area.Square(55.55));
    }
}
//second type of method overloading same method name but diffrent type of datatypes
