public class ex02{
 public static void main(String[] args) {
    Tarefa t = new Tarefa();

    System.out.println(">>> Chamando Run() direto:");
    new Thread(t).run();
    System.out.println("Thread que executou" + Thread.currentThread().getName());


    System.out.println(">>> Chamando start() direto:");
    new Thread(t, "Trabalhador").start();
    try {
        Thread.sleep(100);
    } catch (InterruptedException e){
        
    }
 }   
}