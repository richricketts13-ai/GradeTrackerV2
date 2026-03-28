import java.util.Scanner;



public class GradeTracker {
    
    public static void main(String[] args) {

        runMenu();
    }

    public static void runMenu() {

        Student student = new Student("Richie");

        Scanner input = new Scanner(System.in);

        int choice;

        while (true) { 

        System.out.println("1. Add Grades");

        System.out.println("--------------");

        System.out.println("2. Remove Grade");

         System.out.println("--------------");

        System.out.println("3. Find Average Grade");

         System.out.println("--------------");

        System.out.println("4. Find Highest Grade");

         System.out.println("--------------");

        System.out.println("5. Find Lowest Grade");

         System.out.println("--------------");

        System.out.println("6. View Grades");

         System.out.println("--------------");

        System.out.println("7. Exit");

        choice = input.nextInt();
        input.nextLine();

        switch (choice) {
            case 1 -> {
                System.out.println("Enter Grade: ");

                int grade = input.nextInt();

                student.addGrade(grade);
                
                System.out.println("Grade added successfully");
            }
            case 2 -> {
                System.out.println("Which grade to remove: ");

                int index = input.nextInt();

                student.removeGrade(index);

            }
            case 3 -> {
                System.out.println("The Average Grade is: " + student.findAverage());
            }
            case 4 -> {
                System.out.println("The Highest Grade is " + student.findHighest());
            }
            case 5 -> {
                System.out.println("The Lowest Grade is " + student.findLowest());
            }
            case 6 -> {
                student.viewGrades();
            }
            case 7 -> {
                System.out.println("Thanks for using");
                return;
            }
            default -> System.out.println("Invalid Option");

        }
     }

  }

}
