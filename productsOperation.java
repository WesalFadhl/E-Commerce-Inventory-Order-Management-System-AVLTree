package DS;


import java.io.File;
import java.util.Scanner;

public class productsOperation {
    
   public static Scanner input = new Scanner (System.in);
    public static AVLTree <Integer, Product> productsIDs = new AVLTree <Integer, Product> ();
    public static AVLTree <Integer, Product> productsArchived = new AVLTree <Integer, Product> ();
    

    
  //---------------------------------------------
    
    public AVLTree <Integer, Product>  getproductsIDs ( )
    {
        return productsIDs;
    }

    //---------------------------------------------
    /*
    Constructor: loads all products from a given file.
    File format per line: productId, name, price, stock
    The products are inserted into productsIDs tree.
    */
    public productsOperation ( String fileName)
    {
        
       try{
                File docsfile = new File(fileName);
                Scanner reader = new Scanner (docsfile);
                String line = reader.nextLine();// Read and skip header line
                
                while(reader.hasNext())// Read each product line and insert into the AVL tree
                {
                    line = reader.nextLine();
                    String [] data = line.split(","); 
                    
                    int pid = Integer.parseInt(data[0]);
                    String name =  data[1].trim();
                    double price = Double.parseDouble(data[2]);
                    int stock = Integer.parseInt(data[3]);

                    Product product = new Product(pid, name, price, stock );
                   productsIDs.insert(pid,product);
                }
                reader.close();
            }
            catch (Exception ex) {
                System.out.println("ِError loading products data: " + ex.getMessage());
            }
    }
 
  //---------------------------------------------  
  /*
  Adds a new product by reading its data from the user
  The new product is inserted into productsIDs tree
  */
    public void addProduct()
    {
        System.out.print("Enter data productID:");
        int pid = input.nextInt();
        while (productsIDs.find(pid))
        {
            System.out.print("Product ID already exists. Please enter another one: ");
            pid = input.nextInt();
        }
        
        input.nextLine();
        System.out.print("Product name:");
        String name =input.nextLine();
     
        
        System.out.print("Price: ");
        double price = input.nextDouble();
        
        System.out.print("Stock: ");
        int stock = input.nextInt();
        
        Product product = new Product(pid, name, price, stock );
       productsIDs.insert(pid,product);

    }
    //---------------------------------------------    
    /**
    Searches for a product by its ID
    If found, prints its details and returns the Product object
    If not found, prints a message and returns null
    */ 
    public Product searchProductID()
    {
        if (productsIDs.empty())
        {
            System.out.println("No products data available ");
        }
        else
        {
            System.out.print("Enter product ID: ");
            int productID = input.nextInt();
            
            if (productsIDs.find(productID))
            {
                Product p = productsIDs.retrieve();
                System.out.println(p);
                return p;
            }
                
        }
        System.out.println("No product exists with this ID");
        return null;
    }

  //--------------------------------------------- 
    /*
    Removes a product by its ID from active products,
    sets its stock to 0, and moves it to productsArchived tree.
    */
    public Product removeProduct()
    {
        if (productsIDs.empty())
        {
            System.out.println("No products data available");
        }
        else
        {
            System.out.print("Enter product ID: ");
            int productID = input.nextInt();
            
            if (productsIDs.find(productID))
            {
                Product product = productsIDs.retrieve();
                productsIDs.removeKey(productID);
                product.setStock(0);
                productsArchived.insert(product.getProductId(), product);
                System.out.println("Product (" + product.getProductId() + " ) removed to archived files");
                return product;
            }
            System.out.println("No product exists with this ID");
        }
        return null;
    }

  //---------------------------------------------
    /*
    Updates a product's name, price, or stock based on user choice.
    The product is searched by ID, and if found, the chosen field is updated.
    */
    public Product updateProduct()
    {
        if (productsIDs.empty())
        {
            System.out.println("No products data available");
        }
        else
        {
            System.out.println("Enter product ID: ");
            int productID = input.nextInt();
            
            if ( productsIDs.find(productID))
            {
                Product product = productsIDs.retrieve();
                System.out.println("Choose an update option: ");
                System.out.println("-------------------------");
                System.out.println("1. Update Name");
                System.out.println("2. Update price");
                System.out.println("3. Update stock");
                System.out.println("-------------------------");
                System.out.print("Enter your choice");
                int choice = input.nextInt();
                
                switch ( choice )
                {
                    case 1:
                    {
                        System.out.print("Product name: ");
                        product.setName(input.next());
                    }
                    break;
                    case 2:
                    {
                        System.out.print("Price: ");
                        product.setPrice( input.nextDouble());
                    }
                    break;
                    case 3:
                    {
                        System.out.print("Stock: ");
                        int stock = input.nextInt();
                        product.setStock(stock);
                    }
                    break;
                    default:
                        System.out.println("Invalid choice");
                }
                productsIDs.update(product);
                return product;
            }
        }
        System.out.println("No product found with this ID");
        return null;
    }

  //--------------------------------------------- 
    /*
     Searches for a product by its name
     Traverses all products in-order and compares name
     */
    public Product searchProductName()
    {
        if (productsIDs.empty())
            System.out.println("No products data available");
        else
        {
        
            System.out.print("Enter product Name: ");
            String name =input.next().trim();
           //  input.nextLine();
            
            LinkedList < Product> productsNames = productsIDs.inOrdertraverseData();
            
            if (productsNames.empty())
                System.out.println("No product found with this name");
            else
            {
                productsNames.findFirst();
                while (! productsNames.last())
                {
                    if (productsNames.retrieve().getName().compareToIgnoreCase(name) == 0)
                    {
                        System.out.println("Product Name found ");
                        System.out.println(productsNames.retrieve());
                        return productsNames.retrieve();
                    }
                    productsNames.findNext();
                }
                if (productsNames.retrieve().getName().compareToIgnoreCase(name) == 0)
                {
                    System.out.println("Product Name found ");
                    System.out.println(productsNames.retrieve());
                    return productsNames.retrieve();
                }
            }
        }
        System.out.println("No product found with this name");
        return null;
    }

  //------------------------------------------------------------     
 // This method displays all products that are out of stock.
    public void Track_Out_Stock_Products()
    {
        // If the products tree is empty, there is no data to check
        if (productsIDs.empty())
            System.out.println("No products data available");

        else {
            // Traverse the AVL tree and print every product whose stock = 0
            // The method returns how many out-of-stock products were found
          int count = productsIDs.inOrdertraverseOutStock();

            // If no products had stock = 0, print a message
            if (count == 0)
               System.out.println("No out-of-stock products found");
        }
    }
 
    //------------------------------------------------------------ 
    //Checks if a product with the given ID exists in the active products tree
    public boolean checkProductID( int PID )
    {
        return productsIDs.find(PID);
    }
    //------------------------------------------------------------  
    //Returns the Product object for the given product ID, if it exists
    public Product getProductData ( int PID )
    {
        if (productsIDs.find(PID))
            return productsIDs.retrieve();
        return null;
    }

    //------------------------------------------------------------  
    /*
     Returns a list of products whose price is between minPrice and maxPrice (inclusive).
     This uses the intervalSearchprice method in the AVLTree.
     */
    public LinkedList <Product> getPriceRange( double minPrice, double maxPrice)
    {
        LinkedList <Product> data = productsIDs.intervalSearchprice(minPrice, maxPrice);
        return data;
    }
    
}
