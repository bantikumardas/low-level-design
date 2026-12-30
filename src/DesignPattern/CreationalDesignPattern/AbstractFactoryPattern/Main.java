package DesignPattern.CreationalDesignPattern.AbstractFactoryPattern;

import DesignPattern.CreationalDesignPattern.AbstractFactoryPattern.Component.Button;
import DesignPattern.CreationalDesignPattern.AbstractFactoryPattern.Component.Checkbox;

public class Main {
    public  static void main(String[] args) {
        UIFactory factory = new WindowsFactory();

        Button button = factory.createButton();
        Checkbox checkbox = factory.createCheckBox();

        button.render();
        checkbox.render();
    }
}
