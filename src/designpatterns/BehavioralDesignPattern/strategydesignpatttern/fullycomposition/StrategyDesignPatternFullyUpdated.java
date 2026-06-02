package DesignPatterns.BehavioralDesignPattern.strategydesignpatttern.fullycomposition;

//In this code, we will use fully composition over inheritance.
/*
Pure Strategy Pattern (No Inheritance)
🔍 Structure
Only one main class: Robot
Robot has references to interfaces:
Talkable, Walkable, Flyable, Projectable
Behaviors are injected via constructor
You can change behavior at runtime using setter methods.

💡 Key Idea
Uses composition only (no inheritance).
“Behavior” changes are achieved by plugging in different strategy objects.
Example: new Robot(new NormalWalk(), new NoTalk(), new NormalFly(), new WorkerProjection())

✅ Advantages
No need to create new subclasses.
Easier to maintain and extend.
Follows “composition over inheritance” — the main principle of the Strategy Pattern.
Can dynamically switch behaviors at runtime (flexible).

⚠️ Limitation
If you need different robot types with extra properties, you’ll have to add logic manually.

*/


interface WalkableRobot{
    void walk();
}

class NormalWalk implements WalkableRobot {
    @Override
    public void walk() {
        System.out.println("Walking Normally........!");
    }
}

class NoWalk implements WalkableRobot {
    @Override
    public void walk() {
        System.out.println("Cannot Walk....!");
    }
}


interface Talkable{
    void talk();
}

class NormalTalk implements Talkable {
    @Override
    public void talk() {
        System.out.println("Talking Normally......!");
    }
}

class NoTalk implements Talkable {

    @Override
    public void talk() {
        System.out.println("Cannot Talk.....!");
    }
}


interface Flyable{
    void fly();
}

class NormalFly implements Flyable {
    @Override
    public void fly() {
        System.out.println("Flying Normally......!");
    }
}

class NoFly implements Flyable {
    @Override
    public void fly() {
        System.out.println("Cannot Fly......!");
    }
}


interface Projectable{
    void projection();
}

class FriendlyProjection implements Projectable{
    @Override
    public void projection() {
        System.out.println("Displaying friendly companion features...");
    }
}

class WorkerProjection implements Projectable{
    @Override
    public void projection() {
        System.out.println("Displaying worker efficiency stats...");
    }
}

class Robot{
    WalkableRobot walkableRobot;
    Talkable talkable;
    Flyable flyable;
    Projectable projectable;

    public Robot(Talkable talkable, WalkableRobot walkableRobot, Flyable flyable, Projectable projectable) {
        this.talkable = talkable;
        this.walkableRobot = walkableRobot;
        this.flyable = flyable;
        this.projectable = projectable;
    }

    // Delegating behaviors
    public void talk() {
        talkable.talk();
    }
    public void walk() {
        walkableRobot.walk();
    }
    public void fly() {
        flyable.fly();
    }
    public void projection() {
        projectable.projection();
    }

    public void setWalkableRobot(WalkableRobot w){
        this.walkableRobot = w;
    }

    public void setTalkable(Talkable t){
        this.talkable = t;
    }

    public void setFlyable(Flyable f){
        this.flyable = f;
    }

    public void setProjectable(Projectable p){
        this.projectable = p;
    }
}
public class StrategyDesignPatternFullyUpdated {

    public static void main(String[] args) {
      Robot companionRobot = new Robot(new NormalTalk(), new NormalWalk(), new NoFly(), new FriendlyProjection());
      companionRobot.talk();
      companionRobot.walk();
      companionRobot.fly();
      companionRobot.projection();
      System.out.println("----------------------------------------------------");

        // Worker Robot
        Robot worker = new Robot(
                new NoTalk(),
                new NoWalk(),
                new NormalFly(),
                new WorkerProjection()
        );
        worker.talk();
        worker.walk();
        worker.fly();
        worker.projection();
    }
}
