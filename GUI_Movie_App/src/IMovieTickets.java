/*
---------------------------------------------------------------
   INTERFACE CLASS: IMovieTickets
---------------------------------------------------------------
Purpose:
 - This interface defines a *contract* that any class which deals 
   with movie ticket logic must follow.
 - It ensures all implementing classes include:
      1. CalculateTotalTicketPrice()
      2. ValidateData()
 - In an exam, this is normally GIVEN. You just need to implement it.
*/

public interface IMovieTickets {
    
    // Calculates total ticket cost (including VAT)
    double CalculateTotalTicketPrice(int numberOfTickets, double ticketPrice);
    
    // Validates data (movie name, price, and ticket count) 
    boolean ValidateData(MovieTicketData movieTicketData);
    
}

/*
A contract. It just says "any class that promises to do movie ticket logic 
must have these methods." 
*/