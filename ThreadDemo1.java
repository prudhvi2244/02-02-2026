class ThreadDemo1 extends Thread {

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Child Thread: " + i);
        }
    }

    public static void main(String[] args) {

        ThreadDemo1 t1 = new ThreadDemo1();
        t1.start(); // Starts the child thread

        for (int i = 1; i <= 5; i++) {
            System.out.println("Main Thread: " + i);
        }

    }

}