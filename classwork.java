package coding_language;

import java.util.Scanner;

public class classpractice {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
//		1. to check whether it is printing true or not
//		int i = 15;
		
	//	if(i == 10) {
		//	System.out.println(" i is 10 ");
	//	}
	//	else if(i == 15) {
		//	System.out.println(" i is 15 ");
//		}
//		else if ( i == 20 ) {
	//		System.out.println(" i is 20 ");
//		}
//		else {
	//		System.out.println(" i is not present ");
//		}

//2. To check whether a temp is +ve, -ve or zero
//		int num;
//		System.out.println(" Enter a temperature: ");
//		num = sc.nextInt();
//		
//		if( num > 0 ) {
//			System.out.println( num + " Safe for outdoor activities" );
//		}
//		else if( num < 0 ) {
//			System.out.println( num + " Too cold for outdoor activities: ");
//		}
//		else {
//			System.out.println("Invalid input");
//		}

	// 3. to check whether it is a vowel or consonant
		
//		System.out.println( " Enter a letter: " );
//		char ch = sc.next().charAt(0);
//		if( ch >= 'a' && ch <= 'z' ) {
//			if( ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ) {
//			System.out.println( ch + "  Vowel " );
//		}
//			else if( ch != 'a' || ch != 'i' || ch != 'o' || ch != 'e' || ch != 'u'){
//				System.out.println( ch + " Consonant "  );
//			}
//			else {
//				System.out.println("Not an alphabet");
//				
//			}
//						
//	}
		
		// 4. to find return a string value 
		
//		 System.out.println("Enter a string: ");
//		 String M = sc.nextLine();
//		// String rock, paper, scissor;
//		 
//		 switch(M) {
//		 case "rock":
//			 		 System.out.println( " Rock beats scissor " + M);
//				 break;
//			
//			 
//		 case "scissors":
//			 System.out.println( " Scissors beats paper " + M);
//			 break;
//			 
//		 case "paper": 
//			 System.out.println( " paper beats rock " + M);
//			 break;
//			 
//		 default:
//		        System.out.println( " Invalid case " ); 
//			 
//			 
//		 }
		
		// 5. WAP to find the sum of all elements in a 1-D array.
		        // Taking array size from user
//		        System.out.print("Enter the size of the array: ");
//		        int n = sc.nextInt();
//
//		        int[] arr = new int[n];
//		        int sum = 0;
//
//		        // Input array elements
//		        System.out.println("Enter " + n + " elements:");
//		        for (int i = 0; i < n; i++) {
//		            arr[i] = sc.nextInt();
//		            sum += arr[i]; // adding element to sum
//		        }

		        // Printing result
//		        System.out.println("Sum of all elements = " + sum);
////
//		        sc.close();
		     // 6. to find the largest element in 1-D array
//		        int[] numbers = {45, 12, 67, 89, 34, 23, 99, 10000};
//
//		        int max = numbers[0]; // Assume first element is the largest initially
//
//		        for (int i = 1; i < numbers.length; i++) {
//		            if (numbers[i] > max) {
//		                max = numbers[i]; // Update max if current element is greater
//		            }
//		        }
//
//		        System.out.println("The largest element in the array is: " + max);
//		        
//				        
		        // 7. to print even numbers
//		        int[] numbers = {10, 15, 22, 33, 42, 55, 60};
//
//		        System.out.println("Even numbers in the array:");
//		        for (int num : numbers) {
//		            if (num % 2 == 0) {
//		                System.out.println(num);
//		            }
//		        }
		        
		        //8. Reverse 1D array elements and print
//		        int[] numbers = {10, 20, 30, 40, 50};
//
//		        System.out.println("Original array:");
//		        for (int num : numbers) {
//		            System.out.print(num + " ");
//		        }
//
//		        // Reverse the array in-place
//		        int start = 0;
//		        int end = numbers.length - 1;
//		        while (start < end) {
//		            int temp = numbers[start];
//		            numbers[start] = numbers[end];
//		            numbers[end] = temp;
//		            start++;
//		            end--;
//		        }
//
//		        System.out.println("\nReversed array:");
//		        for (int num : numbers) {
//		            System.out.print(num + " ");
//		        }
		
		// 9. ARRAY
//		 
//		        int n = sc.nextInt();
//
//		        int[] stairs = new int[n];
//		        for (int i = 0; i < n; i++) {
//		            stairs[i] = sc.nextInt();
//		        }
//
//		     
//		        int count = 0;
//		        for (int i = 0; i < n; i++) {
//		            if (stairs[i] % 3 == 0) {
//		                count++;
//		            }
//		        }
//
//		        // Output the result
//		        System.out.println(count);
//
//		        sc.close();
		
		// 10. 
//		 int n = sc.nextInt();
//	        int[] marks = new int[n];
//
//	        // Input: array elements
//	        for (int i = 0; i < n; i++) {
//	            marks[i] = sc.nextInt();
//	        }
//
//	        // Sort the array
//	       
//
//	        // Check for consecutiveness
//	        boolean isConsecutive = true;
//	        for (int i = 1; i < n; i++) {
//	            if (marks[i] != marks[i - 1] + 1) {
//	                isConsecutive = false;
//	                break;
//	            }
//	        }
//
//	        // Output
//	        System.out.println(isConsecutive ? 1 : 0);
		
		// string 1st code 01-09-2025
//		String str1 = "string Examples";
//		int length = str1.length(); // function
//		char ch = str1.charAt(5); // g aayega kyukinindexing 0 se start hori h!
//		int indf = str1.indexOf("s");
//		int indf1 = str1.lastIndexOf("s");
//		String str2 = str1.toUpperCase();
//		String str3 = str1.toLowerCase();
//		String str4 = str1.replace("g", "h");
//		System.out.println("Total length of String Str1 = " + length);
//		System.out.println("Character at the index of 5 in String Str1 = " + ch);
//		System.out.println("Printing the first index of 5 from Str1 = " + indf);
//		System.out.println("Printing the last index of 5 from Str1 =" + indf1);
//		System.out.println("Printing the uppercase of Str1 =" + str2);
//		System.out.println("Printing the lowercase of Str1 =" + str3);
//		System.out.println("Replacing the character and printing of Str1= " + str4);
		
		// to check string
		//String str1 = "Hello"; // immutable 
//		str1.concat("World");
//		System.out.println(str1.concat("World"));
		
		// string question 
//		 String A = sc.next();
//	        String B = sc.next();
//	        
//	        
//	        System.out.println(A.length() + B.length());
//	        
//	        
//	        if (A.compareTo(B) > 0) {
//	            System.out.println("Yes");
//	        } else {
//	            System.out.println("No");
//	        }
//	        
//	        String capA = A.substring(0,1).toUpperCase() + A.substring(1);
//	        String capB = B.substring(0,1).toUpperCase() + B.substring(1);
//	        System.out.println(capA + " " + capB);

//public class MyClass1cp {
//	public void myFunc() {
//	int x = 5;
//	int y = 10;
//	int c = x+y;
//	System.out.println(c);
//}
//
//public static void main(String[] args) {
//	MyClass1 obj1 = new MyClass1();
//	System.out.println("Method Calling " );
//	obj1.myFunc();
//}
//}

                          // static method 
public class MyClass1cp  {
//	public static void myFunc(int speed, String brand) { // 2 parameters int and string
//		System.out.println( brand + " running with " + speed + " km/hrs " );
//		
//	
//}
//
//public static void main(String[] args) {
//	MyClass1cp obj1 = new MyClass1cp();
//	MyClass1cp obj2 = new MyClass1cp();
//	obj1.myFunc(100, "Tesla");
//	obj2.myFunc(120, "Honda");
//}
	
	// Encapsulation Example: Book class
//	class Book {
//	    // private fields (cannot be accessed directly outside this class)
//	    private String title;
//	    private String author;
//	    private boolean isIssued;  // to track book status
//
//	    // Constructor
//	    public Book(String title, String author) {
//	        this.title = title;
//	        this.author = author;
//	        this.isIssued = false; // by default not issued
//	    }
//
//	    // Getter methods (to access private fields safely)
//	    public String getTitle() {
//	        return title;
//	    }
//
//	    public String getAuthor() {
//	        return author;
//	    }
//
//	    // Method to issue a book
//	    public void issueBook() {
//	        if (!isIssued) {
//	            isIssued = true;
//	            System.out.println("The book \"" + title + "\" by " + author + " has been issued.");
//	        } else {
//	            System.out.println("Sorry, the book \"" + title + "\" is already issued.");
//	        }
//	    }
//
//	    // Method to return a book
//	    public void returnBook() {
//	        if (isIssued) {
//	            isIssued = false;
//	            System.out.println("The book \"" + title + "\" has been returned.");
//	        } else {
//	            System.out.println("This book was not issued.");
//	        }
//	    }
//	}

//public class Function2cp {
//	 public static void main(String[] args) {
//	        int n = 10; // Example: Find the 10th Fibonacci number
//	        int result = fibonacci(n);
//	        System.out.println("The " + n + "th Fibonacci number is: " + result);
//	    }
//
//	    public static int fibonacci(int n) {
//	        if (n <= 0) {
//	            return 0;
//	        } else if (n == 1) {
//	            return 1;
//	        } else {
//	            return fibonacci(n - 1) + fibonacci(n - 2);
//	        }
//	    }
//
//	
//
//}

//class BankAccount {
//    
//    private int accountNumber;
//    private double balance;
//
//    BankAccount(int accNo, double bal) {
//        accountNumber = accNo;
//        balance = bal;
//    }
//
//   
//    public double getBalance() {
//        return balance;
//    }
//
//    
//    public void deposit(double amount) {
//        balance = balance + amount;
//    }
//
//    
//    public void withdraw(double amount) {
//        if (amount <= balance) {
//            balance = balance - amount;
//        } else {
//            System.out.println("Not enough balance!");
//        }
//    }
//
//
//
//
//    public static void main(String[] args) {
//        BankAccount acc = new BankAccount(101, 1000);
//
//        System.out.println("Initial Balance: " + acc.getBalance());
//
//        acc.deposit(500);
//        System.out.println("After Deposit: " + acc.getBalance());
//
//        acc.withdraw(300);
//        System.out.println("After Withdraw: " + acc.getBalance());
//    }
//    }


	


	        
	    }
	}
