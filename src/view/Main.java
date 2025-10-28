package view;

import model.items.Product;
import model.taxes.IPI;
import model.taxes.ICMS;
import model.taxes.Tax;

public class Main {

	public static void main(String[] args) {
	// testar produto 
		Product car = new Product ("Pulse",120000.0, 2000.0,3200.0,0.5);
		Tax ipi = new IPI("auto");
		car.addTax(ipi);
	
		
		System.out.println("Preço carro"+ car.calculateFinalPrice());
				
		
	}
}
