package DS;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class reviewsOperation {
    
    public static Scanner input = new Scanner (System.in);
    public static LinkedList<Review> reviews = new LinkedList<Review> ();

//-------------------------------------------------------------
//Returns the list that contains all reviews
    public LinkedList<Review>  getreviewsData ( )
    {
        return reviews;
    }
    
  //-------------------------------------------------------------
  /*
  Constructor to loads reviews from a file and links them to products 
  For each review:
  - Insert the review into the reviews list
  - If the product exists, add the review ID to that product 
  */
    public reviewsOperation ( String fileName, AVLTree<Integer, Product>  products)
    {
        
        try{
                File docsfile = new File(fileName);
                Scanner reader = new Scanner (docsfile);
                String line = reader.nextLine();
                
                while(reader.hasNext())
                {
                    line = reader.nextLine();
                    String [] data = line.split(","); 
                    int rid = Integer.parseInt(data[0]);
                    int pid = Integer.parseInt(data[1]);
                    int cid = Integer.parseInt(data[2]);
                    int rating =  Integer.parseInt(data[3]);
                    String comment =  data[4];
                    
                    Review review = new Review(rid, pid, cid, rating, comment );
                    reviews.insert(review);
                    
                    // Link the review to the product if the product exists
                    if (products.find(pid))
                    {
                        Product p = products.retrieve();
                        p.addReview(rid);
                        products.update(p);
                    }
                }
                reader.close();
            }
            catch (Exception ex) {
                System.out.println(ex.getMessage());
            }
    }

  //-------------------------------------------------------------
  //Adds a new review for a given customer and product 
    public Review AddReview(int cID, int pID)
    {
        System.out.println("Enter Review ID :");
        int reviewID = input.nextInt();
        
     // Ensure review ID is unique
        while (checkReviewID(reviewID))
        {
            System.out.print("Review ID already exists. Please enter another one: "); 
            reviewID = input.nextInt();
        }        
        
        System.out.print("Enter rating (1 to 5): ");
        int rate = input.nextInt();
        while ( rate >5 || rate <1)
        {
            System.out.print("Invalid rating. Please enter a value between 1 and 5: ");
            rate = input.nextInt();
        }

        System.out.print("Enter comment: ");
        String comment = input.nextLine();
        comment = input.nextLine();

        Review review = new Review (reviewID, pID, cID, rate,  comment );
        
     // Insert review at the end of the list
        reviews.findLast();
        reviews.insert(review);
        
        System.out.println("Review added successfully");
        return review;
    }

  //-------------------------------------------------------------
  /*
  Updates an existing review by its ID
  If the review ID does not exist, a message is printed
  */
    public void updateReview()
   {
       if  ( reviews.empty() )
       {
           System.out.println("No review data available");
           return;
       }
       
       Review review = new Review();
       
       System.out.print("Enter Review ID to update:");
        int reviewID = input.nextInt();
        
     // Ensure the review ID exists
        while (! checkReviewID(reviewID))
        {
            System.out.print("Review ID not found. Please enter a valid ID: ");
            reviewID = input.nextInt();
        }        
       
     // Locate the review node in the list
        reviews.findFirst();
        while (! reviews.last())
        {
            if (reviews.retrieve().getReviewId() == reviewID)
                break;
           reviews.findNext();
        }
        if (reviews.retrieve().getReviewId() == reviewID)
        {
            review = reviews.retrieve();
            reviews.remove();
            
            System.out.println("1. update rate");
            System.out.println("2. update comment");
            System.out.print("Enter choice ");
            int choice = input.nextInt();

            switch(choice)
            {
                case 1:
                {
                    System.out.print("Enter new rating (1 to 5): ");
                    int rate = input.nextInt();
                    while ( rate >5 || rate <1)
                    {
                        System.out.print("Invalid rating. Please enter a value between 1 and 5:");
                        rate = input.nextInt();
                    }
                    review.setRating(rate);
                }
                break;

                case 2:
                {
                    System.out.print("Enter new comment: ");
                    String comment = input.nextLine();
                    comment = input.nextLine();
                    review.setComment(comment);
                }
                break;
                default:
                    System.out.println("Invalid choice. No changes were made");
            }
            
         // Insert updated review back into the list
            reviews.findLast();
            reviews.insert(review);
            System.out.println("Review " + review.getReviewId() + " had been updated");
            System.out.println(reviews.retrieve());
        }
   }
   
  //-------------------------------------------------------------
  //Checks whether a specific review ID exists in the reviews list
    public boolean checkReviewID( int rID )
    {
        if (! reviews.empty())
        {
            reviews.findFirst();
            for (int i = 0 ; i< reviews.size() ; i++)
            {
                if (reviews.retrieve().getReviewId()== rID)
                    return true;
                reviews.findNext();
            }
        }
        return false ;
    }
}
