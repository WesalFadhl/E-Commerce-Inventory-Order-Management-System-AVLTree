package DS;


import java.time.LocalDate;
import java.util.Date;



public class Customer {
	
    int customerId;
    String name;
    String email;
    AVLTree<Integer,Integer> orders = new AVLTree<Integer,Integer> ();
// Default constructor, initializes all fields with default values
    public Customer() {
        this.customerId = 0;
        this.name = "";
        this.email = "";
    }
// Parametrized constructor
    public Customer(int customerId, String name, String email) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
    }
    
    //Inserts a new order ID into the customer's orders tree
    public void addOrder ( int order)
    {
        orders.insert(order,order);
    }
    
    //Removes an order ID from the customer's order list
      public boolean removeOrder( int R)
    {
        return orders.removeKey(R);
    }
    
      //Returns the AVL tree that stores this customer's order IDs
      public AVLTree<Integer,Integer> getOrders ()
      {
         return orders;
      }
      
      
    //Returns a formatted string containing customer info and their orders
    public String toString() {
        String str =  "\nCustomers (" + "ID: " + customerId + ", Name: " + name + ", Email:" + email ;
        if ( ! orders.empty())
        {
            str += "(Orders : " ;
            str += orders.toString();
        }
        str +=  " )";
        return str;        
    }
    //Returns formatted data for writing to file
    public String getDataToFile()
    {
        return customerId + ", " + name + ", " + email; 
    }
    
    //------ Getters & Setters ------
    
    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
