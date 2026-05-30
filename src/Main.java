import java.util.Scanner;

class BankAccount {

    int accNo;
    String name;
    String password;
    double balance;

    //Account Opening
    void openAccount(int accNo, String name, String password, double balance) {
        this.accNo = accNo;
        this.name = name;
        this.password = password;
        this.balance = balance;
        System.out.println("Account Opened Successfully");
    }

    //method Deposit
    void deposit(double amount) {
        balance = balance + amount;
        System.out.println(amount + " Deposit Successfully");
    }

    //credit method
    void credit(double amount){
        if(amount <= balance){
            balance = balance - amount;
            System.out.println(amount + " Credit Successfully");
        }else{
            System.out.println(" Balance insufficient ");
        }

    }

    //login method
    boolean login(String name, String password) {
        if (this.name.equals(name) && this.password.equals(password)) {
            return true;
        }
        return false;
    }

    // check Balance
    void checkBalance() {
        System.out.println("Current Account " + balance);
    }
}

class BankingProject {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        BankAccount arr[] = new BankAccount[5];
        int count = 0;

        while (true) {
            System.out.println("----------Bank Menu------------");
            System.out.println("1. Login/Registration ");
            //System.out.println("2. Open Account ");
            System.out.println("2. Deposit ");
            System.out.println("3. Credit/Withdraw ");
            System.out.println("4. Check Balance ");
            System.out.println("5. Exit ");

            System.out.println(" Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                //Login/Registration
                case 1:
                    System.out.println("1. Register ");
                    System.out.println("2. Login ");

                    int ch = sc.nextInt();
                    if (ch == 1) {
                        if (count < arr.length) {
                            arr[count] = new BankAccount();

                            System.out.println(" Enter Account No. ");
                            int accNo = sc.nextInt();
                            sc.nextLine();

                            System.out.println(" Enter Name ");
                            String name = sc.nextLine();

                            System.out.println(" Enter Password ");
                            String pass = sc.nextLine();

                            System.out.println(" Enter Balance ");
                            double bal = sc.nextDouble();

                            arr[count].openAccount(accNo, name, pass, bal);
                            count++;

                        } else {
                            System.out.println(" Bank Storage fill. ");
                        }
                    } else if (ch == 2) {
                        sc.nextLine();
                        System.out.println(" Enter Name ");
                        String name = sc.nextLine();

                        System.out.println(" Enter Password ");
                        String pass = sc.nextLine();

                        boolean found = false;
                        for (int i = 0; i < count; i++) {
                            if (arr[i].login(name, pass)) {
                                System.out.println(" Login Successfully ");
                                found = true;
                                break;
                            }
                        }
                        if (!found) {
                            System.out.println("Invalid Username or Password");
                        }
                    }
                    break;

                case 2:
                    System.out.println(" Enter Account No. ");
                    int depAcc = sc.nextInt();
                    sc.nextLine();

                    boolean depFound = false;
                    for (int i = 0; i < count; i++) {
                        if (arr[i].accNo == depAcc) {
                            System.out.println(" Enter Deposit Ammount ");
                            double amt = sc.nextDouble();
                            arr[i].deposit(amt);
                            depFound = true;
                            break;
                        }
                    }
                    if (!depFound) {
                        System.out.println("Account Not Found");
                    }
                    break;

                case 3:
                    System.out.println("Enter Your Account Number: ");
                    int creAcc = sc.nextInt();
                    boolean creFound = false;
                    for (int i =0; i<count; i++){
                        if (arr[i].accNo == creAcc){
                            System.out.println(" Enter Credit Amount: ");
                            double amt = sc.nextDouble();
                            arr[i].credit(amt);
                            creFound = true;
                            break;
                        }
                    }if(!creFound){
                        System.out.println("Amount noy found");

                }break;

                case 4:
                    System.out.println(" Enter Your Account No. ");
                    int balAcc = sc.nextInt();
                    boolean balFound = false;
                    for (int i = 0; i < count; i++) {
                        if (arr[i].accNo == balAcc) {
                            arr[i].checkBalance();
                            balFound = true;
                            break;
                        }
                    }
                    if (!balFound) {
                        System.out.println("Account not found");
                    }
                    break;

                case 5:
                    System.out.println(" Thank You ");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");

            }
        }
    }
}