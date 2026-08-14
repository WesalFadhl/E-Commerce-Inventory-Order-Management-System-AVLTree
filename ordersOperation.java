package DS;


import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Scanner;


public class ordersOperation {
    
    public static Scanner input = new Scanner (System.in);
    
    public static AVLTree <Integer, Order> orders = new AVLTree <Integer, Order> ();
    
//--------------------------------------------------------------
    //Returns the AVL tree that contains all orders
    public AVLTree <Integer, Order>  getordersData ( )
    {
        return orders;
    }
    
  //--------------------------------------------------------------
  //Constructor to loads orders from a file and links them to customers
    public ordersOperation ( String fileName , AVLTree<Integer , Customer> customers )
    {
        try{
                File docsfile = new File(fileName);
                Scanner reader = new Scanner (docsfile);
                String line = reader.nextLine();
                
                while(reader.hasNext())
                {
                    line = reader.nextLine();
                    String [] data = line.split(","); 
                    int oid = Integer.parseInt(data[0]);
                    int cid = Integer.parseInt(data[1]);
                    
                    String  pp =  data[2].replaceAll("\"", "");
                    String [] p = pp.split(";");
                    Integer [] pids = new Integer [p.length];
                    for ( int i = 0 ; i< pids.length ; i++)
                        pids[i] = new Integer(Integer.parseInt(p[i].trim()));
                    double price = Double.parseDouble(data[3]);
                    String date = data[4];
                    String status = data[5];
                            
                    Order order = new Order(oid, cid, pids, price, date, status );
                    orders.insert(oid, order);
                    
                    if (customers.find(cid))
                    {
                        Customer c = customers.retrieve();
                        c.addOrder(oid);
                        customers.update(c);
                    }
                }
                reader.close();
            }
            catch (Exception ex) {
                System.out.println(ex.getMessage());
            }
     }

  //--------------------------------------------------------------
  /*
  Cancels an order by ID
  If the order is already cancelled, prints a message
  Otherwise, updates status to "cancelled"
  */  
    public void cancelOrder (int oid)
    {
        if ( orders.find(oid))
        {
            if (orders.retrieve().getStatus().compareToIgnoreCase("cancelled") == 0)
                System.out.println("Order " + orders.retrieve().getOrderId() + " was already cancelled ");
            else
            {
                Order data = orders.retrieve();
                data.setStatus("cancelled");
                orders.update(data);
                System.out.println("Order " + orders.retrieve().getOrderId() + " hed been cancelled successfully");
            }
        }
        else
            System.out.println("Order ID not found");
    }
    
  //--------------------------------------------------------------
  /* 
  Updates the status of an existing order.
  Allowed statuses: pending, shipped, delivered.
  A cancelled order cannot be updated.
  */
    public boolean UpdateOrder( int orderID)
    {
        if ( orders.find(orderID))
        {
            if ( orders.retrieve().getStatus().compareToIgnoreCase("cancelled") == 0)
            {
                System.out.println("Cannot update the status of a cancelled order");
                return false;
            }
            Order obj = orders.retrieve();
            String status = obj.getStatus();

            System.out.println("Current order status: " + orders.retrieve().getStatus() );
            System.out.println("Enter new status  'pending, shipped, delivered' ");
            String str = input.next();  

            while ((str.compareToIgnoreCase("pending") != 0  ) &&
                    (str.compareToIgnoreCase("shipped") != 0  ) &&
                    (str.compareToIgnoreCase("delivered") != 0  ))
            {
                System.out.println("Invalid status. Please try again ");
                System.out.println("Enter new status  'pending, shipped, delivered' ");
                str = input.next();  
            }

            obj.setStatus(str);
            orders.update(obj);

            System.out.println("Order (" + orderID + ")  had beeen updated to status: " + orders.getClass());
            return true;
        }
        
        System.out.println("Order ID not found");
        return false;
    }
    
  //--------------------------------------------------------------  
  /* 
  Searches for an order by its ID.
  return Order if found, otherwise null
  */
    public Order searchOrderID(int orderID)
    {
        if (orders.find(orderID))
            return orders.retrieve();
        return null;
    }

  //--------------------------------------------------------------   
  /*
  Returns an AVL tree that contains all orders between two dates.
  Both dates are given as strings in the format dd/MM/yyyy.
  */
    public AVLTree<Date, Order> BetweenTwoDates(String date1, String date2)
    {
        AVLTree<Date, Order> ordersbetweenDates = new AVLTree<Date, Order>();
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate Ldate1 = LocalDate.parse(date1, formatter);
        LocalDate Ldate2 = LocalDate.parse(date2, formatter);
        ordersbetweenDates = orders.intervalSearchDate(Ldate1, Ldate2);
        
        return ordersbetweenDates;
   }
  //--------------------------------------------------------------  
  //Checks whether an order with the given ID exists
    public boolean checkOrderID(int oid)
    {
        return orders.find(oid);
    }
}
