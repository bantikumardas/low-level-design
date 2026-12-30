package DesignPattern.CreationalDesignPattern.AbstractFactoryPattern.Component.MacComponent;

import DesignPattern.CreationalDesignPattern.AbstractFactoryPattern.Component.Button;

public class MacButton implements Button {
    @Override
    public void render() {
        System.out.println("Rendering a button in Mac style");
    }
}
