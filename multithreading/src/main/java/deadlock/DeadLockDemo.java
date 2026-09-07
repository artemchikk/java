package deadlock;

public class DeadLockDemo {
    private static final Object LOCK_1 = new Object();
    private static final Object LOCK_2 = new Object();

    public static void main(String[] args) {

        Thread thread1 = new Thread(() -> {
            synchronized (LOCK_1) {
                System.out.println("Поток 1 захватил LOCK_1");

                sleep();

                System.out.println("Поток 1 пытается захватить LOCK_2");

                synchronized (LOCK_2) {
                    System.out.println("Поток 1 захватил LOCK_2");
                }
            }
        }, "Thread-1");

        Thread thread2 = new Thread(() -> {
            synchronized (LOCK_2) {
                System.out.println("Поток 2 захватил LOCK_2");

                sleep();

                System.out.println("Поток 2 пытается захватить LOCK_1");

                synchronized (LOCK_1) {
                    System.out.println("Поток 2 захватил LOCK_1");
                }
            }
        }, "Thread-2");

        thread1.start();
        thread2.start();
    }

    private static void sleep() {
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
