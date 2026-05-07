public class Super1 extends Super{
    int a = 343;
    public void print(){
        System.out.println(a);
        System.out.println(super.a);
    }
    public void display(){
        super.display();
        System.out.println("===============");
        for(int i = 5; i>0; i--){
            System.out.println(i);
        }
    }
    public static void main(String[] args) {
        Super1 s = new Super1();
        s.print();
        s.display();
    }
}
