public class Ex4Interrupt {
    public static void main(String[] args) {
        Thread t = new Thread("Monitor");
        t.start();

        t.interrupt();

        try {
            t.join();
        } catch (InterruptedException e){
            
        }
        System.out.println("[main] Monitor enterrado pela Thread principal");
    }
}