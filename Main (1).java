package DSPROJECT;


import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
	
	 public static void main(String[] args) {
	       // TODO code application logic here
	       
	       loadData();
	       int choice;
	       System.out.println("    --   Welcome to our system   --   ");
	       do {
	               choice = menu1();
	              switch (choice)
	               {
	                   case 1:
	                       productsMenu();
	                       break;
	                   case 2:
	                       CustomersMenu();
	                       break;
	                   case 3:
	                       OrdersMenu();
	                       break;
	                   case 4:
	                       ReviewsMenu();
	                       break;
	                   case 5:
	                       break;
	                   default:
	                       System.out.println("-- invalid choice, Try again -- ");
	               }
	       }while (choice != 5);
	   }
	
	
//methods start from here	
   
   public static Scanner input = new Scanner (System.in);//read the input from user
   
   // object from all class , they are public because there is a lot of methods that will be called
   public static productsData pdata = new productsData("prodcuts.csv");
   public static LinkedList<Product>  products;// when we want to use a LinkedList of product in the main
   
   public static customersData cdata = new customersData("customers.csv");
   public  static LinkedList<Customer> customers;// when we want to use a LinkedList of customers in the main
   
   public static ordersData odata = new ordersData("orders.csv");
   public static LinkedList<Order>  orders;// when we want to use a LinkedList of orders in the main
   
   public static reviewsData rdata = new reviewsData("reviews.csv");
   public static LinkedList<Review>  reviews;// when we want to use a LinkedList of reviews in the main
   

   // read from files the 4 data structures
   public static void loadData ()
   {
       System.out.println("      loading data from CVSs files");
       products = pdata.getproductsData();
       customers = cdata.getcustomersData();
       orders = odata.getordersData();
       reviews = rdata.getreviewsData();
       
       //add Orders To Customers
       customers.findFirst();
       for(int i = 0 ; i < customers.size(); i++)
       {
           orders.findFirst();
           for ( int j = 0 ; j < orders.size() ; j ++)
           {
               if (customers.retrieve().getCustomerId() == orders.retrieve().getCustomerRefrence())
               {
                   int orderid =orders.retrieve().getOrderId();
                   customers.retrieve().addOrder(orderid);
               }
               orders.findNext();
           }
           customers.findNext();
       }
       
       //add Rviews To products
       products.findFirst();
       for(int i = 0 ; i < products.size(); i++)
       {
           reviews.findFirst();
           for ( int j = 0 ; j < reviews.size() ; j ++)
           {
               if (products.retrieve().getProductId() == reviews.retrieve().getProduct())
               {
                   int rid =reviews.retrieve().getReviewId();
                   products.retrieve().addReview(rid);
               }
               reviews.findNext();
           }
           products.findNext();
       }
       
   }
 
   public static int menu1()
   {
       System.out.println("-----------------------------");
       System.out.println("- choose from the Main menu -");
       System.out.println("-----------------------------");
       System.out.println("1. Products");
       System.out.println("2. Customers");
       System.out.println("3. Orders");
       System.out.println("4. Reviews");
       System.out.println("5. Exist");
       System.out.println("-----------------------------");
       System.out.print("Enter your choice : ");
       return input.nextInt();
   }
   
   public static void productsMenu()
   {
       int choice;
       System.out.println("-----------------------------");
       System.out.println("- choose from Products menu -");
       System.out.println("-----------------------------");
       System.out.println("1. Add new product");
       System.out.println("2. Remove product");
       System.out.println("3. Update product (name, price, stock)");
       System.out.println("4. Search By ID ");//liner
       System.out.println("5. Search products by name");//liner
       System.out.println("6. Track all Out-stock products");
       System.out.println("7. Return Main menu");
       System.out.println("-----------------------------");
       System.out.print("Enter your choice : ");
       choice = input.nextInt();
       switch (choice)
       {
           case 1:
               pdata.addProduct();
               break;
           case 2:
               
           {
               System.out.println("A product can only be removed if it has no orders or reviews ,otherwise it will automatically be archived");
               Product p = pdata.removeProduct();
               boolean deleted = true;       
               // check if there is order for this products 
               if (p != null)
               {
                   if (p.getReviews().size() == 0)
                   {
                       boolean found = false;
                       
                       orders.findFirst();
                       for ( int x = 0 ; x < orders.size() ; x++)
                       {
                           if (! orders.retrieve().getProducts().empty())
                           {
                               orders.retrieve().getProducts().findFirst();
                               for ( int counter = 0 ; counter < orders.retrieve().getProducts().size() ; counter ++)//check if there is an order or not
                               {
                                   if (orders.retrieve().getProducts().retrieve() == p.getProductId())
                                   {
                                        found = true;   
                                        break;
                                   }
                                   orders.retrieve().getProducts().findNext();
                               }
                           }
                           if (found )
                               break;
                           orders.findNext();
                       }

                       // return back the products , it has orders
                       if( found )
                       {
                           products.insert(p);
                           System.out.println("Product cannot be deleted because it has previous orders, it will be archived");
                           deleted = false;
                       }
                   }//end 
                   else// it has reviews
                   {
                       products.insert(p);
                       System.out.println("Product cannot be deleted because it has reviews, it will be archived");
                       deleted = false;
                   }
               }//end first if
               if ( deleted)
                   System.out.println("Product successfully deleted");
           }
           break;
        	   
        	  
           case 3:
               pdata.updateProduct();
               break;
           case 4:
           {
               Product pro = pdata.searchProductID();
               if (pro != null)
                   System.out.println(pro);
           }
           break;
           case 5:
           {
               Product pro = pdata.searchProductName();
               if (pro != null)
                   System.out.println(pro);
           }
           break;
           case 6:
               pdata.Track_Out_Stock_Products();
               break;
           default:
               System.out.println("-- invalid choice, return to Main menu --");
       }
       
   }
   

   public static void CustomersMenu()
   {
       int choice;
       System.out.println("------------------------------");
       System.out.println("- choose from Customers menu -");
       System.out.println("------------------------------");
       System.out.println("1. Register new customer");
       System.out.println("2. Place New Order for specific customer");
       System.out.println("3. View Order history for specific customer");
       System.out.println("4. Extract reviews from a specific customer for all products");
       System.out.println("5. Return Main menu");
       System.out.println("------------------------------");
       System.out.print("Enter your choice : ");
      

       choice = input.nextInt();;
       switch (choice)
       {
           case 1:
               cdata.RegisterCustomer();
               break;
           case 2:
               PlaceOrder();
               break;
           case 3:
               cdata.OrderHistory();
               break;
           case 4:
               AllReviewsForCustomer();
              // break;
           case 5:
               break;
           default:
        	   System.out.println("-- invalid choice, return to Main menu --");
       }
   }

   public static void OrdersMenu()
   {
       int choice;
       System.out.println("---------------------------");
       System.out.println("- choose from Orders menu -");
       System.out.println("---------------------------");
       System.out.println("1. Place New Order");
       System.out.println("2. Cancel Order");
       System.out.println("3. Update Order (Status)");
       System.out.println("4. Search By ID");//liner
       System.out.println("5. All orders between two dates");
       System.out.println("6. Return Main menu");
       System.out.println("---------------------------");
       System.out.print("Enter your choice : ");

       choice = input.nextInt();
       
       switch (choice)
       {
           case 1:
               PlaceOrder();
               break;
           case 2:
               CancelOrder();
               break;
           case 3:
           {
               System.out.println("Updating order status...");
               if (orders.empty())
                   System.out.println("No orders found!");
               else
               {
                   System.out.print("Enter order ID: ");
                   int orderID = input.nextInt();
                   odata.UpdateOrder(orderID);
               }
           }
           break;
           
           case 4:
           {
               if (orders.empty())
                   System.out.println("No orders found!");
               else
               {
                   System.out.print("Enter order ID: ");
                   int orderID = input.nextInt();
                   System.out.println(odata.searchOrderID(orderID));
               }
           }
           break;
           
           case 5:
           {
               System.out.print("Enter the first date (dd/MM/yyyy): ");
               String date1 = input.next();
               
               System.out.print("Enter the second date (dd/MM/yyyy): ");
               String date2 = input.next();
               
               odata.BetweenTwoDates(date1, date2);
           }
           break;
           case 6:
               break;

           default:
        	   System.out.println("-- invalid choice, return to Main menu --");
       }
   }

   public static void ReviewsMenu()
   {
       System.out.println("-----------------------------");
       System.out.println("- choose from Reviews menu  -");
       System.out.println("-----------------------------");
       System.out.println("1. Add review");
       System.out.println("2. Edit review (rating , comment");
       System.out.println("3. Get an average rating for product");
       System.out.println("4. Top 3 products");
       System.out.println("5. Common products with an average rating 4 and more between 2 cusomers");
       System.out.println("6. Return Main menu");
       System.out.println("-----------------------------");

       System.out.print("Enter your choice");
       int choice = input.nextInt();;
       switch (choice)
       {
           case 1:
               AddNewReview();
               break;
           case 2:
               rdata.updateReview();
               break;
           case 3:
           {
               System.out.print("Enter product ID to Get an average rating: ");
               int pid = input.nextInt();

               while (!pdata.checkProductID(pid))
               {
                   System.out.print("Invalid ID! Please enter a valid product ID: ");
                   pid = input.nextInt();
               }
               float AVG = avgRating(pid);
               System.out.println("Average Rating for product " + pid + " is:  " + AVG);
           }
           break;
           case 4:
               top3Products();
               break;
           case 5:
           {
               Customer cid1 =cdata.getCustomerID();
               Customer cid2 =cdata.getCustomerID();
               commonProducts(cid1.getCustomerId(), cid2.getCustomerId());
           }
           break;
           case 6:
               break;
           default:
        	   System.out.println("-- invalid choice, return to Main menu --");
       }
   }
   
   public static void AddNewReview()
   {
       System.out.print("Enter cutomer Id: ");
       int cID =input.nextInt();
       while ( ! cdata.checkCustomerID(cID))
       {
           System.out.print("Invalid customer ID! Please try again: ");
           cID =input.nextInt();
       }
       
       System.out.print("Enter product ID: ");
       int pID =input.nextInt();
       while ( ! pdata.checkProductID(pID))
       {
           System.out.print("Invalid product ID! Please try again: ");
           pID =input.nextInt();
       }
       
       Review review = rdata.AddReview(cID, pID);
       System.out.println("New Review( " + review.getReviewId() 
               + ") added for " + review.getProduct() 
               + " by customer (" + review.getCustomer() +"), Rate(" + review.getRating() + ") with comment: " + review.getComment() +"." );
   }
   
   public static void PlaceOrder()
   {
           Order new_order = new Order ();
           int total_price = 0;
           
           System.out.println("Enter order ID: ");
           int oid = input.nextInt();
           while (odata.checkOrderID(oid))
           {
               System.out.print("Invalid order ID! Please enter again: ");
               oid = input.nextInt();
           }
           new_order.setOrderId(oid);
           
           System.out.print("Enter customer ID:");
           int cid = input.nextInt();
           while(! cdata.checkCustomerID(cid))
           {
               System.out.print("Invalid customer ID! Please try again: ");
               cid = input.nextInt();
           }
           new_order.setCustomerRefrence(cid);
           
           char answer = 'y';
           while (answer == 'y' || answer == 'Y')
           {
               System.out.print("Enter product ID:");
               int pid = input.nextInt();
              
               boolean found = false;
               
               products.findFirst();
               for ( int i = 0 ;  i < products.size() ;i++)
               {
                   if (products.retrieve().getProductId() == pid)
                   {
                	   
                	   
                	   
                	   if (products.retrieve().getStock() == 0)
                           System.out.println("product out stock , try again later ");
                       else if (products.retrieve().getStock() == -1)
                           System.out.println("Archived product, cant be use");
                       
                       
                       
                       
                       
                       else
                       {
                           Product pp = products.retrieve();
                           products.remove();
                           pp.setStock(pp.getStock()-1);
                           products.insert(pp);
                           System.out.println("Product successfully added to the order!");
                           found = true;
                           
                           new_order.addProduct(pp.getProductId());
                           total_price += pp.getPrice();
                       }
                       break;
                   }
                   products.findNext();
               }

               if (!found)
                       System.out.println(" Product not found");
                   
               
               System.out.print("Would you like to add another product? (y/n): ");
            
               answer = input.next().charAt(0);
           }
           
           new_order.setTotal_price(total_price);
           
           System.out.print("Enter the first date (dd/MM/yyyy): ");
           DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
           LocalDate Ldate = LocalDate.parse(input.next(), formatter);
           new_order.setDate(Ldate);
    
           System.out.print("Enter new status  (pending, shipped, delivered, cancelled): ");
           new_order.setStatus(input.next());
           
           orders.insert(new_order);
           
           // Add order to customer
           customers.findFirst();
           for(int i = 0 ; i < customers.size(); i++)
           {
               if (customers.retrieve().getCustomerId() == new_order.getCustomerRefrence())
               {
                   Customer cust = customers.retrieve();
                   customers.remove();
                   cust.addOrder(oid);
                   customers.insert(cust);
                   break;
               }
               customers.findNext();
           }   
           
           System.out.println("Order has been successfully added! ");
           System.out.println(orders.retrieve());
   }
   
   // Cancel an order
   public static void CancelOrder()
   {
           System.out.println("Enter order ID to cancel: ");
           int oid = input.nextInt();
           Order cancel_order = odata.searchOrderID(oid);
           while (cancel_order == null)
           {
               System.out.println("Invalid order ID! Please enter again:");
               oid = input.nextInt();
               cancel_order = odata.searchOrderID(oid);
           }
       
           if ( odata.cancelOrder(oid) == 1)
           {
               customers.findFirst();
               for ( int i = 0 ; i < customers.size ; i++)
               {
                   if (customers.retrieve().getCustomerId() == cancel_order.getCustomerRefrence() )
                   {
                       Customer cust = customers.retrieve();
                       customers.remove();
                       cust.removeOrder(cancel_order.getOrderId());
                       customers.insert(cust);
                       break;
                   }
                   customers.findNext();
               }
               
               cancel_order.getProducts().findFirst();
               for ( int x = 0 ; x < cancel_order.getProducts().size() ; x++  )
               {
                       products.findFirst();
                       for (int i = 0 ; i < products.size() ; i++)
                       {
                           if (products.retrieve().getProductId() == cancel_order.getProducts().retrieve().byteValue())
                               products.retrieve().addStock(1);
                           products.findNext();
                       }
                       cancel_order.getProducts().findNext();
               }
               
               System.out.println("order (" + cancel_order.getOrderId() + ") had been successfully cancelled") ;
           }    
   }
  
  
// Calculate average rating for a product
   public static float avgRating(int pid)
   {
       int counter =0;
       float rate = 0;
       
       reviews.findFirst();
       while (! reviews.last())
       {
           if (reviews.retrieve().getProduct() == pid)
           {
               counter ++;
               rate += reviews.retrieve().getRating();
           }
           reviews.findNext();
       }
       if (reviews.retrieve().getProduct() == pid)
       {
           counter ++;
           rate += reviews.retrieve().getRating();
       }
       
       return (rate/counter);
   }


   public static void top3Products()
   {
       LinkedPQ<Product> top3 = new LinkedPQ<Product>();

       if (!products.empty())
       {
           products.findFirst();
           for (int i = 0; i < products.size(); i++)
           {
               Product p = products.retrieve();
               float AVGrating = avgRating(p.productId);

               if (p.getReviews().size() > 0 && AVGrating > 0)
                   top3.enqueue(p, AVGrating);

               products.findNext();
           }
       }

       if (top3.length() == 0) {
           System.out.println("No products with reviews to rank.");
           return;
       }

       System.out.println("Top 3 products by average rating:");
       for (int j = 1; j <= 3 && top3.length() > 0; j++)
       {
           PQElement<Product> top = top3.serve();
           System.out.println("Product " + j + "  " + top.data.getProductId()
                   + " " + top.data.getName() + " AVG rate (" + top.priority + ")" );
       }
   }
   
    
   
   public static void commonProducts(int cid1, int cid2)
   {
       LinkedList<Integer> pcustomer1 = new LinkedList<Integer>();
       LinkedList<Integer> pcustomer2 = new LinkedList<Integer>();
       
       // find reviewed products for each customer in linked list
       reviews = rdata.getreviewsData();
       
       if (!reviews.empty())
       {
           reviews.findFirst();
           for (int i = 1; i <= reviews.size(); i++)
           {
               if (reviews.retrieve().getCustomer() == cid1)
               {
                   pcustomer1.findFirst();
                   boolean found1 = false;
                   for (int j= 1; j <= pcustomer1.size(); j++)
                   {
                       if (pcustomer1.retrieve() == reviews.retrieve().getProduct())
                       {
                           found1 = true;
                           break;
                       }
                       pcustomer1.findNext();
                   }
                   pcustomer1.findFirst();
                   if (!found1)
                       pcustomer1.insert(reviews.retrieve().getProduct());
               }
               
               if (reviews.retrieve().getCustomer() == cid2)
               {
                   pcustomer2.findFirst();
                   boolean found2 = false;
                   for (int k = 1 ; k<= pcustomer2.size(); k++)
                   {
                       if (pcustomer2.retrieve() == reviews.retrieve().getProduct())
                       {
                           found2 = true;
                           break;
                       }
                       pcustomer2.findNext();
                   }
                   
                   pcustomer2.findFirst();
                   if (!found2)
                       pcustomer2.insert(reviews.retrieve().getProduct());
               }
               
               reviews.findNext();
           }
           
           pcustomer1.print();
           pcustomer2.print();
           
           // find common products for both lists
           LinkedPQ<Product> AVGrate45 = new LinkedPQ<Product>();
           
           if (!pcustomer1.empty() && !pcustomer2.empty())
           {
               pcustomer1.findFirst();
               for (int i = 1; i <= pcustomer1.size(); i++)
               {
                   int pID = pcustomer1.retrieve();
                   pcustomer2.findFirst();
                   for (int j = 1; j <= pcustomer2.size(); j++)
                   {
                       if (pID == pcustomer2.retrieve())
                       {
                           float AVGrating = avgRating(pID);
                           if (AVGrating > 4)
                           {
                               Product p = pdata.getProductData(pID);
                               AVGrate45.enqueue(p, AVGrating);
                           }
                       }
                       pcustomer2.findNext();
                   }
                   pcustomer1.findNext();
               }
               
               if (AVGrate45.length() == 0)
               {
                   System.out.println("No common products with rate above 4 were found between the two customers");
               }
               else
               {
                   System.out.println("Common Products with rate above 4 are ");
                   while (AVGrate45.length() > 0)
                   {
                       PQElement<Product> product_rate = AVGrate45.serve();
                       System.out.println(" Product (" + product_rate.data.productId + ") "
                                          + product_rate.data.getName()
                                          + " with rate " + product_rate.priority);
                       System.out.println(product_rate.data);
                       System.out.println("\n");
                   }
               }
           }
           else
               System.out.println("Common products cannot be determined because one or both customers have not reviewed any products.");
       }
       else
           System.out.println("Reviews are not available for any of the products");
   }

   
   
   
   
   

   public static LinkedList <Review> AllReviewsForCustomer()
   {
           System.out.print("Enter customer ID:");
           int cid = input.nextInt();
           while(! cdata.checkCustomerID(cid))
           {
               System.out.println("Invalid customer ID! Please enter again:");
               cid = input.nextInt();
           }
       
           LinkedList <Review> selectedReviews = new LinkedList<Review> ();
           reviews.findFirst();
           while (! reviews.last())
           {
               if ( reviews.retrieve().getCustomer() == cid)
                   selectedReviews.insert(reviews.retrieve());
               reviews.findNext();
           }
           if ( reviews.retrieve().getCustomer() == cid)
               selectedReviews.insert(reviews.retrieve());

           if (selectedReviews.empty())
               System.out.println("No reviews found for customer " + cid);
           else
           {
               
               selectedReviews.findFirst();
               while ( ! selectedReviews.last())
               {
                   System.out.println(selectedReviews.retrieve());
                   Product p = pdata.getProductData(selectedReviews.retrieve().getProduct());
                   System.out.println(p);
                   System.out.println("");
                   selectedReviews.findNext();
               }
               System.out.println(selectedReviews.retrieve());
               Product p = pdata.getProductData(selectedReviews.retrieve().getProduct());
               System.out.println(p);
               System.out.println("");
           }
           return selectedReviews;
   }
   
   
}
