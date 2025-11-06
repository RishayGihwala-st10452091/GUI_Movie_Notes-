/*
---------------------------------------------------------------
   DATA CLASS: MovieTicketData
---------------------------------------------------------------
Purpose:
 - This class follows *encapsulation*.
 - It stores the movie ticket details in private fields.
 - It provides public getters and setters for controlled access.
 - It makes passing data between classes easier (data object).
*/

public class MovieTicketData 
{
    // highlight fields and click insert code to generate the getters and setters.   
    // Private fields = Encapsulation 
    private String movieName;
    private double ticketPrice;
    private int numberOfTickets;

    // Constructor 
    public MovieTicketData(String movieName, double ticketPrice, int numberOfTickets) {
        this.movieName = movieName;
        this.ticketPrice = ticketPrice;
        this.numberOfTickets = numberOfTickets;
    } 
    
    // Getters and Setters
    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(double ticketPrice) {
        this.ticketPrice = ticketPrice;
    }

    public int getNumberOfTickets() {
        return numberOfTickets;
    }

    public void setNumberOfTickets(int numberOfTickets) {
        this.numberOfTickets = numberOfTickets;
    }
   
}

// This class has almost no logic. It just carries values from the GUI into methods
/*
   That means you should create a simple class to represent one 
   "ticket purchase attempt" (the movie + number of tickets + price).  
*/   

