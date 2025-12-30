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
import jakarta.faces.view.*;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.IOException;
import java.io.Serializable;
import java.util.List;

/**
 *
 * @author sekpe
 */
@ViewScoped
@Named("customerBean")
public class CustomerController implements Serializable{
    
    @Inject
    OrderEntryService cs;
    // Customer object here.
    Customer c;
   
    
   // private String customerId;
    
    List<Customer> allCustomers;
    
    private String checkEmail;

    public String getCheckEmail() {
        return checkEmail;
    }

    public void setCheckEmail(String checkEmail) {
        this.checkEmail = checkEmail;
    }
    
    @PostConstruct
    public void init(){
         FacesContext context = FacesContext.getCurrentInstance();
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
    
   public String createCustomer() throws IOException {
    FacesContext context = FacesContext.getCurrentInstance();
    
    if (c.getId() == null) { // New customer
        // Check if email already exists
        Customer check = cs.checkEmail(c.getEmail());
        if (check != null) {
            context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Customer already exists", null));
            return null;
        }
        cs.createCustomer(c);
        context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Customer " + c.getName() + " created!", null));
    } else {
        // Existing customer → update
        cs.updateCustomer(c);
        context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Customer " + c.getName() + " updated!", null));
    }

    return "customers?faces-redirect=true";
}


    public String deleteCustomer(Long id) throws IOException{
        cs.deleteCustomer(id);
        return "customers?faces-redirect=true";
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
  
    
    
}
