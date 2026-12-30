package DesignPattern.CreationalDesignPattern.AbstractFactoryPattern.Component.WindowComponent;

import DesignPattern.CreationalDesignPattern.AbstractFactoryPattern.Component.Checkbox;

public class WindowCheckbox implements Checkbox {
    @Override
    public void render() {
        System.out.println("Rendering a checkbox in Windows style");
    }
}
