package DS;


public class Product {
   int productId;
   String name;
   double price;
   int stock;
   AVLTree <Integer,Integer> reviews = new AVLTree <Integer,Integer> ();

   
   //Default constructor, initializes the product with default values.
    
   public Product() {
       this.productId = 0;
       this.name = "";
       this.price = 0;
       this.stock = 0;
   }
   //Parameterized constructor.  
   public Product(int pid, String n, double p, int s) {
       this.productId = pid;
       this.name = n;
       this.price = p;
       this.stock = s;
   }
   //Increases the stock by the given amount
   public void addStock ( int stock)
   {
       this.stock += stock;
   }
   
   //Decreases the stock by the given amount
   public void removeStock ( int stock)
   {
       this.stock -= stock;
   }
   
   //Adds a review ID to the product's reviews tree
   public void addReview( Integer R)
   {
       reviews.insert(R, R);
   }
   
   //Removes a review ID from the product's reviews tree
   public boolean removeReview( Integer R)
   {
       return reviews.removeKey(R);
   }
   
   public AVLTree<Integer,Integer> getReviews ()
   {
       return reviews;
   }
   
   /*
    Returns a string representation of the product,
    Including its basic data, stock, and list of reviews if available.
    */
   public String toString() {
       String str =  "\nProduct ID: " + productId + ", Name: " + name + ", Price: " + price ;
       if ( stock == -1)
           str += "\nThis product had been archived and is no longer avialable for use ";
       else
           str += ", Stock: " + stock; 
       if ( ! reviews.empty())
       {
           str += "(Reviews List: " ;
           str += reviews;
           str += " )";
       }
       return str;        
   }
   /*
    Returns the product data in a line format suitable for saving to a file.
    Format: productId, name, price, stock
    */
   public String getDataToFile()
   {
       return productId + ", " + name + ", " + price + ", " + stock; 
   }

 //-------- Getters & Setters --------
   
   public int getProductId() {
       return productId;
   }

   public void setProductId(int productId) {
       this.productId = productId;
   }

   public String getName() {
       return name;
   }

   public void setName(String name) {
       this.name = name;
   }

   public double getPrice() {
       return price;
   }

   public void setPrice(double price) {
       this.price = price;
   }

   public int getStock() {
       return stock;
   }

   public void setStock(int stock) {
       this.stock = stock;
   }

}
