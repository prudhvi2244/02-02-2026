class Display{

    public synchronized void wish(String name){
        for(int i=1;i<=5;i++){
            System.out.println("Good Morning : "+name);
            try{
                Thread.sleep(2000);
            }catch(InterruptedException e){
                e.printStackTrace();
            }
        }
    }
    
}