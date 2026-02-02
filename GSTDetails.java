class GSTDetails extends Thread {

    @Override
    public void run() {
        BusinessCards bc = new BusinessCards();
        try {
            bc.start();
            bc.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        for (int i = 1; i <= 5; i++) {
            System.out.println("GST Details Thread: " + i);
        }
    }

}