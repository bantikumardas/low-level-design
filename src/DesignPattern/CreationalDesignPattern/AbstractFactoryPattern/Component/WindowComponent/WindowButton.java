package DesignPattern.CreationalDesignPattern.AbstractFactoryPattern.Component.WindowComponent;

import DesignPattern.CreationalDesignPattern.AbstractFactoryPattern.Component.Button;

public class WindowButton implements Button {
    @Override
    public void render() {
        System.out.println("Rendering a button in Windows style");
    }
}
