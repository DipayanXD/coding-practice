public class ThreadLifecycle {
    public static void main(String[] args) throws InterruptedException {
        Thread t = new Thread(() -> {
            System.out.println("Running: " + Thread.currentThread().getState());
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        System.out.println("Before start: " + t.getState());
        t.start();
        while (t.getState() != Thread.State.TIMED_WAITING && t.isAlive())
            Thread.sleep(10);
        System.out.println("During sleep: " + t.getState());
        t.join();
        System.out.println("After join: " + t.getState());
    }
}
