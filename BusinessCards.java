class BusinessCards extends Thread {

    @Override
    public void run() {
        BusinessDetails bd = new BusinessDetails();
        try {
            bd.start();
            bd.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        for (int i = 1; i <= 5; i++) {
            System.out.println("Business Cards Thread: " + i);
        }
    }

}