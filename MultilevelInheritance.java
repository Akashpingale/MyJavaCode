class History {
    void ramayan() {
        System.out.println("Writer of Ramayan is Valmiki Rishi");
    }
}
class Mahabharat extends History {
    void writer() {
        System.out.println("Writer of Mahabharat is Ved Vyas");
    }
}
class Geeta extends Mahabharat {
    void message() {
        System.out.println("Message of Bhagavad Geeta is given by Lord Krishna");
    }
}
public class MultilevelInheritance {
    public static void main(String[] args) {
        Geeta obj = new Geeta();  
        obj.ramayan();  
        obj.writer();    
        obj.message();  
}
}
