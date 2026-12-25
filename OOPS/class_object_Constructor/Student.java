package OOPS.class_object_Constructor;

public class Student {
    public static void main(String[] args) {
        // Details A = new Details();
        // A.id=10;
        // A.name="Irfan";
        // A.age=26;
        // A.nos=36;
        // System.out.println(A.name);
        // A.study();

        Details d1 = new Details(101, 26, "Irfan", 5);
        Details d2 = new Details(102, 24, "Rijwan", 3);
        Details d3 = new Details(103, 28, "Aman", 7);
        Details d4 = new Details(104, 22, "Priya", 1);
        Details d5 = new Details(105, 30, "Rahul", 9);
        Details d6 = new Details(106, 25, "Sneha", 4);
        Details d7 = new Details(107, 27, "Vikram", 6);
        Details d8 = new Details(108, 23, "Ananya", 2);
        Details d9 = new Details(109, 29, "Karan", 8);
        Details d10 = new Details(110, 31, "Pooja", 10);

        d1.study();
    }
}
