package DesignPattern.CreationalDesignPattern.AbstractFactoryPattern.Component.MacComponent;

import DesignPattern.CreationalDesignPattern.AbstractFactoryPattern.Component.Checkbox;

public class MacCheckbox implements Checkbox {
    @Override
    public void render() {
        System.out.println("Rendering a checkbox in Mac style");
    }
}
