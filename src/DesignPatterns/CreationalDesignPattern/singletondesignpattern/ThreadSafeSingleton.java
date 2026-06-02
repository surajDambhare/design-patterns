package DesignPatterns.CreationalDesignPattern.singletondesignpattern;

/*
The entire method body is synchronized on the class.
This ensures that only one thread can enter this block at a time.
Therefore, no two threads can simultaneously create two different instances.

⚠️ The Problem — Performance (Not Safety)
Even after the first instance is created, every call to getInstance() will still acquire the class-level lock
(synchronized (ThreadSafeSingleton.class)), even though it’s no longer necessary.

That makes it slow if getInstance() is called frequently by many threads.

*/
public class ThreadSafeSingleton {
    private static ThreadSafeSingleton instance = null;

    private ThreadSafeSingleton(){
        System.out.println("Thread Safe Singleton Constructor Called....!");
    }

    public static ThreadSafeSingleton getInstance(){
      synchronized (ThreadSafeSingleton.class) {
            if (instance == null) {
                instance = new ThreadSafeSingleton();
            }
            return instance;
        }
    }

    public static void main(String[] args) {
//        ThreadSafeSingleton s1 = ThreadSafeSingleton.getInstance();
//        ThreadSafeSingleton s2 = ThreadSafeSingleton.getInstance();
//
//        System.out.println(s1 == s2);

        Runnable task = () -> {
            ThreadSafeSingleton s1 = ThreadSafeSingleton.getInstance();
            System.out.println(Thread.currentThread().getName() + " -> " + s1.hashCode());
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();
    }
}

