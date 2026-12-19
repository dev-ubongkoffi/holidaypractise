public class HolidayPractise {
  
     public static void main(String[] args){
     
     
 int originalNumber = 5837;
 
             int number = originalNumber;
 
        int reversedNumber =0;
 
                       int count = 0;
 
    while (number >0){
       
       
    int digit = number % 10;
    
    
       reversedNumber = reversedNumber  * 10 + digit;
       
       
           number = number / 10;
  
               
                 count++;
                 
                 
                 
  }
                            System.out.println(reversedNumber);
  
               
  

  
 if (reversedNumber == originalNumber){
  
     System.out.println("The number is a palindrome");
    
 }
       
      else { 
  
  System.out.println("The number is not a palindrome");
  
}
  
  
      }
      
          }  
        
//system design
//debugging
//engineering judgement
