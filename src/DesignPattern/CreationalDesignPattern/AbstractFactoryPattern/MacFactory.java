package DesignPattern.CreationalDesignPattern.AbstractFactoryPattern;

import DesignPattern.CreationalDesignPattern.AbstractFactoryPattern.Component.Button;
import DesignPattern.CreationalDesignPattern.AbstractFactoryPattern.Component.Checkbox;
import DesignPattern.CreationalDesignPattern.AbstractFactoryPattern.Component.MacComponent.MacButton;
import DesignPattern.CreationalDesignPattern.AbstractFactoryPattern.Component.MacComponent.MacCheckbox;

public class MacFactory implements UIFactory{
    @Override
    public Button createButton() {
        return new MacButton();
    }

    @Override
    public Checkbox createCheckBox() {
        return new MacCheckbox();
    }
}
