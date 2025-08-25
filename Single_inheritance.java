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
public class Single_inheritance {
    public static void main(String[] args) {
        Mahabharat obj = new Mahabharat(); 
        obj.ramayan(); 
        obj.writer();  
    }
}
