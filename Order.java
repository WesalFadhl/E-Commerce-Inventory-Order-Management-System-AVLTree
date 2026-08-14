package DS;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;


public class Order {
    int orderId;
    int customerRefrence;
    AVLTree <Integer,Integer> products = new AVLTree <Integer,Integer> ();  
    double total_price;
    LocalDate date;
    String status; // 'pending, shipped, delivered, cancelled'

    //Default constructor, initializes the order with default values
    public Order() {
        this.orderId = 0;
        this.customerRefrence = 0;
        this.total_price = 0;
        this.status = "";
    }
    //Parameterized constructor: initializes an order with full data
    public Order(int orderId, int customerRefrence, Integer [] pids, double total_price, String date, String status) {
        this.orderId = orderId;
        this.customerRefrence = customerRefrence;
        this.total_price = total_price;
        this.date = LocalDate.parse(date);
        this.status = status;
        
        for (int i = 0 ; i < pids.length ; i++)
          products.insert(pids[i],pids[i]);
    }

    //Adds a product ID to the products AVL tree
    public void addProduct (Integer product )
    {
        products.insert(product, product);
    }
    //Removes a product ID from the products tree
    public boolean removeProduct( Integer P)
    {
        return products.removeKey(P);
    }
    
   //Returns the AVL tree containing all product IDs in this order
    public AVLTree<Integer,Integer> getProducts() {
        return products;
    } 
    
    //Returns a string representation of the order
    public String toString() {
        String str =  "\nOrder ( " + "Order ID: " + orderId + ", Customer: " + customerRefrence 
                + ", Total price: " + total_price 
                + " , Status:" + status
                + ", Date: " + date;
        if ( ! products.empty())
        {
            str += "( Products List: " ;
            str += products;
            str += " )";
        }
        str +=  " )";
        return str;        
    }
    //Returns a formatted string representing the order to be saved in a file
    public String getDataToFile()
    {
        String str = "";
        if ( ! products.empty())
        {
            str += products;
        }
        
        str = str.replaceAll(", ", "; ");
        
        return orderId + ", " + customerRefrence + ", " + str
                    + ", " + total_price + ", " + date + ", " + status;
    }
    
    //------ Getters & Setters ------
    
    public int getOrderId() {
        return orderId;
    }

    public int getCustomerRefrence() {
        return customerRefrence;
    }

    public double getTotal_price() {
        return total_price;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getStatus() {
        return status;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public void setCustomerRefrence(int customerRefrence) {
        this.customerRefrence = customerRefrence;
    }

    public void setProducts(int pid) {
        this.products.insert(pid, pid);
    }

    public void setTotal_price(double total_price) {
        this.total_price = total_price;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
