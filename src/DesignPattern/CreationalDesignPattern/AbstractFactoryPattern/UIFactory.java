package DesignPattern.CreationalDesignPattern.AbstractFactoryPattern;

import DesignPattern.CreationalDesignPattern.AbstractFactoryPattern.Component.Button;
import DesignPattern.CreationalDesignPattern.AbstractFactoryPattern.Component.Checkbox;

public interface UIFactory {
    Button createButton();
    Checkbox createCheckBox();
}
