package DSPROJECT;

import java.io.File;
import java.util.Scanner;


public class productsData {
   public static Scanner input = new Scanner (System.in);
   public static LinkedList<Product> products = new LinkedList<Product> ();

   public LinkedList<Product>  getproductsData ( )
   {
       return products;
   }
   
   public productsData ( String fileName)
   {
       
      try{
               File docsfile = new File(fileName);
               Scanner reader = new Scanner (docsfile);
               String line = reader.nextLine();
               
               while(reader.hasNext())
               {
                   line = reader.nextLine();
                   String [] data = line.split(","); 
                   
                   int pid = Integer.parseInt(data[0]);
                   String name =  data[1].trim();
                   double price = Double.parseDouble(data[2]);
                   int stock = Integer.parseInt(data[3]);

                   Product product = new Product(pid, name, price, stock );
                   products.insert(product);
               }
               reader.close();
           }
           catch (Exception ex) {
               System.out.println(ex.getMessage());
           }
   }

   public void addProduct()
   {
       System.out.print("Enter data productID: ");
       int pId = input.nextInt();
       while (checkProductID(pId))
       {
           System.out.println("number already taken: Please enter a valid productID:");
           pId = input.nextInt();
       }
       
       System.out.print("product Name: ");
       String name =input.next();
       
       System.out.print("price: ");
       double price = input.nextDouble();
       
       System.out.print("stock: ");
       int stock = input.nextInt();
       
       Product product = new Product(pId, name, price, stock);
       products.findFirst();
       products.insert(product);
   }

    public Product removeProduct()
    {
        if (products.empty())
        {
            System.out.println("Empty Products data");
        }
        else
        {
            System.out.print("Enter roduct ID: ");
            int productID = input.nextInt();
            
            boolean found = false;
            
            products.findFirst();
            while (!products.last())
            {
                if (products.retrieve().getProductId()== productID) {
                
                    found = true;
                    break;
                }
                products.findNext();
            }
            if (products.retrieve().getProductId()== productID)
                found = true;
        
            if (found )
            {
                
                Product p = products.retrieve();
                products.remove();
                p.setStock(-1);
                return p;
            }
        }
        System.out.println("Not exist product ID");
        return null;
    }

     public Product updateProduct()
     {
         if (products.empty())
         {
             System.out.println("Empty Products data");
         }
         else
         {
        	 
             System.out.print("Enter product ID: ");
             int productID = input.nextInt();
             
             boolean found = false;
             
             products.findFirst();
             while (!products.last())
             {
                 if (products.retrieve().getProductId()== productID)
                 {
                     found = true;
                     break;
                 }
                 products.findNext();
             }
             if (products.retrieve().getProductId()== productID)
                 found = true;
         
             if (found )
             {
                 Product p = products.retrieve();
                 products.remove();
                 //customers.retrieve().getCustomerId()
                 System.out.println("update Product ( "+productID+" )");
                 System.out.println("1. Update Name");
                 System.out.println("2. Update price");
                 System.out.println("3. Update stock");
                 System.out.print("Enter your choice: ");
                 int choice = input.nextInt();
                 
                 switch ( choice )
                 {
                     case 1:
                     {
                         System.out.print("product Name: ");
                         p.setName(input.next());
                         products.insert(p);
                     }
                     break;
                     case 2:
                     {
                         System.out.print("price: ");
                         p.setPrice( input.nextDouble());
                         products.insert(p);
                     }
                     break;
                     case 3:
                     {
                         System.out.print("stock: ");
                         int stock = input.nextInt();
                         p.setStock(stock);
                         products.insert(p);
                     }
                     break;
                     default:
                         System.out.println("Invalid Choice");
                 }
                 return p;
             }
         }
         System.out.println("No such product ID");
         return null;
     }

   public Product searchProductID()
   {
       if (products.empty())
       {
           System.out.println("Empty Products data");
       }
       else
       {
           System.out.print("Enter product ID: ");
           int productID = input.nextInt();
           
           boolean found = false;
           
           products.findFirst();
           while (!products.last())
           {
               if (products.retrieve().getProductId()== productID)
               {
                   found = true;
                   break;
               }
               products.findNext();
           }
           if (products.retrieve().getProductId()== productID)
               found = true;
       
           if (found )
               return products.retrieve();
       }
       System.out.println("No exist product ID");
       return null;
   }


   public Product searchProductName()
   {
       if (products.empty())
           System.out.println("Empty Products data");
       else
       {
           System.out.print("Enter product Name: ");
           String name = input.nextLine();
           name = input.nextLine();
           
           products.findFirst();
           for ( int i = 0 ; i < products.size() ; i++)
           {
               if (products.retrieve().getName().compareToIgnoreCase(name)== 0)
                   return products.retrieve();
               products.findNext();
           }
       }

       System.out.println("No exist product Name");
       return null;
   }
   
   
   public void Track_Out_Stock_Products() {
	   
	   boolean found = false;

	   products.findFirst();
	   for (int i = 0; i < products.size(); i++) {
	       if (products.retrieve().getStock() == 0) {
	    	
	           System.out.println(products.retrieve());
	          
	           found = true;
	       }
	       products.findNext();
	   }

	   if (!found) {
	       System.out.println("No out of stock products");
	   }
  
	   
	  
   }
   
   
   

   
   public boolean checkProductID( int PID )
   {
       if (! products.empty())
       {
           products.findFirst();
           for ( int i = 0 ; i< products.size() ; i++)
           {
               if (products.retrieve().getProductId() == PID)
                   return true;
               products.findNext();
           }
       }
       return false ;
   }

      public boolean AvailableProductID( int PID )
      {
          if (! products.empty())
          {
              products.findFirst();
              for ( int i = 0 ; i< products.size() ; i++)
              {
                  if (products.retrieve().getProductId() == PID && products.retrieve().getStock() != -1)
                      return true;
                  products.findNext();
              }
          }
          return false ;
      }
      
   public Product getProductData ( int PID )
   {
       if (! products.empty())
       {
           products.findFirst();
           while (!products.last())
           {
               if (products.retrieve().getProductId() == PID)
                   return products.retrieve();
               products.findNext();
           }
           if (products.retrieve().getProductId()== PID)
               return products.retrieve();
       }
       return null;
   }


}
