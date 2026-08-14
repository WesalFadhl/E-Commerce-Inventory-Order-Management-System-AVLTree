package DS;

      
import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Scanner;

/**
 * Application entry point.
 * Loads data from files, then displays the main menu to manage:
 * - Products
 * - Customers
 * - Orders
 * - Reviews
 *
 * The user chooses from the menu to perform different operations,
 * and the menu keeps repeating until the user selects an exit option.
 */

public class Main {
   
	
   public static Scanner input = new Scanner (System.in);

   
   // Product operations handler (reads products from CSV file)
   public static productsOperation pdata  = new productsOperation("prodcuts.csv");
   // AVL tree that stores all products by their ID
   public static AVLTree<Integer, Product>  products =pdata.getproductsIDs();
   
   
   // Customer operations handler (reads customers from CSV file)
   public static customersOperation cdata = new customersOperation("customers.csv");
   // AVL tree that stores all customers by their ID
   public  static AVLTree<Integer, Customer> customers = cdata.getcustomersIDs();

   // Order operations handler (reads orders from CSV file)
    public static ordersOperation odata = new ordersOperation("orders.csv" , cdata.getcustomersIDs());
    // AVL tree that stores all orders by their ID
    public static AVLTree<Integer, Order>  orders = odata.getordersData();

    // Review operations handler (reads reviews from CSV file)
    public static reviewsOperation rdata= new reviewsOperation("reviews.csv", pdata.getproductsIDs());
    // Linked list that stores all reviews
    public static LinkedList <Review>  reviews = rdata.getreviewsData();

   //----------------------------------------------------------------------------------------------------
    // Displays the product menu and handles product related choices
   public static void productsMenu()
   {
    
       int choice;
       // Print product menu options
       System.out.println("-----------------------------");
       System.out.println("- choose from Products menu -");
       System.out.println("-----------------------------");    
       System.out.println("1- Add new product");
       System.out.println("2- Remove product");
       System.out.println("3- Update product (name, price, stock)");
       System.out.println("4- Search By ID");
       System.out.println("5- Search products by name");
       System.out.println("6- List All Products Within a Price Range[minPrice, maxPrice]");
       System.out.println("7- Track all Out-stock products");
       System.out.println("8- Display All Customers Who Reviewed specific product sorted by RATING.");
       System.out.println("9- Display All Customers Who Reviewed specific product sorted by CUSTOMER ID.");
       System.out.println("10- Print all Products.");
       System.out.println("11- Return Main menu");
       System.out.println("--------------------------------------");
       System.out.print("Enter your choice: ");
       choice = input.nextInt();
       
       switch (choice)
       {
           case 1: // Add a new product               
               pdata.addProduct();
               break;                
           
           case 2:// Remove existing product
               pdata.removeProduct();
               break;
           
           case 3:// Update product information
               pdata.updateProduct();
               break;
           
           case 4:// Search product by ID
               pdata.searchProductID();
               break;
           
           case 5:// Search products by name
               pdata.searchProductName();
               break;
           
           case 6:
           {
        	// List products within a given price range
        	   System.out.println("Enter the price range:");
               System.out.print("Minimum Price: ");
               double minPrice = input.nextDouble();
               System.out.print("Maximum Price: ");
               double maxPrice = input.nextDouble();
               
               // Validate that min < max
               while (minPrice >= maxPrice)
               {
                   System.out.println("\"Invalid range! The minimum price must be less than the maximum price\" ");

                   System.out.print("Enter minimum price again: ");
                   minPrice = input.nextDouble();
                   System.out.print("Enter maximum price again: ");
                   maxPrice = input.nextDouble();
               }
             // Get products in the price range
               LinkedList<Product> data = pdata.getPriceRange(minPrice, maxPrice);
               if (data.empty())
                    System.out.println("No products found in this price range");
               else
                   data.print(); // Print products found
           }
           break;
           
           case 7:// Show all out of stock products
               pdata.Track_Out_Stock_Products();
               break;
           
           case 8:// Show customers who reviewed a product, sorted by rating
               Customers_Reviewed_product_sort_RATING();
               break;
   
           case 9:// Show customers who reviewed a product, sorted by customer ID
               Customers_Reviewed_product_sort_CID();
               break;
               
           case 10:// Print all products from AVL tree
               pdata.getproductsIDs().printKeys_Data();
               break;
       
           case 11:// Return to main menu
               break;
               
           default:// Invalid selection
               System.out.println("Invalid choice, Returning to Main menu");
       }
   }
   
   //----------------------------------------------------------------------------------------------------
   // Show customers who reviewed a specific product, sorted by rating (using priority queue)
   public static void Customers_Reviewed_product_sort_RATING()
   {
       // Priority queue to store customers with their rating as priority
       LinkedPQ<Customer> Rating = new LinkedPQ<Customer> ();
       
    // Read and validate product ID
       System.out.print("Enter product ID: ");
       int pID =input.nextInt();
       while ( ! products.find(pID))
       {
           System.out.print("Product ID not found. Please enter a valid ID: ");  
          pID =input.nextInt();
       }

    // If there are no reviews at all
       if ( reviews.empty())
       {
           System.out.println("No reviews found");
           return;
       }
       
    // Traverse reviews to collect those for this product
       reviews.findFirst();
       while ( ! reviews.last())
       {
           if (reviews.retrieve().getProduct() == pID )
               if (customers.find(reviews.retrieve().getCustomer()))
                   Rating.enqueue(customers.retrieve(), reviews.retrieve().getRating());
           reviews.findNext();
       }
       
    // Check the last review node
       if (reviews.retrieve().getProduct() == pID )
           if (customers.find(reviews.retrieve().getCustomer()))
               Rating.enqueue(customers.retrieve(), reviews.retrieve().getRating());
       
    // Print how many customers reviewed this product
       System.out.println(Rating.length());        
    // Dequeue customers in order of rating
       
       while ( Rating.length() > 0)
       {
           PQElement pq = Rating.serve();
           System.out.print(pq.data);// Print customer info
           System.out.println("Rating " + pq.priority);// Print rating
           System.out.println("");
       }
       
   }

   //----------------------------------------------------------------------------------------------------
   // Show customers who reviewed a specific product, sorted by customer ID (using AVL tree)
   public static void Customers_Reviewed_product_sort_CID()
   {
	// AVL tree keyed by customer ID
       AVLTree < Integer, Customer> CIDs = new AVLTree< Integer, Customer> ();
       
    // Read and validate product ID
       System.out.print("Enter product ID: ");
       int pID =input.nextInt();
       while ( ! products.find(pID))
       {
           System.out.print("Product ID not found. Please enter a valid ID: ");
           pID =input.nextInt();
       }

    // If there are no reviews
       if ( reviews.empty())
       {
           System.out.println("No reviews found");
           return;
       }
       
    // Traverse all reviews and insert related customers into AVL tree
       reviews.findFirst();
       while ( ! reviews.last())
       {
           if (reviews.retrieve().getProduct() == pID )
               if (customers.find(reviews.retrieve().getCustomer()))
                   CIDs.insert(customers.retrieve().getCustomerId(), customers.retrieve());
           reviews.findNext();
       }
    // Check last review node
       if (reviews.retrieve().getProduct() == pID )
           if (customers.find(reviews.retrieve().getCustomer()))
               CIDs.insert(customers.retrieve().getCustomerId(), customers.retrieve());
    // Print customers sorted by customer ID
       CIDs.printKeys_Data();
}
   
   //----------------------------------------------------------------------------------------------------
  // Displays the customer menu and handles customer-related choices
   public static void CustomersMenu()
   {
       int choice;
    // Print customer menu
       System.out.println("------------------------------");
       System.out.println("- choose from Customers menu -");
       System.out.println("------------------------------");      
       System.out.println("1- Register new customer");
       System.out.println("2- Search for Customer (IDs)");
       System.out.println("3- Place New Order for specific customer");
       System.out.println("4- View Order history  for specific customer");
       System.out.println("5- List All Customers Sorted Alphabetically.");
       System.out.println("6- Extract reviews from a specific customer for all products.");
       System.out.println("7- List All Cusomers");
       System.out.println("8- Return Main menu");
       System.out.println("-------------------------");
       System.out.print("Enter your choice: ");
       choice = input.nextInt();
       
       switch (choice)
       {
           case 1:// Add new customer
               cdata.RegisterCustomer();
               break;
           case 2:// Search customer by ID
               cdata.getCustomerID() ;
               break;
           case 3:// Place order for specific customer
               PlaceOrder();
               break;
           case 4:// Show order history for customer
               cdata.OrderHistory();
               break;
           case 5:// Print customers alphabetically
               cdata.printNamesAlphabetically();
               break;
           case 6:// Show all reviews written by a customer
               AllReviewsForCustomer();
               break;
           case 7:// Print all customers from AVL tree
               customers.printKeys_Data();
               break;
           case 8:// Return to main menu
               break;
           default:// Invalid choice
               System.out.println("Invalid choice, Returning to Main menu");
       }
   }
   
   //----------------------------------------------------------------------------------------------------
   // Returns and prints all reviews for a specific customer
   public static LinkedList <Review> AllReviewsForCustomer()
   {
	       // Read and validate customer ID
           System.out.print("Enter customer ID: ");
           int cid = input.nextInt();
           while(! customers.find(cid))
           {
               System.out.print("Customer ID not found, Please enter a valid ID: ");
               cid = input.nextInt();
              
           }
       
        // List to collect this customer's reviews
           LinkedList <Review> selectedReviews = new LinkedList<Review> ();
           reviews.findFirst();
        // Traverse all reviews (except last node)
           while (! reviews.last())
           {
               if ( reviews.retrieve().getCustomer() == cid)
                   selectedReviews.insert(reviews.retrieve());
               reviews.findNext();
           }
        // Check last review node
           if ( reviews.retrieve().getCustomer() == cid)
               selectedReviews.insert(reviews.retrieve());

        // If no reviews for this customer
           if (selectedReviews.empty())
               System.out.println("No reviews found for customer " + cid);
           else
           {
        	// Print each review with its product info
               selectedReviews.findFirst();
               while ( ! selectedReviews.last())
               {
                   System.out.println(selectedReviews.retrieve());
                   if (products.find(selectedReviews.retrieve().getProduct()))
                       System.out.println(products.retrieve());
                   else
                       System.out.println("Product data not found. This item was deleted and archived earlier");
                   System.out.println("");
                   
                   selectedReviews.findNext();
               }
            // Print last review in list
               System.out.println(selectedReviews.retrieve());
               if (products.find(selectedReviews.retrieve().getProduct()))
                   System.out.println(products.retrieve());
               else
                   System.out.println("No data for this product; it has been deleted and archived previously");
               System.out.println("");

           }
           return selectedReviews;// Return list of reviews
   }
   
   //----------------------------------------------------------------------------------------------------
   // Displays the orders menu and handles order-related choices
   public static void OrdersMenu()
   {
       int choice;
    // Print order menu
       System.out.println("---------------------------");
       System.out.println("- choose from Orders menu -");
       System.out.println("---------------------------");       
       System.out.println("1- Place New Order");
       System.out.println("2- Cancel Order");
       System.out.println("3- Update Order status");
       System.out.println("4- Search By ID O(log n)");
       System.out.println("5- All orders between two dates");
       System.out.println("6- Return to Main menu");
       System.out.println("--------------------------------");
       System.out.print("Enter your choice: ");
       choice = input.nextInt();
       
       switch (choice)
       {
           case 1:// Create a new order
               PlaceOrder();
               break;
           case 2:// Cancel an existing order
           {
               System.out.print("Enter order ID: ");
               int oid = input.nextInt();
               odata.cancelOrder(oid);
           }
           break;
           case 3:// Update status of an order
           {
               System.out.print("Enter order ID: ");
               int oid = input.nextInt();
               odata.UpdateOrder(oid);
           }
           break;
           case 4:// Search order by ID and print it
           {
               System.out.print("Enter order ID: ");
               int oid = input.nextInt();
               if (orders.find(oid))
                   System.out.println(orders.retrieve());
               else
                   System.out.println("Order ID not found ");
           }
           break;

           case 5:// List all orders between two given dates
           {
               System.out.print("Please enter first date (dd/MM/yyyy): ");
               String date1 = input.next();
               
               System.out.print("Please enter second date (dd/MM/yyyy): ");
               String date2 = input.next();
               
               AVLTree<Date, Order> o = odata.BetweenTwoDates(date1, date2);
               o.printKeys_Data();// Print matching orders
           }
           break;
           case 6:// Return to main menu
               break;

           default:// Invalid selection
               System.out.println("Invalid choice, Return to Main menu");
       }
   }
   
   //----------------------------------------------------------------------------------------------------   
// Creates a new order, adds products to it, and updates the customer’s order list
public static void PlaceOrder()
{
    // Create a new empty order object
    Order new_order = new Order();
    int total_price = 0;

    // Read and validate order ID (must not already exist)
    System.out.print("Enter order ID: ");
    int oid = input.nextInt();
    while (orders.find(oid)) {
        System.out.print("Order ID already exists, please enter a different ID: ");
        oid = input.nextInt();
    }
    new_order.setOrderId(oid);

    // Read and validate customer ID
    System.out.print("Enter customer ID: ");
    int cid = input.nextInt();
    while (!customers.find(cid)) {
        System.out.print("Customer ID not found, please enter a valid ID: ");
        cid = input.nextInt();
    }
    new_order.setCustomerRefrence(cid);

    // Add products to the order
    char answer = 'y';
    while (answer == 'y' || answer == 'Y') {
        System.out.print("Enter product ID: ");
        int pid = input.nextInt();

        // Validate product existence
        if (products.find(pid)) {
            Product pp = products.retrieve();

            // Check product stock
            if (pp.getStock() == 0) {
                System.out.println("Product is out of stock, please try again later.");
            } 
            else {
                // Add product to order and decrease stock
                pp.setStock(pp.getStock() - 1);
                products.update(pp);

                new_order.addProduct(pid);
                System.out.println("Product successfully added to the order.");

                // Add product price to total
                total_price += pp.getPrice();
            }
        } 
        else {
            System.out.println("No product found with this ID.");
        }

        // Ask user if they want to continue
        System.out.print("Do you want to continue adding products? (Y/N): ");
        answer = input.next().charAt(0);
    }

    // If no products were added, cancel the order
    if (new_order.getProducts().empty()) {
        System.out.println("Cannot place an order with no products. Order cancelled.");
        return;
    }

    // Set the final total price for the order
    new_order.setTotal_price(total_price);

    // Read and set the order date
    System.out.print("Enter date (dd/mm/yyyy): ");
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    LocalDate Ldate = LocalDate.parse(input.next(), formatter);
    new_order.setDate(Ldate);

    // Read and set the order status
    System.out.print("Enter order status ('pending', 'shipped', 'delivered'): ");
    new_order.setStatus(input.next());

    // Insert the order into the AVL tree
    orders.insert(new_order.getOrderId(), new_order);
    orders.find(oid);  // Move the cursor to the newly inserted order

    // Update the customer's order list now that the order is valid
    customers.find(cid);
    Customer cus = customers.retrieve();
    cus.addOrder(oid);
    customers.update(cus);

    System.out.println("A new order (" + oid + ") was added for customer (" + cid + ")");

    // Print order details
    System.out.println("Order has been added:");
    System.out.println(orders.retrieve());
}

   //----------------------------------------------------------------------------------------------------
// Displays the reviews menu and handles review related choices
   public static void ReviewsMenu()
   {   

	   
	   System.out.println("-----------------------------");
       System.out.println("- choose from Reviews menu  -");
       System.out.println("-----------------------------");
       System.out.println("1- Add review");
       System.out.println("2- Edit review (rating , comment)");
       System.out.println("3- Get an average rating for product");
       System.out.println("4- Show the Top 3 Highest AVG Rated ");
       System.out.println("5- Show the Top 3 Most Reviewed");
       System.out.println("6- Common products with an average rating 4 and more between 2 cusomers");
       System.out.println("7- Return Main menu");
       System.out.println("-------------------------------------");
       System.out.print("Enter your choice: ");
       int choice = input.nextInt();;
       switch (choice)
       {
           case 1:// Add a new review
               AddNewReview();
               break;
           case 2:// Edit existing review
               rdata.updateReview();
               break;
           case 3: // Get average rating for a specific product
           {
               System.out.print("Enter product ID to view its average rating: ");
               int pid = input.nextInt();

               while (!products.find(pid))
               {
                   System.out.print("Product ID not found. Please enter a valid ID: ");
                   pid = input.nextInt();
                   
               }
               float AVG = avgRating(pid);
               System.out.println("Product " + pid + " has an average rating of " + AVG);
           }
           break;
           case 4:// Show top 3 products by average rating
               top3ProductsRating();
               break;
           case 5:// Show top 3 products by number of reviews
               top3ProductsReviewd();
               break;
           case 6: // Show common highly-rated products between two customers
           {
               Customer cid1 =cdata.getCustomerID();
               Customer cid2 =cdata.getCustomerID();
               commonProducts(cid1.getCustomerId(), cid2.getCustomerId());
           }
           break;
           case 7:// Return to main menu
               break;
           default:// Invalid choice
               System.out.println("Invalid choice, Return to Main menu");
       }
   }
   
   //----------------------------------------------------------------------------------------------------
   // Adds a new review for a given customer and product
   public static void AddNewReview()
   {
	// Read and validate customer ID
       System.out.print("Enter cutomer Id: ");
       int cID =input.nextInt();
       while ( ! customers.find(cID))
       {
           System.out.print("Customer ID not found, Please enter a valid ID: ");
           cID =input.nextInt();
           
       }
       
    // Read and validate product ID
       System.out.print("Enter product ID:");
       int pID =input.nextInt();
       while ( ! products.find(pID))
       {
           System.out.print("Product ID not found. Please enter a valid ID: ");
           pID =input.nextInt();
       }
       
    // Add review using review operation class
       Review review = rdata.AddReview(cID, pID);
       System.out.println("A new review( " + review.getReviewId() 
               + ") has been added for product " + review.getProduct() 
               + " by customer (" + review.getCustomer() +"), Rating(" + review.getRating() + ") with comment: " + review.getComment() +"." );
   }
   
   //----------------------------------------------------------------------------------------------------
// Computes average rating for a product based on all its reviews
   public static float avgRating(int pid)
   {
       int counter =0;  // Number of reviews
       float rate = 0;  // Sum of ratings
       
    // Traverse all reviews (except last node)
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
       
    // Check last review node
       if (reviews.retrieve().getProduct() == pid)
       {
           counter ++;
           rate += reviews.retrieve().getRating();
       }
       
    // Return average rating = sum / count
       return (rate/counter);
   }

   //----------------------------------------------------------------------------------------------------
// Shows the top 3 products with the highest number of reviews
  
   public static void top3ProductsReviewd()
   {
	// Priority queue to store products by number of reviews
       LinkedPQ<Product> top3 = new LinkedPQ<Product> ();
    // Get all products in order
       LinkedList<Product> allProducts = products.inOrdertraverseData();
       
       if (!allProducts.empty())
       {
           allProducts.findFirst();
           for (int i = 0 ; i < allProducts.size() ; i++)
           {
               Product p = allProducts.retrieve();
               
               int ReviewdCounter = 0;// Count reviews for this product
            // Traverse all reviews (except last node)
               reviews.findFirst();
               while ( ! reviews.last())
               {
                   if ( reviews.retrieve().getProduct() == p.getProductId())
                       ReviewdCounter += 1;
                   reviews.findNext();
               }    
            // Check last review node
               if ( reviews.retrieve().getProduct() == p.getProductId())
                   ReviewdCounter += 1;
            // Insert product into PQ with number of reviews as priority
               top3.enqueue(p, ReviewdCounter);
               
               allProducts.findNext();
           }
       }
       
    // Print top 3 most reviewed products
       System.out.println("The top 3 products with the highest number of reviews ");
       for ( int j = 1 ; j <= 3 && top3.length() > 0 ; j++)
       {
           PQElement<Product> top = top3.serve();
           System.out.println("Product " + j + ":  " + top.data.getProductId() 
                   + " " + top.data.getName() + " number of reviews (" + top.priority + ")" );
       }
   }
   //----------------------------------------------------------------------------------------------------
// Shows the top 3 products with the highest average rating
   public static void top3ProductsRating()
   {
	// Priority queue to store products by average rating
       LinkedPQ<Product> top3 = new LinkedPQ<Product> ();
       
       // Get all products in orde
       LinkedList<Product> allProducts = products.inOrdertraverseData();
       
       if (!allProducts.empty())
       {
           allProducts.findFirst();
           for (int i = 0 ; i < allProducts.size() ; i++)
           {
               
               Product p = allProducts.retrieve();
               float AVGrating = avgRating (p.productId);// Compute average rating for this product
               top3.enqueue(p, AVGrating);// Insert product into PQ with its average rating as priority
               
               allProducts.findNext();
           }
       }
       
    // Print top 3 highest rated products
       System.out.println("Top 3 highest-rated products (from most to least)");
       for ( int j = 1 ; j <= 3 && top3.length() > 0 ; j++)
       {
           PQElement<Product> top = top3.serve();
           System.out.println("Product " + j + "  " + top.data.getProductId() 
                   + " " + top.data.getName() + " AVG rate (" + top.priority + ")" );
       }
   }
  
   //----------------------------------------------------------------------------------------------------
// Given two customers IDs, show common products with average rating >= 4
   public static void commonProducts( int cid1 , int cid2)
   {
	// Lists of products reviewed by each customer
       LinkedList<Integer> pcustomer1 = new LinkedList<Integer> ();
       LinkedList <Integer> pcustomer2 = new LinkedList <Integer> ();
       
    // Reload reviews list from file (fresh data)
       reviews = rdata.getreviewsData();
       
       if (! reviews.empty())
       {
    	// Traverse all reviews to collect unique products per customer
           reviews.findFirst();
           for (int i =1 ;i <= reviews.size() ; i++)
           {
        	   // Collect unique products for first customer
               if (reviews.retrieve().getCustomer() == cid1 )
               {
                   pcustomer1.findFirst();
                   boolean found1 = false;
                   for (int x = 1; x <= pcustomer1.size() ; x++)
                   {
                       if (pcustomer1.retrieve() == reviews.retrieve().getProduct())
                       {
                           found1 = true;
                           break;
                       }
                       pcustomer1.findNext();
                   }
                   pcustomer1.findFirst();
                   if (! found1 )
                       pcustomer1.insert(reviews.retrieve().getProduct());
               }
               
            // Collect unique products for second customer
               if (reviews.retrieve().getCustomer() == cid2 )
               {
                   pcustomer2.findFirst();
                   boolean found2 = false;
                   for (int x = 1; x <= pcustomer2.size() ; x++)
                   {
                       if (pcustomer2.retrieve() == reviews.retrieve().getProduct())
                       {
                           found2 = true;
                           break;
                       }
                       pcustomer2.findNext();
                   }
                   
                   pcustomer2.findFirst();
                   if (! found2 )
                       pcustomer2.insert(reviews.retrieve().getProduct());
               }
               reviews.findNext();// Move to next review
           }
           
        // Print product ID lists for both customers
           pcustomer1.print();
           pcustomer2.print();
           
        // Priority queue for common products with average rating >= 4
           LinkedPQ<Product> AVGrate45 = new LinkedPQ<Product> ();
           if (! pcustomer1.empty() && ! pcustomer2.empty())
        	// Only proceed if both customers have products
           {
               pcustomer1.findFirst();
               for ( int m =1; m <= pcustomer1.size() ; m++)
               {
                   int pID = pcustomer1.retrieve();
                   pcustomer2.findFirst();
                   
                   for (int n = 1 ; n <= pcustomer2.size() ; n++)
                   {   // Check if product is common between both customers
                       if ( pID == pcustomer2.retrieve())
                       {
                           float AVGrating = avgRating (pID);
                        // Only keep if average rating > 4
                           if ( AVGrating > 4)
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
               else {

            // Print all common products with rating > 4
               System.out.println("The common Products with ratings above 4 are ");
               while (AVGrate45.length() > 0)
               {
                   PQElement<Product> product_rate = AVGrate45.serve();
                   System.out.println(" Product (" + product_rate.data.productId + ") " + product_rate.data.getName() + " with rate " + product_rate.priority );
                   System.out.println(product_rate.data);
                   System.out.println("\n");
               }
               }
           }
           else // No common products between the two customers
               System.out.println("There are no common products between the two customers");
       }
       else // No reviews in the system
           System.out.println("Not all products have reviews available");
   }
   
   
   //----------------------------------------------------------------------------------------------------
   
   public static void main(String[] args) {

       // TODO code application logic here
       System.out.println("Reading data from CVS files");// Load initial data
       int choice;
       do {
    	   System.out.println("-----------------------------");
           System.out.println("- choose from the Main menu -");
           System.out.println("-----------------------------"); 
               System.out.println("1- Products");
               System.out.println("2- Customers");
               System.out.println("3- Orders");
               System.out.println("4- Reviews");
               System.out.println("5- Exit (all data will be saved to files)");
               System.out.println("6- Exit (without saving)");
               System.out.println("----------------------");
               System.out.print("Enter your choice: ");
               choice = input.nextInt();
                 
              switch (choice)
               {
                   case 1:
                       productsMenu();// Go to products menu
                       break;
                   case 2:
                       CustomersMenu();// Go to customers menu
                       break;
                   case 3:
                       OrdersMenu();// Go to orders menu
                       break;
                   case 4:
                       ReviewsMenu(); // Go to reviews menu
                       break;
                   case 5:// Save all data before exit
                       System.out.println("Exit and saving all data to files"); 
                       products.LoadToFile("products.txt");
                       System.out.println("Product data saved successfully to file txt");
                       customers.LoadToFile("customers.txt");
                       System.out.println("Customers data saved successfully to file txt");
                       orders.LoadToFile("orders.txt");
                       System.out.println("Order data saved successfully to file txt");
                       reviews.LoadToFile("reviews.txt");
                       System.out.println("Review data saved successfully to file txt");
                       break;
                   case 6 :// Exit without saving
                       System.out.println("Exit program...");// Wrong input

                       break;
                   default:
                       System.out.println("Invalid choice, Please try again");// Wrong input
               }
       }while (choice != 5 && choice != 6);// Loop until saving exit option is chosen
   }
   
}
