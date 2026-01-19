import java.util.Scanner;
import java.util.Arrays;

public class trial {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String[] customers = {"Harry Potter", "Ron Weasley", "Hermione Granger"};
        double[] sales = {100000, 200000, 400000};
        // will add an array for specific products
        double[] payments = {50000, 10000, 100000};
        double[] accounts_receivable = {50000, 190000, 300000};
        String status;
        String username;
        String password;
        int customerID;
        int choice, accounts_choice, transaction_choice, sales_choice, payment_choice;
        double amount;
        int counter;


        boolean isRunning = false;

        while (isRunning==false)
            System.out.print("Enter username:");
            username=s.next();
            System.out.print("Enter password:");
            password=s.next();

            if ((username.equals("admin")) && (password.equals("admin101")))
                isRunning = true;
            else
                System.out.println("Incorrect username or password. Please try again.");


        
        while (isRunning==true) {
            System.out.println("M A I N  M E N U");
            System.out.println("1] Display Accounts");
            System.out.println("2] Customer Transaction");
            System.out.println("3] Add a Customer Account");
            System.out.println("4] Remove a Customer Account");
            System.out.println("5] Exit Program");
            System.out.println();
            System.out.print("Choose an option [1-5]: ");
            choice = s.nextInt();
            System.out.println();

            if (choice == 1) {
                boolean run1 = true;
                while (run1) {
                    System.out.println("A C C O U N T S");

                    if (customers.length > 0) {
                        System.out.println("1] See Paid");
                        System.out.println("2] See Unpaid");
                        System.out.println("3] See All");
                        System.out.println("4] Back");
                        System.out.println();
                        System.out.print("Choose an option [1-4]: ");
                        accounts_choice = s.nextInt();
                        System.out.println();

                        if (accounts_choice == 1) {
                            counter = 0;

                            System.out.println("PAID ACCOUNTS");
                            System.out.println();

                            for (int i = 0; i < customers.length; i++) {
                                if (sales[i] == payments[i]) {
                                    counter++;
                                    System.out.println("Customer " + counter + ": " + customers[i] + " (ID: " + i + ")");
                                    System.out.printf("Sales Amount: P %,.2f%n", sales[i]);
                                    System.out.printf("Payment Amount: P %,.2f%n", payments[i]);
                                    System.out.printf("Accounts Receivable: P %,.2f%n", accounts_receivable[i]);
                                    System.out.println();
                                    System.out.println("--------------------------------------------------------------");
                                    System.out.println();
                                }
                            }

                            if (counter == 0) {
                                System.out.println("No fully paid accounts.");
                                System.out.println();
                            }

                            run1 = false;

                        } else if (accounts_choice == 2) {
                            counter = 0;

                            System.out.println("UNPAID ACCOUNTS");
                            System.out.println();

                            for (int i = 0; i < customers.length; i++) {
                                if (sales[i] > payments[i]) {
                                    counter++;
                                    System.out.println("Customer " + counter + ": " + customers[i] + " (ID: " + i + ")");
                                    System.out.printf("Sales Amount: P %,.2f%n", sales[i]);
                                    System.out.printf("Payment Amount: P %,.2f%n", payments[i]);
                                    System.out.printf("Accounts Receivable: P %,.2f%n", accounts_receivable[i]);
                                    System.out.println();
                                    System.out.println("--------------------------------------------------------------");
                                    System.out.println();
                                }
                            }

                            if (counter == 0) {
                                System.out.println("All accounts have been fully paid.");
                                System.out.println();
                            }

                            run1 = false;

                        } else if (accounts_choice == 3) {
                            System.out.println("ALL ACCOUNTS");
                            System.out.println();

                            for (int i = 0; i < customers.length; i++) {
                                if (sales[i] == payments[i]) {
                                    status = "PAID";
                                } else {
                                    status = "UNPAID";
                                }

                                System.out.println("Customer " + (i + 1) + ": " + customers[i] + " (ID: " + i + ")");
                                System.out.println("STATUS: " + status);
                                System.out.printf("Sales Amount: P %,.2f%n", sales[i]);
                                System.out.printf("Payment Amount: P %,.2f%n", payments[i]);
                                System.out.printf("Accounts Receivable: P %,.2f%n", accounts_receivable[i]);
                                System.out.println();
                                System.out.println("--------------------------------------------------------------");
                                System.out.println();
                            }

                            run1 = false;

                        } else if (accounts_choice == 4) {
                            run1 = false;
                            
                        } else {
                            System.out.println("ERROR: Invalid input. Please enter a number from 1 to 4 only.");
                            System.out.println();
                        }

                    } else {
                        System.out.println("No accounts to show.");
                        System.out.println();
                        run1 = false;
                    }
                }

            } else if (choice == 2) {
                boolean run2 = true;
                while (run2) {
                    System.out.println("T R A N S A C T I O N");

                    if (customers.length > 0) {
                        System.out.print("Enter customer ID: ");
                        customerID = s.nextInt();
                        System.out.println();

                        while (true) {
                            if (customerID >= 0 && customerID < customers.length) {
                                System.out.println("ACCOUNT DETAILS");
                                System.out.println("Name: " + customers[customerID]);
                                System.out.println("ID: " + customerID);
                                System.out.printf("Sales Amount: P %,.2f%n", sales[customerID]);
                                System.out.printf("Payment Amount: P %,.2f%n", payments[customerID]);
                                System.out.printf("Accounts Receivable: P %,.2f%n", accounts_receivable[customerID]);
                                System.out.println();

                                System.out.println("ACTIONS");
                                System.out.println("1] Modify Sales Amount");
                                System.out.println("2] Modify Payment Amount");
                                System.out.println("3] Back");
                                System.out.println();
                                System.out.print("Choose an option [1-3]: ");
                                transaction_choice = s.nextInt();
                                System.out.println();

                                if (transaction_choice == 1) {
                                    boolean runSalesMod = true;
                                    while (runSalesMod) {
                                        System.out.println("1] Add");
                                        System.out.println("2] Subtract");
                                        System.out.println("3] Back");
                                        System.out.print("Choose an option [1-3]: ");
                                        sales_choice = s.nextInt();
                                        System.out.println();

                                        if (sales_choice == 1) {
                                            String runSalesAdd = "Y";
                                            while (runSalesAdd.equalsIgnoreCase("Y")) {
                                                System.out.print("Enter an amount: ");
                                                amount = s.nextDouble();
                                                sales[customerID] += amount;
                                                accounts_receivable[customerID] = sales[customerID] - payments[customerID];
                                                System.out.println();

                                                System.out.printf("P %,.2f has been added to the account of %s (ID: %d).%n", amount, customers[customerID], customerID);
                                                System.out.printf("Previous Sales Amount: P %,.2f%n", sales[customerID] - amount);
                                                System.out.printf("Current Sales Amount: P %,.2f%n", sales[customerID]);

                                                System.out.println();
                                                System.out.print("Add again? [Y/N]: ");
                                                runSalesAdd = s.next();
                                                System.out.println();
                                            }

                                        } else if (sales_choice == 2) {
                                            String runSalesSubtract = "Y";
                                            while (runSalesSubtract .equalsIgnoreCase("Y")) {
                                                System.out.print("Enter an amount: ");
                                                amount = s.nextDouble();

                                                if (amount <= sales[customerID]) {
                                                    sales[customerID] -= amount;
                                                    accounts_receivable[customerID] = sales[customerID] - payments[customerID];
                                                    System.out.println();

                                                    System.out.printf("P %,.2f has been deducted from the account of %s (ID: %d).%n", amount, customers[customerID], customerID);
                                                    System.out.printf("Previous Sales Amount: P %,.2f%n", sales[customerID] + amount);
                                                    System.out.printf("Current Sales Amount: P %,.2f%n", sales[customerID]);
                                                } else {
                                                    System.out.println("The amount you want to deduct cannot be greater than the current sales amount. Please try again.");
                                                    System.out.println();
                                                }

                                                System.out.println();
                                                System.out.print("Subtract again? [Y/N]: ");
                                                runSalesSubtract = s.next();
                                                System.out.println();
                                            }

                                        } else if (sales_choice == 3) {
                                            runSalesMod = false;

                                        } else {
                                            System.out.println("ERROR: Invalid input. Please enter a number from 1 to 3 only.");
                                            System.out.println();
                                        }
                                    }

                                } else if (transaction_choice == 2) {
                                    boolean runPayMod = true;
                                    while (runPayMod) {
                                        System.out.println("1] Add");
                                        System.out.println("2] Subtract");
                                        System.out.println("3] Back");
                                        System.out.print("Choose an option [1-3]: ");
                                        payment_choice = s.nextInt();
                                        System.out.println();

                                        if (payment_choice == 1) {
                                            String runPayAdd = "Y";
                                            while (runPayAdd.equalsIgnoreCase("Y")) {
                                                System.out.print("Enter an amount: ");
                                                amount = s.nextDouble();

                                                if ((payments[customerID] + amount) <= sales[customerID]) {
                                                    payments[customerID] += amount;
                                                    accounts_receivable[customerID] = sales[customerID] - payments[customerID];
                                                    System.out.println();

                                                    System.out.printf("P %,.2f has been added to the payment of %s (ID: %d).%n", amount, customers[customerID], customerID);
                                                    System.out.printf("Previous Payment Amount: P %,.2f%n", payments[customerID] - amount);
                                                    System.out.printf("Current Payment Amount: P %,.2f%n", payments[customerID]);
                                                } else {
                                                    System.out.println("Adding this amount will result in an overpayment. Please try again.");
                                                    System.out.println();
                                                }

                                                System.out.println();
                                                System.out.print("Add again? [Y/N]: ");
                                                runPayAdd = s.next();
                                                System.out.println();
                                            }

                                        } else if (payment_choice == 2) {
                                            String runPaySubtract = "Y";
                                            while (runPaySubtract.equalsIgnoreCase("Y")) {
                                                System.out.print("Enter an amount: ");
                                                amount = s.nextDouble();

                                                if (amount <= payments[customerID]) {
                                                    payments[customerID] -= amount;
                                                    accounts_receivable[customerID] = sales[customerID] - payments[customerID];
                                                    System.out.println();

                                                    System.out.printf("P %,.2f has been deducted from the payment of %s (ID: %d).%n", amount, customers[customerID], customerID);
                                                    System.out.printf("Previous Payment Amount: P %,.2f%n", payments[customerID] + amount);
                                                    System.out.printf("Current Payment Amount: P %,.2f%n", payments[customerID]);
                                                } else {
                                                    System.out.println("The amount you want to subtract cannot be greater than the current payment amount. Please try again.");
                                                    System.out.println();
                                                }

                                                System.out.println();
                                                System.out.print("Subtract again? [Y/N]: ");
                                                runPaySubtract = s.next();
                                                System.out.println();
                                            }

                                        } else if (payment_choice == 3) {
                                            runPayMod = false;

                                        } else {
                                            System.out.println("ERROR: Invalid input. Please enter a number from 1 to 3 only.");
                                            System.out.println();
                                        }
                                    }

                                } else if (transaction_choice == 3) {
                                    run2 = false;
                                    break;

                                } else {
                                    System.out.println("ERROR: Invalid input. Please enter a number from 1 to 3 only.");
                                    System.out.println();
                                }

                            } else {
                                System.out.println("ERROR: Customer " + customerID + " does not exist. Please review the account details and try again.");
                                System.out.println();
                                break;
                            }
                        }

                    } else {
                        System.out.println("No existing accounts for transaction. Try adding a customer first.");
                        System.out.println();
                        run2 = false;
                    }
                }

            } else if (choice == 3) {
                String run3 = "Y";
                while (run3.equalsIgnoreCase("Y")) {
                    System.out.println("A D D  A  C U S T O M E R");

                    System.out.print("Enter customer first name: ");
                    String fname = s.next();
                    System.out.print("Enter customer last name: ");
                    String lname = s.next();
                    customers = Arrays.copyOf(customers, customers.length + 1);
                    customers[customers.length - 1] = fname + " " + lname;

                    System.out.print("Enter sales amount: ");
                    sales = Arrays.copyOf(sales, sales.length + 1);
                    sales[sales.length - 1] = s.nextDouble();

                    System.out.print("Enter payment amount: ");
                    payments = Arrays.copyOf(payments, payments.length + 1);
                    payments[payments.length - 1] = s.nextDouble();

                    accounts_receivable = Arrays.copyOf(accounts_receivable, accounts_receivable.length + 1);
                    accounts_receivable[accounts_receivable.length - 1] = sales[sales.length - 1] - payments[payments.length - 1];

                    System.out.println();
                    System.out.println("A new account has been added. (ID: " + (customers.length - 1) + ")");
                    System.out.print("Add another customer? [Y/N]: ");
                    run3 = s.next();
                    System.out.println();
                }

            } else if (choice == 4) {
                String run4 = "Y";
                while (run4.equalsIgnoreCase("Y")) {
                    System.out.println("R E M O V E  A  C U S T O M E R");
                    if (customers.length > 0) {
                        System.out.print("Enter customer ID: ");
                        customerID = s.nextInt();
                        System.out.println();

                        if (customerID >= 0 && customerID < customers.length) {
                            String confirm;

                            System.out.println("Name: " + customers[customerID]);
                            System.out.println("ID: " + customerID);
                            System.out.printf("Sales Amount: P %,.2f%n", sales[customerID]);
                            System.out.printf("Payment Amount: P %,.2f%n", payments[customerID]);
                            System.out.printf("Accounts Receivable: P %,.2f%n", accounts_receivable[customerID]);

                            System.out.println();
                            System.out.print("Are you sure you want to remove this customer's account? [Y/N]: ");
                            confirm = s.next();
                            System.out.println();

                            if (confirm.equalsIgnoreCase("Y")) {
                                for (int i = customerID; i < customers.length - 1; i++) {
                                    customers[i] = customers[i + 1];
                                    sales[i] = sales[i + 1];
                                    payments[i] = payments[i + 1];
                                }

                                customers = Arrays.copyOf(customers, customers.length - 1);
                                sales = Arrays.copyOf(sales, sales.length - 1);
                                payments = Arrays.copyOf(payments, payments.length - 1);

                                System.out.println("The account was removed successfully.");
                                System.out.print("Remove another customer? [Y/N]: ");
                                run4 = s.next();
                                System.out.println();

                            } else {
                                System.out.println("No changes were made.");
                                System.out.println();
                                run4 = "N";
                            }

                        } else {
                            System.out.println("ERROR: Customer ID " + customerID + " does not exist. Please review the account details and try again.");
                            System.out.println();
                        }

                    } else {
                        System.out.println("No existing accounts for removal. Try adding a customer first.");
                        System.out.println();
                        run4 = "N";
                    }
                }

            } else if (choice == 5) {
                System.out.println("Program Terminated.");
                isRunning = false;

            } else {
                System.out.println("ERROR: Invalid input. Please enter a number from 1 to 5 only.");
                System.out.println();
            }
        }

        s.close();
    }
}