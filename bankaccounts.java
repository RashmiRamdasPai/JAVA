import java.util.*;

class bankaccounts {
    String name;
    int accno;
    String accType;
    double balance;
    static int totalAccounts = 0;
    bankaccounts(String name,int accno,String accType,double amount){
        this.name = name;
        this.accno=accno;
        this.accType=accType;
        this.balance=amount;
        totalAccounts++;
    }
    void deposit(double amount){
        if(amount>0){
        balance+=amount;
        System.out.println("New balnce:"+balance);
    }
else{
    System.out.println("Invalid deposit");
}}
//Withdraw
void withdraw(double amount){
    if(balance>0 && amount<=balance){
        balance-=amount;
        System.out.println("Balance:"+balance);
    }
    else{
        System.out.println("Invalid withdraw");
    }
}
//Method to display depositor's name amd balance
void display(){
    System.out.println("Name:"+name);
    System.out.println("Account number:"+accno);
    System.out.println("Account type:"+accType);
    System.out.println("Balance:"+balance);
}
//Method to get total accounts
static int getTotalAccounts(){
    return totalAccounts;
}
}
//class to test Account class
Scanner sc = new Scanner(System.in);

class bankaccount{
    public static void main(String args[]){
        bankaccounts[] accounts = new bankaccounts[5];
        accounts[0]=new bankaccounts(sc.next());
    }
}