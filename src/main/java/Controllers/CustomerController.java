/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controllers;

import Entities.Customer;
import Services.OrderEntryService;
import jakarta.annotation.*;
import jakarta.enterprise.context.*;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.IOException;
import java.io.Serializable;
import java.util.List;

/**
 *
 * @author sekpe
 */
@RequestScoped
@Named("customerBean")
public class CustomerController implements Serializable{
    
    @Inject
    OrderEntryService cs;
    // Customer object here.
    Customer c;
    FacesContext context = FacesContext.getCurrentInstance();
    
   // private String customerId;
    
    List<Customer> allCustomers;

    
    @PostConstruct
    public void init(){
         String id = context.getExternalContext()
                .getRequestParameterMap()
                .get("customerId");

        if (id != null) {
            c = cs.checkId(Long.valueOf(id)); // EDIT
        } else {
            c = new Customer(); // CREATE
        }
        
        //////////////////////////////////
        allCustomers = cs.allCustomers();
    }
    
   

    public List<Customer> getAllCustomers() {
        return allCustomers;
    }

    public void setAllCustomers(List<Customer> allCustomers) {
        this.allCustomers = allCustomers;
    }
    
    public void createCustomer() throws IOException{
       Customer check = cs.checkEmail(c.getEmail());
       if(check == null){
         cs.createCustomer(c);
         context.addMessage(null,new FacesMessage(FacesMessage.SEVERITY_INFO,"Customer "+ c.getName() + "Created!", null));
         context.getExternalContext().redirect("customers.xhtml");
       }
       else{
           cs.updateCustomer(c);
           context.addMessage(null,new FacesMessage(FacesMessage.SEVERITY_INFO,"Customer Updated", null));
           context.getExternalContext().redirect("customers.xhtml");
       }   
    }

    public void deleteCustomer(Long id) throws IOException{
        cs.deleteCustomer(id);
        context.getExternalContext().redirect("customers.xhtml");
    }
    
    public OrderEntryService getCs() {
        return cs;
    }

    public void setCs(OrderEntryService cs) {
        this.cs = cs;
    }

    public Customer getC() {
        return c;
    }

    public void setC(Customer c) {
        this.c = c;
    }

    public FacesContext getContext() {
        return context;
    }

    public void setContext(FacesContext context) {
        this.context = context;
    }
    
  
    
    
}
