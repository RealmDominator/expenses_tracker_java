import java.util.Scanner;

public class Input{
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int choice;
        int numberOfExpenses;
        Expense[] expenses = new Expense[0];
        
        do{
            System.out.println("====== Personal Expense Tracker ======");
            System.out.println("\n"+"Menu");
            System.out.println("\n"+"1. ADD EXPENSES");
            System.out.println("2. VIEW EXPENSES");
            System.out.println("3. CALCULATE TOTAL SPENDING");
            System.out.println("4. EXIT");
            
            System.out.print("\n"+"Enter Your Choice : ");
            choice = sc.nextInt();
            sc.nextLine();
            
            switch (choice) {
                case 1:
                    do{
                        System.out.print("Enter the number of Expense you want to enter : ");
                        numberOfExpenses = sc.nextInt();
                        sc.nextLine();
                    
                        if (numberOfExpenses<0){
                            System.out.println("Invalid Responce. Enter the Number : ");
                        }
                        if (numberOfExpenses==0){
                            System.out.println("No Expense Recorded.");
                        }
                    }
                    while(numberOfExpenses<0);
                    
                    expenses = new Expense[numberOfExpenses];
                    
                    for (int i = 0; i<numberOfExpenses ; i++){
                    
                        System.out.println("Enter Expense "+(i+1));
                        
                        System.out.print("Enter Expense Name: ");
                        String name = sc.nextLine();
                        
                        System.out.print("Enter Category: ");
                        String category = sc.nextLine();
                        
                        System.out.print("Enter Amount (in Rupees): Rs.");
                        double amount = sc.nextDouble();
                        
                        sc.nextLine();
                        
                        expenses[i] = new Expense(name, category, amount);
                    }
                    break;
                case 2:
                    if (expenses.length == 0){
                        System.out.println("No Expenses recorded.");
                    }
                    else{
                        for (int i = 0; i<expenses.length ; i++){
                            System.out.println("Expense "+(i+1));
                            expenses[i].displayDetails();
                        }
                    }
                    break;
                case 3:

                    double totalExpenses = 0;
                    
                    System.out.println("====== Spending Summary ======");

                    if (expenses.length == 0){
                        System.out.println("No Expenses Present.");
                        System.out.println("Total Amount Spent: Rs. "+totalExpenses);
                    }
                    else{
                        for (int i = 0; i<expenses.length ; i++){
                            totalExpenses = totalExpenses + expenses[i].amount;
                        }

                        System.out.println("Total Expenses : "+ expenses.length);
                        System.out.println("Total Spending : Rs. "+ totalExpenses);
                    }
                    break;
                case 4:
                    
                case 5:
                    System.out.println("Thank You for Using Personal Expense Tracker.");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again!");
                    break;
            }
        }
        while(choice!=4 );

        sc.close();
    }
}

class Expense{
    String expenseName;
    String category;
    double amount;

    Expense(String expenseName, String category, double amount){
        this.expenseName=expenseName;
        this.category=category;
        this.amount=amount;
    }
    void displayDetails(){
        // System.out.println("Expense Details");
        System.out.println("Name : "+expenseName);
        System.out.println("Category : "+category);
        System.out.println("Amount : Rs."+amount);
    }
}