public class Method_overloadinng {
    int add (int a, int b){
        return a+b ;
    }
    int add (int a, int b, int c){
        return a+b+c ;
    }
    public static void main(String[] args){
        Method_overloadinng obj = new Method_overloadinng();
    System.out.println("Addition of two number is:" + obj.add(10,20));
    System.out.println("Addition of three number is: " + obj.add(10,20,30));
    }
}
//method overloading means same method name but diffrent types of parameters or argument
//add is same method name