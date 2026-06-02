package DesignPatterns.CreationalDesignPattern.singletondesignpattern;

/*
Your Code — Eager Initialization
private static ThreadSafeEagerSingleton instance = new ThreadSafeEagerSingleton();


✅ This means:
The instance is created as soon as the class is loaded into memory — even before getInstance() is called.
JVM ensures this happens only once, so it’s thread-safe by default (no need for synchronization).

✅ Advantages of Eager Initialization
Advantage	Explanation
Thread-Safe by Design ->	Class loading in Java is thread-safe. So no race condition occurs — no need for synchronized or volatile.
Simple Implementation ->	The code is straightforward — no double-check logic or locks needed.
Fast Access	->              Subsequent calls to getInstance() are O(1) — just a return statement.
⚠️ Disadvantages of Eager Initialization

This is what you noticed correctly — it can waste memory or cause startup delays in large applications.

Disadvantage	Explanation
Memory Waste (if unused) -> 	The object is created even if your application never uses it. If it’s a heavy object (database connection pool, large cache, etc.), that’s wasted memory.
Slower Startup -> 	During application startup, class loading triggers instance creation — so your app may take longer to start.
Dependency Order Issues	 -> If the Singleton depends on other resources (files, network, config), those may not yet be initialized when the instance is created.
No Lazy Loading -> 	You lose the flexibility of creating the instance only when it’s actually needed.
*/
public class ThreadSafeEagerSingleton {
    private static ThreadSafeEagerSingleton instance = new ThreadSafeEagerSingleton();

    private ThreadSafeEagerSingleton() {
        System.out.println("Singleton Constructor Called!");
    }

    public static ThreadSafeEagerSingleton getInstance() {
        return instance;
    }


    public static void main(String[] args) {
//        ThreadSafeEagerSingleton s1 = ThreadSafeEagerSingleton.getInstance();
//        ThreadSafeEagerSingleton s2 = ThreadSafeEagerSingleton.getInstance();
//
//        System.out.println(s1 == s2);

        Runnable task = () -> {
            ThreadSafeEagerSingleton instance = ThreadSafeEagerSingleton.getInstance();
            System.out.println(Thread.currentThread().getName() + " -> " + instance.hashCode());
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        t1.start();
        t2.start();

    }
}
