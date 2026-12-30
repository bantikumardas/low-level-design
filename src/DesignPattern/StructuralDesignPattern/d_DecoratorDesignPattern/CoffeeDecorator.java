package DesignPattern.StructuralDesignPattern.d_DecoratorDesignPattern;

public abstract class CoffeeDecorator implements Coffee{
    protected final Coffee coffee;

    public  CoffeeDecorator(Coffee coffee) {
        this.coffee=coffee;
    }

    @Override
    public double getCost(){
        return coffee.getCost();
    }

    @Override
    public String getDescription(){
        return coffee.getDescription();
    }
}
