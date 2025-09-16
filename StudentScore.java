import java.util.Scanner;

class Student {
    int rollNumber;

    void readNumber(int n) {
        rollNumber = n;
    }

    void printNumber() {
        System.out.println("Roll No: " + rollNumber);
    }
}

class Test extends Student {
    int sub1, sub2, sub3;

    void readMarks(int m1, int m2, int m3) {
        sub1 = m1;
        sub2 = m2;
        sub3 = m3;
    }

    void printMarks() {
        System.out.println("Marks in Subject-1: " + sub1);
        System.out.println("Marks in Subject-2: " + sub2);
        System.out.println("Marks in Subject-3: " + sub3);
    }
}

interface Sports {
    void readWt(double n);

    void printWt();
}

class Results extends Test implements Sports {
    double total, sportWt;
    static double highestTotalMarks = 0;
    static int highestTotalRollNo;
    static int highestSub1 = 0;
    static int highestSub2 = 0;
    static int highestSub3 = 0;
    static int highestSub1RollNo; 
    static int highestSub2RollNo;
    static int highestSub3RollNo;

    public void readWt(double n) {
        sportWt = n;
    }

    public void printWt() {
        System.out.println("Sports Weightage: " + sportWt);
    }

    void display() {
        total = sub1 + sub2 + sub3 + sportWt;
        printNumber();
        printMarks();
        printWt();
        System.out.println("Total Score: " + total);
        updateHighestMarks();
    }
    void updateHighestMarks() { 
        if (total > highestTotalMarks) {
            highestTotalMarks = total; 
            highestTotalRollNo = rollNumber;
        } 
       if (sub1 > highestSub1) {
            highestSub1 = sub1; 
            highestSub1RollNo = rollNumber;
        } 
        if (sub2 > highestSub2) {
            highestSub2 = sub2; 
            highestSub2RollNo = rollNumber; 
                    
        }
        if(sub3 > highestSub3) {
            highestSub3 = sub3;
            highestSub3RollNo = rollNumber;
        }
    }
    static void displayHighestMarks() {
        System.out.println("\nHighest Total Marks: " + highestTotalMarks + " (Roll No: " + highestTotalRollNo + ")");
        System.out.println("Highest Marks in Subject-1: " + highestSub1 + " (Roll No: " + highestSub1RollNo + ")"); 
        System.out.println("Highest Marks in Subject-2: " + highestSub2 + " (Roll No: " + highestSub2RollNo + ")");
        System.out.println("Highest Marks in Subject-3: " + highestSub3 + " (Roll No: " + highestSub3RollNo + ")"); 
        }
}

public class StudentScore {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of students: ");
        int n = sc.nextInt();
        Results[] students = new Results[n];

        for (int i = 0; i < n; i++) {
            students[i] = new Results();
            System.out.println("\nEnter details of student-" + (i + 1));
            System.out.print("Roll Number: ");
            students[i].readNumber(sc.nextInt());
            System.out.print("Subject-1 Marks: ");
            int m1 = sc.nextInt();
            System.out.print("Subject-2 Marks: ");
            int m2 = sc.nextInt();
            System.out.print("Subject-3 Marks: ");
            int m3 = sc.nextInt(); 
            students[i].readMarks(m1, m2, m3);
            System.out.print("Sports Weightage: ");
            students[i].readWt(sc.nextDouble());
        }

        for (int i = 0; i < n; i++) {
            System.out.println("\nDetails of Student-" + (i + 1) + " ~");
            students[i].display();
        }
        Results.displayHighestMarks();
       // sc.close();
    }
}
