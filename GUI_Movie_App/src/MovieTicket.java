// MovieTicket will highlight red then you must confirm abstract methods auto generated. 
// Delete the auto generated code. 

/* Purpose:
 - This class IMPLEMENTS the IMovieTickets interface.
 - It contains the “brains” of the application (business rules).
 - It handles calculations and validation.
*/
public class MovieTicket implements IMovieTickets
{
    // Constant VAT rate of 14%  
    private static final double VAT_RATE = 0.14;
    
    // Calculate total ticket price (subtotal + VAT)
    @Override
    public double CalculateTotalTicketPrice(int numberOfTickets, double ticketPrice) 
    {
       double subTotal = numberOfTickets * ticketPrice;
       double vat = subTotal * VAT_RATE;
       
       return subTotal + vat;
    }
    // Validate that data entered is correct before processing 
    @Override
    public boolean ValidateData(MovieTicketData movieTicketData)
    {
      // Apply the validation rules from the question:
      // - Movie Ticket Name cannot be empty
      // - Movie Ticket Price > 0
      // - Number of Tickets > 0
      if(movieTicketData.getMovieName() == null || movieTicketData.getMovieName().trim().isEmpty()){
          return false;
      }  
      if(movieTicketData.getTicketPrice() <= 0){
          return false;
      }
      if(movieTicketData.getNumberOfTickets() <= 0){
          return false;
      }
      return true;
    }
 
}
   

// This is the business logic / brain of the app. 