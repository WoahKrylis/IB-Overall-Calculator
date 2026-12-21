import java.util.*;

void main() {
    // Establishing Grades
    int FirstGrade = 0;
    int SecondGrade = 0;
    int ThirdGrade = 0;
    int FourthGrade = 0;
    int FifthGrade = 0;
    int SixthGrade = 0;
    // All Subject Groups in the IB
    String one = "Language & Literature";
    String two = "Sciences";
    String three = "Language Acquisition";
    String four = "Mathematics";
    String five = "Individuals & Societies";
    String six = "Arts";




// Formatting stuff
String bold = "\u001B[1m";
String reset = "\u001B[0m"; // Got assisted for bold, underline and reset.
    String underline = "\u001B[4m";

    // Starting place
    System.out.println(bold + underline + "Select your subjects individually" + reset);
    System.out.println("1. Language & Literature\n2. Sciences\n3. Language Acquisition\n4. Mathematics\n5. Individuals & Societies\n6. Arts");

   Scanner scanner = new Scanner(System.in);

   int subjectChoice = scanner.nextInt();
   String selectedSubject = "";

if (subjectChoice == 0)
{
    System.out.println("Invalid Choice.");
    System.exit(1);
}
   else if (subjectChoice == 1)
    {
        selectedSubject = one;
    }
    else if (subjectChoice == 2) {
       selectedSubject = two;
    }
    else if (subjectChoice == 3) {
       selectedSubject = three;
    }
    else if (subjectChoice == 4) {
       selectedSubject = four;
   }
    else if (subjectChoice == 5) {
       selectedSubject = five;
   }
    else if (subjectChoice == 6) {
       selectedSubject = six;
   }
    else if (subjectChoice > 6) {
       System.out.println("Invalid Choice.");
       System.exit(1);
   }
    else {
    System.out.println("Invalid Choice.");
    System.exit(1);
    }

    if (subjectChoice <= 6) {
        System.out.println("Selected Subject is " + selectedSubject);
        System.out.println("Please enter grade for " + selectedSubject);
        int grade = scanner.nextInt();
        // researched for this line
        if (grade < 1 || grade > 7) {
            System.out.println("Invalid grade.");
            System.exit(1);
        }
         FirstGrade = grade;
        System.out.println("You've entered your grade as " + FirstGrade);
    }
    System.out.println(" ");
    System.out.println("Please enter your second subject:");

    System.out.println("1. Language & Literature\n2. Sciences\n3. Language Acquisition\n4. Mathematics\n5. Individuals & Societies\n6. Arts");




     subjectChoice = scanner.nextInt();
     selectedSubject = "";

    if (subjectChoice == 0)
    {
        System.out.println("Invalid Choice.");
        System.exit(1);
    }
    else if (subjectChoice == 1)
    {
        selectedSubject = one;
    }
    else if (subjectChoice == 2) {
        selectedSubject = two;
    }
    else if (subjectChoice == 3) {
        selectedSubject = three;
    }
    else if (subjectChoice == 4) {
        selectedSubject = four;
    }
    else if (subjectChoice == 5) {
        selectedSubject = five;
    }
    else if (subjectChoice == 6) {
        selectedSubject = six;
    }
    else if (subjectChoice > 6) {
        System.out.println("Invalid Choice.");
        System.exit(1);
    }
    else {
        System.out.println("Invalid Choice.");
        System.exit(1);
    }

    if (subjectChoice <= 6) {
        System.out.println("Selected Subject is " + selectedSubject);
        System.out.println("Please enter grade for " + selectedSubject);
        int grade = scanner.nextInt();
        // researched for this line
        if (grade < 1 || grade > 7) {
            System.out.println("Invalid grade.");
            System.exit(1);
        }
         SecondGrade = grade;
        System.out.println("You've entered your grade as " + SecondGrade);
    }

}
