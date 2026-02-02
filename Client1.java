class Client1{

    public static void main(String[] args) {
        Display d = new Display();

        MyThread t1 = new MyThread(d, "Thread-1");
        MyThread t2 = new MyThread(d, "Thread-2");
        MyThread t3 = new MyThread(d, "Thread-3");
        MyThread t4 = new MyThread(d, "Thread-4");

        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }

}