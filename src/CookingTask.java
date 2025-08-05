public class CookingTask extends Thread{
    private String task;

    CookingTask(String task){
        this.task =task;
    }
    public void run(){
        System.out.println(task+"get the foo name :"+Thread.currentThread().getName());
    }

    public static void main(String[] args) {

        Thread t1 = new CookingTask("pasta");
        Thread t2 = new CookingTask("Badam");
        Thread t3 = new CookingTask("milk");


        t1.start();
        t2.start();
        t3.start();
    }
}
