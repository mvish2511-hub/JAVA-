public class PrintStatements {
    public static void main(String[] args) {
        // part 1
        String name = "Vishnu";
        int age = 19;
        String edu = "pursing B.Tech Degree";
        System.out.println("Name: "+name );
        System.out.println("Age: "+age);
        System.out.println("Educational qualification: "+edu);
        System.out.println();

        // part 2
        String firstName = "Vishnu";
        String lastName = "Priya";
        System.out.print(firstName+" ");
        System.out.print(lastName);
        System.out.println();

        // part 3
        double percentage = 96.67;
        char grade = 'S';
        boolean passed  = true;
        System.out.printf("%n=============================");
        System.out.printf("%n%20s","STUDENT REPORT");
        System.out.printf("%n=============================%n");
        System.out.printf("%-11s: %s%n","Name",name);
        System.out.printf("%-11s: %d%n","Age",age);
        System.out.printf("%-11s: %.2f%%%n", "Percentage", percentage);
        System.out.printf("%-11s: %c%n", "Grade", grade);
        System.out.printf("%-11s: %s%n", "Status", passed ? "Passed" : "Failed");

        // part 4
        System.out.println("\nNew line example\nSecond line");
        System.out.println("Name\tAge");
        System.out.println("He said \"Hello\"");
        System.out.println("File path: C:\\Java\\Programs");

    }
}
