class ThreadDemo4 {

    public static void main(String[] args) {

        for (int i = 1; i <= 5; i++) {
            System.out.println("Main Thread: " + i);
            try {
                Thread.sleep(2000,900);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }

    }

}