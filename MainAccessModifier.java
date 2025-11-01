class Demo {
    public void publicMethod() {
        System.out.println("This is a public method.");
    }
    private void privateMethod() {
        System.out.println("This is a private method.");
    }
    protected void protectedMethod() {
        System.out.println("This is a protected method.");
    }

    void defaultMethod() {
        System.out.println("This is a default method.");
    }

    void callPrivate() {
        privateMethod();
    }
}

public class MainAccessModifier {
    public static void main(String[] args) {
        Demo obj = new Demo();

        obj.publicMethod();
        obj.callPrivate();
        obj.protectedMethod();
        obj.defaultMethod();
    }
}
