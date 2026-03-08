package org.example;

import org.example.dao.CustomerDAO;
import org.example.model.Customer;
import org.example.model.Order;

import java.time.LocalDate;

public class App
{
    public static void main(String[]args){
        CustomerDAO customerDAO = new CustomerDAO();
        Customer customer = new Customer("Chayan", "chayank@gmail.com", "Male", 8001079709L, LocalDate.now());
        Order order = new Order("ORD01", "Dell", 1, 70000, LocalDate.now());

        
        customer.setOrder(order);
        order.setCustomer(customer);

        
        customerDAO.insertCustomer(customer);

        
        Customer c = customerDAO.getCustomerById(1);
        System.out.println(c.getCustomerName());

       
        Customer email = customerDAO.getCustomerByEmail("chayank@gmail.com");
        System.out.println(email.getCustomerName());

    }
}
