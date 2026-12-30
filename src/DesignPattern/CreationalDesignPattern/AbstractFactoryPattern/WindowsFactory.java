package DesignPattern.CreationalDesignPattern.AbstractFactoryPattern;

import DesignPattern.CreationalDesignPattern.AbstractFactoryPattern.Component.Button;
import DesignPattern.CreationalDesignPattern.AbstractFactoryPattern.Component.Checkbox;
import DesignPattern.CreationalDesignPattern.AbstractFactoryPattern.Component.WindowComponent.WindowButton;
import DesignPattern.CreationalDesignPattern.AbstractFactoryPattern.Component.WindowComponent.WindowCheckbox;

public class WindowsFactory implements UIFactory{
    @Override
    public Button createButton() {
        return new WindowButton();
    }

    @Override
    public Checkbox createCheckBox() {
        return new WindowCheckbox();
    }
}
