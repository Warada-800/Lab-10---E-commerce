import java.util.List;

import DataModels.*;
import DecoratorPattern.*;
import FactoryMethodPattern.*;
import ObserverPattern.*;
import StrategyPattern.*;
/**
 *
 */
public class ManualTestRunner {
    public static void main(String[] args) {
        System.out.println(" --- E-commerce System Simulation ---");

        // --- 1. Setup ---
        Product laptop = new Product("P001","laptop",30000.0);
        Product mouse = new Product("P002","Viper_V3_pro",800.0);
        Order myOrder = new Order("ORD-001", List.of(laptop,mouse),"customer@example.com");

        OrderCalculator calculator = new OrderCalculator();
        ShipmentFactory ShipmentFactory = new ShipmentFactory();

        OrderProcessor orderProcessor = new OrderProcessor();
        InventoryService Inventory = new InventoryService();
        EmailService emailer = new EmailService();
        orderProcessor.register(Inventory);
        orderProcessor.register(emailer);

        System.out.println("--- 2. Testing Strategy Pattern (Discount) ---");
        double originalPrice = myOrder.getTotalPrice();
        System.out.println("Original Price "+ originalPrice);

        DiscountStrategy tenPercentOff = new PercentageDiscount(10);
        double priceAferPercentage = calculator.calculateFinalPrice(myOrder, tenPercentOff);
        System.out.println("Price with 10% discount:"+ priceAferPercentage);

        DiscountStrategy FiveHundredOff = new FixedDiscount(500);
        double priceAferFixed = calculator.calculateFinalPrice(myOrder, FiveHundredOff);
        System.out.println("Price with 500 THB discount:"+ priceAferFixed);
        
        System.out.println("\n--- 3. Testing Factory and Decoration Pattern (Shipment)---");
        Shipment standardShipment = ShipmentFactory.createShipment("STANDARD");
        System.out.println("Base Shipment: " + standardShipment.getInfo() + ", cost: " + standardShipment.getCost());

        Shipment giftwarrped = new GiftWrapDecorator(standardShipment);
        System.out.println("Decoration: " + giftwarrped.getInfo() + ", cost: "+giftwarrped.getCost());

        Shipment fullyLoaded = new InsuranceDecorator(standardShipment, myOrder);
        System.out.println("Fully Decoration: "+ fullyLoaded.getInfo() + ", cost: " +fullyLoaded.getCost());

        System.out.println("\n--- 4. Printing Final Summary ---");
        double finalPrice = priceAferPercentage;
        double total = finalPrice+fullyLoaded.getCost();
        System.out.println("Final price after discount: "+finalPrice);
        System.out.println("Final shipment cost: "+fullyLoaded.getCost());
        System.out.println("TOTAL TO PAY: "+total);

        // --- 5. Testing Observer pattern (Processing Order) ---
        orderProcessor.procressOrder(myOrder);
    }
}