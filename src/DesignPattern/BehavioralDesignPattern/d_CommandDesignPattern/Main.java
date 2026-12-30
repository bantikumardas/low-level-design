package DesignPattern.BehavioralDesignPattern.d_CommandDesignPattern;

public class Main {
    public static void main(String[] args) {
        Television television = new Television();

        TurnOnCommand turnOnCommand = new TurnOnCommand();
        turnOnCommand.setTelevision(television);

        TurnOfCommand turnOffCommand = new TurnOfCommand();
        turnOffCommand.setTelevision(television);

        RemoteControl remote = new RemoteControl();

        remote.setCommand(turnOnCommand);
        remote.pressButton();

        remote.setCommand(turnOffCommand);
        remote.pressButton();
    }
}
