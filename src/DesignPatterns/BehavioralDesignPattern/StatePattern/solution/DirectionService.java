package DesignPatterns.BehavioralDesignPattern.StatePattern.solution;

public class DirectionService {
    private TransportationMode mode;

    public DirectionService(TransportationMode mode){
        this.mode = mode;
    }

    public void setMode(TransportationMode mode) {
        this.mode = mode;
    }

    public int getETA(){
       return mode.calcETA();
    }

    public String getDirection(){
        return mode.getDirection();
    }
}
