package DSPROJECT;

import java.io.File;
import java.util.Scanner;


public class customersData {
   
   public static Scanner input = new Scanner (System.in);
   public static LinkedList<Customer> customers = new LinkedList<Customer> ();
  
   public LinkedList<Customer> getcustomersData ( )
   {
       return customers;
   }

   public customersData(String fileName)
   {
           try{
               File docsfile = new File(fileName);
               Scanner reader = new Scanner (docsfile);
               String line = reader.nextLine();
               
               while(reader.hasNext())
               {
                   line = reader.nextLine();
                   String [] data = line.split(","); //split from here , 
                   Customer customer = new Customer(Integer.parseInt(data[0]),data[1], data[2] );//customer id ,name ,email
                   customers.insert(customer);
               }
               reader.close();
           }
           catch (Exception ex) {
               System.out.println(ex.getMessage());
           }
   }
 
public void RegisterCustomer()
{
   Customer customer = new Customer (); //new customer

   System.out.print("Enter customer ID : ");
   customer.setCustomerId(input.nextInt());
   
   while (checkCustomerID(customer.getCustomerId()))//check customer id from cooling getCustomerId()
   {
       System.out.print("Invalid customer ID! Please try again: ");
       customer.setCustomerId(input.nextInt());
   }    
   
   System.out.print("Enter customer Name : ");
   String name = input.nextLine();
   name = input.nextLine();//clean the garbag
   customer.setName(name);
   
   System.out.print("Enter customer Email : ");
   customer.setEmail(input.nextLine());

   customers.insert(customer);// the data of the customer is inserted into customer list
}
   
public void OrderHistory()
{
       if (customers.empty())// check if customer is in the list or not
       {
           System.out.println("Empty Customers data");
       }
       else
       {
           System.out.print("Enter customer ID: ");
           int customerID = input.nextInt();
           
           boolean found = false;
           
           customers.findFirst();
           for ( int i = 0 ; i < customers.size() ; i ++ )// search if the customer in the list or not 
           {
               if (customers.retrieve().getCustomerId() == customerID)
               {
                   found = true;
                   break;
               }
               customers.findNext();
           }
           
           if (found ) // is he found it , it  is bring all orders list  
           {
               LinkedList<Integer> orders = customers.retrieve().getOrders();
               if (orders.empty()) // 
                   System.out.println("No Order History for " + customers.retrieve().getCustomerId());
               else
               {
                   System.out.println("Order History");
                   orders.findFirst();
                   for ( int i = 0 ; i  < orders.size() ; i++)
                   {
                       System.out.println(orders.retrieve());
                       orders.findNext();
                   }
                }
           }
           else
               System.out.println("No exist customer ID");
       }
       
   }
   

   public boolean checkCustomerID( int customerID ) //return if the id found or not
   {
       boolean found = false;
       if (! customers.empty())
       {
           customers.findFirst();
           while (!customers.last())
           {
               if (customers.retrieve().getCustomerId() == customerID)
                   found = true;
               
               customers.findNext();
           }
           if (customers.retrieve().getCustomerId() == customerID)
               found = true;
       }
       return found ;
   }
       
   public Customer getCustomerID()// return the object
   {
       if (customers.empty())
       {
           System.out.println("Empty Customers data");
       }
       else
       {
           System.out.print("Enter customer ID: ");
           int customerID = input.nextInt();
           
           customers.findFirst();
           while (!customers.last())
           {
               if (customers.retrieve().getCustomerId() == customerID)
                   return customers.retrieve();
               customers.findNext();
           }
           if (customers.retrieve().getCustomerId() == customerID)
               return customers.retrieve();        
           
       }
       System.out.println("No exist customer ID");
       return null;
   }
}
