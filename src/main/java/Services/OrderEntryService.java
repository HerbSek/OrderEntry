/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Services;

import Entities.Customer;
import jakarta.enterprise.context.*;
import jakarta.persistence.*;
import jakarta.transaction.Transactional;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author sekpe
 */

@ApplicationScoped
public class OrderEntryService {
    
    @PersistenceContext
    EntityManager cm;
    
    
    // Create customer 
    @Transactional
    public void createCustomer(Customer customer){
        try{
        cm.persist(customer);
        cm.flush();
        }
        catch(Exception e){
         System.out.println("Error :"+ e);
        }
    }
    
    @Transactional
    public void updateCustomer(Customer customer){
     cm.merge(customer);
    }
    
    // Query for id checking 
    public Customer checkId(Long id){
        try{
       Customer c = cm.find(Customer.class, id);
       return c;
        }
        catch(Exception e){
        System.out.println("Error :"+ e);
        return null;
        }
    }
    
    // checking email
  public Customer checkEmail(String email){
      try{
      Customer c = (Customer) cm.createQuery("SELECT u FROM Customer u WHERE u.email = :email")
                     .setParameter("email", email)
                     .getSingleResult();
      return c;
      }
      catch(Exception e){
       System.out.println("Error :"+ e);
       return null;
      }
          
  }
  
  public List<Customer> allCustomers(){
      try{
      return cm.createQuery("SELECT u FROM Customer u", Customer.class).getResultList();  
      }
      catch(Exception e){
       System.out.println("Error :"+ e);
       return null;
      }
  }
    
  @Transactional
 public void deleteCustomer(Long id){ 
      Customer c = checkId(id);
      if(c != null){
          cm.remove(c);
      }
      else{
       System.out.println("User does not exist!");
      }
 }
}
