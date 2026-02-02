class ThreadDemo2 implements Runnable {

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Child Thread: " + i);
        }
    }

    public static void main(String[] args) {
        ThreadDemo2 td = new ThreadDemo2();
        Thread t1 = new Thread(td);
        t1.start(); // Starts the child thread

        for (int i = 1; i <= 5; i++) {
            System.out.println("Main Thread: " + i);
        }
    }

}