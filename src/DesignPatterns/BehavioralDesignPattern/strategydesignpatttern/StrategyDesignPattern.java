package DesignPatterns.BehavioralDesignPattern.strategydesignpatttern;
/*
🔍 Structure
Robot → abstract class
CompanionRobot and WorkerRobot → inherit from Robot
Each robot type (CompanionRobot, WorkerRobot) defines its own projection() method.
Behaviors like walk(), talk(), fly() are handled by strategy interfaces.

💡 Key Idea
You combined inheritance + composition:
Inheritance → for creating different robot types
Composition (Strategy) → for assigning behaviors dynamically

⚠️ Limitation
Every time you want a new robot type, you must create a new subclass.
Example: “ChefRobot”, “GuardRobot” → new classes again.
Harder to maintain or extend when robot count grows.

✅ When It’s Okay
Use this version only if robot types differ a lot in structure, not just behavior.

*/

// --- Strategy Interface for Walk ---
interface WalkableRobot{
    void walk();
}

class NormalWalk implements WalkableRobot{
    @Override
    public void walk() {
        System.out.println("Walking Normally........!");
    }
}

class NoWalk implements WalkableRobot{
    @Override
    public void walk() {
        System.out.println("Cannot Walk....!");
    }
}


interface Talkable{
    void talk();
}

class NormalTalk implements Talkable{
    @Override
    public void talk() {
        System.out.println("Talking Normally......!");
    }
}

class NoTalk implements Talkable{

    @Override
    public void talk() {
        System.out.println("Cannot Talk.....!");
    }
}


interface Flyable{
    void fly();
}

class NormalFly implements Flyable{
    @Override
    public void fly() {
        System.out.println("Flying Normally......!");
    }
}

class NoFly implements Flyable{
    @Override
    public void fly() {
        System.out.println("Cannot Fly......!");
    }
}

abstract class Robot{
    protected WalkableRobot walkableRobot;
    protected Talkable talkable;
    protected Flyable flyable;

    public Robot(WalkableRobot walkableRobot, Talkable talkable, Flyable flyable){
        this.walkableRobot = walkableRobot;
        this.talkable = talkable;
        this.flyable = flyable;
    }

    public void walk(){
        walkableRobot.walk();
    }

    public void talk(){
        talkable.talk();
    }

    public void fly(){
        flyable.fly();
    }

    public abstract void projection();
}

//Concrete Class Robot Type
class CompanionRobot extends Robot{

    public CompanionRobot(WalkableRobot w, Talkable t, Flyable f){
        super(w, t, f);
    }

    @Override
    public void projection() {
        System.out.println("Displaying friendly companion features...");
    }
}

class WorkerRobot extends Robot{
    public WorkerRobot(WalkableRobot w, Talkable t, Flyable f){
        super(w, t, f);
    }

    @Override
    public void projection() {
        System.out.println("Displaying worker efficiency stats...");
    }

}
public class StrategyDesignPattern {

    public static void main(String[] args) {
        Robot r1 = new CompanionRobot(new NormalWalk(), new NormalTalk(), new NoFly());
        r1.walk();
        r1.talk();
        r1.fly();
        r1.projection();

        System.out.println("------------------------------------------");

        Robot r2 = new WorkerRobot(new NoWalk(), new NoTalk(), new NormalFly());
        r2.walk();
        r2.talk();
        r2.fly();
        r2.projection();

        System.out.println("------------------------------------------");

    }
}
