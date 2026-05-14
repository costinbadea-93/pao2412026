package thread;

public class ThreadTask extends Thread{

    @Override
    public void run() {
       iterate();
    }

    public synchronized void iterate() {
//        synchronized (this) {
            for (int i = 0; i < 10; i++) {
                System.out.println(i);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
//        }

        /// alt cod nesincronizat


    }

//    public synchronized void iterate() {
//            for (int i = 0; i < 10; i++) {
//                System.out.println(i);
//            }
//    }
}
