package DesignPattern.BehavioralDesignPattern.d_CommandDesignPattern;

public class TurnOnCommand implements  Command {
    private Television television;
    public void  setTelevision(Television television) {
        this.television = television;
    }
    @Override
    public void execute() {
        this.television.turnOn();
    }
}
