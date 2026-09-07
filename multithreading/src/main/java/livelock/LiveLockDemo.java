package livelock;

public class LiveLockDemo {

    private static class Worker {

        private final String name;
        private volatile boolean active = true;

        public Worker(String name) {
            this.name = name;
        }

        public boolean isActive() {
            return active;
        }

        public void work(Worker otherWorker) {
            while (active) {

                if (otherWorker.isActive()) {
                    System.out.println(
                            name + ": другой поток активен, уступаю ему"
                    );

                    sleep();
                    continue;
                }

                System.out.println(name + ": выполняю работу");
                active = false;
            }
        }
    }

    public static void main(String[] args) {

        Worker worker1 = new Worker("Поток 1");
        Worker worker2 = new Worker("Поток 2");

        Thread thread1 = new Thread(
                () -> worker1.work(worker2),
                "Thread-1"
        );

        Thread thread2 = new Thread(
                () -> worker2.work(worker1),
                "Thread-2"
        );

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
