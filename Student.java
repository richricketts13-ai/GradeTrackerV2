
import java.util.ArrayList;
import java.util.Collections;

public class Student {

    // class variables
     private String name;

     private ArrayList<Integer> grades;
    
     // Constructor
     public Student (String name) {

        this.name = name;

        grades = new ArrayList<>();

     }


     // Class Methods

     public void addGrade(int grade) {

        if (grade >= 0 && grade <= 100) {
            grades.add(grade);
        }
        else {
            System.out.println("Invalid input");

        }

     }


     public void removeGrade(int index) {

        if (grades.isEmpty()) {

            System.out.println("No Grades Currently");
        }
        else if (index < 1 || index > grades.size())  {

          System.out.println("Invalid Index"); 

        }
        else {

             grades.remove(index - 1);

             System.out.println("Grade removed successfully");
        }

     }



     public void viewGrades() {

        if (grades.isEmpty()) {

            System.out.println("No Grades Available");
        }
        else {

            for (int i = 0; i < grades.size(); i++) {
                
                System.out.println(name + "'s Grades:");
                System.out.println((i + 1) + ". " + grades.get(i));
           }
        }   
     }



     public int findHighest() {

        if (grades.isEmpty()) {

            System.out.println("No Grades Available");

            return 0;
        }
        return Collections.max(grades);
    }
        


     


     public int findLowest() {
        
        if (grades.isEmpty()) {

            System.out.println("No Grades Available");

            return 0;
        }
        return Collections.min(grades);
     }



     public double findAverage() {

        if (grades.isEmpty()) {

            System.out.println("No Grades Available");

            return 0;
        }
        int sum = 0;

        for (int i = 0; i < grades.size(); i++) {

            sum += grades.get(i);
        }
         double mean = ((double)sum / grades.size());

         return mean;
     }



}