class student{
    void printname(){
        System.out.println("name of student is : akash");
    }
}

class studentclass{
    void printclass(){
        System.out.println("name of class is : sy btech cse");
    }
}
public class main{
public static void main(String[] args){
student s1 = new student();
studentclass sc1 = new studentclass();
s1.printname();
sc1.printclass();
}
}

