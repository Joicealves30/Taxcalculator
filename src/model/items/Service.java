package model.items;

import model.taxes.Tax;

public class Service extends Item {
    private Double profits; // margem de lucro

    public Service(String name, Double cost, Double profits) {
        super(name, cost);
        this.profits = profits;
    }

    public Double getProfits() {
        return profits;
    }

    @Override
    public Double calculateFinalPrice() {
        double totalTaxes = 0.0;

        for (Tax tax : getTaxes()) {
            totalTaxes += tax.calculateTax(this);
        }

        
        double totalCost = getCost() + totalTaxes;

        
        double profitsValue = totalCost * profits;

       
        return totalCost + profitsValue;
    }

    private Tax[] getTaxes() {
        
        return new Tax[0];
    }
}
