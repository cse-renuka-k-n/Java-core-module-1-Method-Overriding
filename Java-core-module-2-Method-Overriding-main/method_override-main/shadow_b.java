public class shadow_b {
    public static void display(){
        System.out.println("Bye");
    }
    public static void main(String[] args) {
        display();
        shadow_a.display();
    }
}
