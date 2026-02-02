class ThreadDemo3 {

    public static void main(String[] args) {

        System.out.println("Current Thread: " + Thread.currentThread().getName());
        Thread.currentThread().setName("MyMainThread");
        System.out.println("After name change: " + Thread.currentThread().getName());

        System.out.println("Main Thread Priority: " + Thread.currentThread().getPriority());

        Thread.currentThread().setPriority(Thread.MAX_PRIORITY);

        System.out.println("After priority change: " + Thread.currentThread().getPriority());

    }

}