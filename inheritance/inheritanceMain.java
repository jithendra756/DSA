package inheritance;

public class inheritanceMain {
    public static void main(String[] args) {
        parent p = new parent();
        System.out.println("parent a: "+p.a);
        p.show();

        parent pc = new child();
        System.out.println("parent type child: "+pc.a);
        pc.show();

        child c = new child();
        System.out.println("child: "+c.a);
        c.show();
    }
}
