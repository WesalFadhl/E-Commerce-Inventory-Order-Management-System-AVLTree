package DS;

import java.io.File;
import java.util.Scanner;


public class customersOperation {
    
    public static Scanner input = new Scanner (System.in);
 // AVL tree that stores customers by their IDs
    public static AVLTree<Integer, Customer> customersIDs = new AVLTree<Integer, Customer> ();
 // AVL tree that stores customers by their names 
    public static AVLTree<String, Customer> customersNames = new AVLTree<String, Customer> ();
   
 //--------------------------------------------------------------
 //Returns the AVL tree that maps customer IDs to Customer objects 
    public AVLTree<Integer, Customer> getcustomersIDs ( )
    {
        return customersIDs;
    }

//--------------------------------------------------------------
//Returns the AVL tree that maps customer names to Customer objects
    public AVLTree<String, Customer> getcustomersNames ( )
    {
        return customersNames;
    }
   
    
//--------------------------------------------------------------
    /*
     Constructor to loads customer data from a file into both trees:
     - customersIDs (key = customerId)
     - customersNames (key = name)
     File format per line: customerId, name, email
     */
    public customersOperation(String fileName)
    {
            try{
                File docsfile = new File(fileName);
                Scanner reader = new Scanner (docsfile);
                String line = reader.nextLine();
                
                while(reader.hasNext())
                {
                    line = reader.nextLine();
                    String [] data = line.split(","); 
                    Customer customer = new Customer(Integer.parseInt(data[0]),data[1], data[2] );
                    customersIDs.insert(customer.customerId, customer);
                    customersNames.insert(customer.name, customer);
                }
                reader.close();
            } 
            catch (Exception ex) {
                System.out.println(ex.getMessage());
            }
    }
  
//--------------------------------------------------------------
/*
Registers a new customer
Inserts the customer into both ID and name AVL trees
*/
public void RegisterCustomer()
{
    Customer customer = new Customer ();

    System.out.print("Enter customer ID: ");
    customer.setCustomerId(input.nextInt());
    
    while (customersIDs.find(customer.getCustomerId()))
    {
        System.out.print("Customer ID already exists. Please enter another one: ");
        customer.setCustomerId(input.nextInt());
    }    
    
    System.out.print("Enter customer name (the first letter must by capital): ");
    String name = input.nextLine();
    name = input.nextLine();
    customer.setName(name);
    
    System.out.print("Enter customer email: ");
    customer.setEmail(input.nextLine());

    customersIDs.insert(customer.customerId, customer);
    customersNames.insert(customer.name, customer);
}
    
//--------------------------------------------------------------
/*
 Prints the order history of a specific customer by ID.
 If the customer has no orders, a message is printed.
 If the customer does not exist, an error message is printed.
 */
public void OrderHistory()
{
        if (customersIDs.empty())
            System.out.println("No customer data available");
        else
        {
            System.out.print("Enter customer ID: ");
            int customerID = input.nextInt();
            
            if (customersIDs.find(customerID))
            {
                if (customersIDs.retrieve().getOrders().empty())
                    System.out.println("No Order History for customer" + customersIDs.retrieve().getCustomerId());
                else
                {
                    System.out.print("Order History ");
                    System.out.println(customersIDs.retrieve().getOrders());
                }
            }
            else
                System.out.println("No customer found with this ID");
        }
    }
    
//--------------------------------------------------------------
/*
 Searches for a customer by ID.
 If found, prints the customer information and returns the Customer object.
 Otherwise, prints a message and returns null.
 */
    public Customer getCustomerID()
    {
        if (customersIDs.empty())
            System.out.println("No customer data available");
        else
        {
            System.out.print("Enter customer ID: ");
            int customerID = input.nextInt();

            if (customersIDs.find(customerID))
            {
                System.out.println(customersIDs.retrieve());
                return customersIDs.retrieve();
            }
        }
        
        System.out.println("No customer found with this ID");
        return null;
    }
    
//--------------------------------------------------------------
    /*
     Prints all customer names in alphabetical order,
     using the customersNames AVL tree keys.
     */  
    public void printNamesAlphabetically()
    {
        customersNames.printKeys();
    }
}
