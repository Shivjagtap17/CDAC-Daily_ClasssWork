package com.cdac.main;

// User Defined Exception 
class InvalidAgeException extends Exception{
    /*
     * Returns the detail message string of this throwable.
     *
     * @return  the detail message string of this {@code Throwable} instance
     *          (which may be {@code null}).
     *          
                 public String getMessage() {
        			return detailMessage;
    				}
     */
  
	// u have to create parameterized constr for passing message to parent  so it will can parent parameter constr
	public  InvalidAgeException(String msg) {
		super(msg);	
	}
	
}
public class Test3 {
	public static void checkAge(int age) throws InvalidAgeException {
		if(age <18) {
			throw new InvalidAgeException("Dear Voter u are underage for Voting :(....");
		}
		System.out.println("Youu Eligible for Voting");
		
	}

	public static void main(String[] args) {
//		try {
//		Test3.checkAge(10);
//		}catch (InvalidAgeException ex) {
//			System.out.println("Exception occur for: " +ex.getMessage());
//		}
		
		try {throw new NumberFormatException();}
		catch(Exception e){System.out.println(e.getMessage());}
	}
}
