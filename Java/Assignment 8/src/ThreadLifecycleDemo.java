public class ThreadLifecycleDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread mainThread = Thread.currentThread();

        Thread worker = new Thread(() -> {
            System.out.println("Inside worker (RUNNABLE): " + Thread.currentThread().getState());
            try {
                // Worker sleeps -> enters TIMED_WAITING
                Thread.sleep(600);
                // Check mainThread state while main is blocked inside worker.join() -> WAITING
                System.out.println("Main thread state during join(): " + mainThread.getState());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "WorkerThread");

        System.out.println("1. After creation: " + worker.getState()); // NEW

        worker.start();
        System.out.println("2. Right after start(): " + worker.getState()); // RUNNABLE

        Thread.sleep(150);
        System.out.println("3. While worker is sleeping: " + worker.getState()); // TIMED_WAITING

        worker.join(); // Main thread waits until worker finishes
        System.out.println("4. After join() completes: " + worker.getState()); // TERMINATED
    }
}
