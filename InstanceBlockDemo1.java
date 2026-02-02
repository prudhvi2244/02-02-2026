class InstanceBlockDemo1 {

    InstanceBlockDemo1() {
        System.out.println("Constructor called");
    }

    {
        System.out.println("Instance block-1 called");
    }

    public static void main(String[] args) {
        InstanceBlockDemo1 obj1 = new InstanceBlockDemo1();
        InstanceBlockDemo1 obj2 = new InstanceBlockDemo1();
    }

    {
        System.out.println("Instance block-2 called");
    }

    static {
        System.out.println("Static block-1 called");
    }
    static {
        System.out.println("Static block-2 called");
    }

}