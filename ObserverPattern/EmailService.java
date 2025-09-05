package ObserverPattern;

import DataModels.*;
/**
 * Concrete Observer : ระบบส่งอีเมล
 */
public class EmailService implements OrderObserver{

    public void update(Order order) {
       System.out.println("[Email Service] Confirmation email sent to : "+ order.customerEmail() + "for order: "+ order.orderId());
    }
    
}
