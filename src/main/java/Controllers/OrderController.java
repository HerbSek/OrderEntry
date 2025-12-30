/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controllers;

import Entities.*;
import Services.OrderEntryService;
import jakarta.annotation.*;
import jakarta.enterprise.context.*;
import jakarta.inject.*;

/**
 *
 * @author sekpe
 */
@RequestScoped
@Named("OrderBean")
public class OrderController {
    
    @Inject 
    OrderEntryService os;
           
    
    Order order;

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }
    
    
    @PostConstruct
    public void init(){
   
        order = new Order();
        order.setCustomer(new Customer());
    }
    
    
    public void createOrder(){
        Customer c = os.checkId(order.getCustomer().getId());
        order.setCustomer(c);
        os.createOrder(order);
        
    }
    
}
