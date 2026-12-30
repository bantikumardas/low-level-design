package DesignPattern.StructuralDesignPattern.d_DecoratorDesignPattern;

public class ChocolateDecorator extends CoffeeDecorator{
    public ChocolateDecorator(Coffee coffee) {
        super(coffee);
    }
    @Override
    public double getCost(){
        return super.getCost()+30;
    }

    @Override
    public String getDescription(){
        return super.getDescription()+", Chocolate";
    }
}
