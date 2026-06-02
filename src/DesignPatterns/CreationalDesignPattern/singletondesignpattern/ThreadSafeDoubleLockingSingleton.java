package DesignPatterns.CreationalDesignPattern.singletondesignpattern;

public class ThreadSafeDoubleLockingSingleton {
    private static ThreadSafeDoubleLockingSingleton instance = null;

    private ThreadSafeDoubleLockingSingleton(){
        System.out.println("Thread Safe Double Lock Singleton Constructor Called....!");
    }


    //T1 & T2 will enter then t1 will take the lock and check the instance is null then create the instance and lock is released.
    // T2 will aquire the lock and then check instance == null or not if not null then return same instance
    public static ThreadSafeDoubleLockingSingleton getInstance(){
        if(instance == null){
            synchronized (ThreadSafeDoubleLockingSingleton.class){
                if(instance == null){
                    instance = new ThreadSafeDoubleLockingSingleton();
                }
            }
        }

        return instance;
    }
    public static void main(String[] args) {
      Runnable task = () -> {
          ThreadSafeDoubleLockingSingleton instance = ThreadSafeDoubleLockingSingleton.getInstance();
          System.out.println(Thread.currentThread().getName() + " -> " + instance.hashCode());
      };

      Thread t1 = new Thread(task);
      Thread t2 = new Thread(task);
      t1.start();
      t2.start();

    }
}
