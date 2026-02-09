import java.util.Scanner;
import java.util.ArrayList;

public class Main {
        public static void main(String[] args) {

                Scanner input = new Scanner(System.in);
                ArrayList<LabTest> selectedTests = new ArrayList<>();

                System.out.println("===== CLINICAL CHEMISTRY LAB SYSTEM =====");

                System.out.print("Enter patient's name: ");
                String name = input.nextLine();

                System.out.print("Enter patient's age: ");
                int age = input.nextInt();
                input.nextLine();

                System.out.print("Enter patient's sex (M/F): ");
                String sex = input.nextLine();

                Patient patient = new Patient(name, age, sex);
                patient.displayInfo();

                LabTest fbs = new LabTest("Fasting Blood Sugar", new ReferenceRange(70, 99),
                                new ReferenceRange(70, 99));
                LabTest rbs = new LabTest("Random Blood Sugar", new ReferenceRange(70, 140),
                                new ReferenceRange(70, 140));
                LabTest totalChol = new LabTest("Total Cholesterol", new ReferenceRange(125, 200),
                                new ReferenceRange(125, 200));
                LabTest hdl = new LabTest("HDL", new ReferenceRange(40, 100), new ReferenceRange(50, 100));
                LabTest ldl = new LabTest("LDL", new ReferenceRange(0, 100), new ReferenceRange(0, 100));
                LabTest triglycerides = new LabTest("Triglycerides", new ReferenceRange(0, 150),
                                new ReferenceRange(0, 150));
                LabTest creatinine = new LabTest("Creatinine", new ReferenceRange(0.7, 1.3),
                                new ReferenceRange(0.6, 1.1));
                LabTest uricAcid = new LabTest("Uric Acid", new ReferenceRange(3.4, 7.0), new ReferenceRange(2.4, 6.0));
                LabTest bun = new LabTest("BUN", new ReferenceRange(7, 20), new ReferenceRange(7, 20));
                LabTest ast = new LabTest("AST / SGOT", new ReferenceRange(10, 40), new ReferenceRange(10, 40));
                LabTest alt = new LabTest("ALT / SGPT", new ReferenceRange(7, 56), new ReferenceRange(7, 56));
                LabTest sodium = new LabTest("Sodium", new ReferenceRange(135, 145), new ReferenceRange(135, 145));
                LabTest potassium = new LabTest("Potassium", new ReferenceRange(3.5, 5.1),
                                new ReferenceRange(3.5, 5.1));
                LabTest chloride = new LabTest("Chloride", new ReferenceRange(98, 107), new ReferenceRange(98, 107));
                LabTest totalCalcium = new LabTest("Total Calcium", new ReferenceRange(8.6, 10.2),
                                new ReferenceRange(8.6, 10.2));
                LabTest ionizedCalcium = new LabTest("Ionized Calcium", new ReferenceRange(1.12, 1.32),
                                new ReferenceRange(1.12, 1.32));

                while (true) {
                        System.out.println("\nSelect laboratory test (0 to finish):");
                        System.out.println("0 - EXIT");
                        System.out.println("1 - FBS");
                        System.out.println("2 - RBS");
                        System.out.println("3 - Total Cholesterol");
                        System.out.println("4 - HDL");
                        System.out.println("5 - LDL");
                        System.out.println("6 - Triglycerides");
                        System.out.println("7 - Creatinine");
                        System.out.println("8 - Uric Acid");
                        System.out.println("9 - BUN");
                        System.out.println("10 - AST / SGOT");
                        System.out.println("11 - ALT / SGPT");
                        System.out.println("12 - Sodium");
                        System.out.println("13 - Potassium");
                        System.out.println("14 - Chloride");
                        System.out.println("15 - Total Calcium");
                        System.out.println("16 - Ionized Calcium");
                        System.out.print("Select your choice: ");
                        int choice = input.nextInt();
                        input.nextLine();

                        if (choice == 0) {
                                break;
                        }

                        LabTest selected = null;

                        if (choice == 1)
                                selected = fbs;
                        else if (choice == 2)
                                selected = rbs;
                        else if (choice == 3)
                                selected = totalChol;
                        else if (choice == 4)
                                selected = hdl;
                        else if (choice == 5)
                                selected = ldl;
                        else if (choice == 6)
                                selected = triglycerides;
                        else if (choice == 7)
                                selected = creatinine;
                        else if (choice == 8)
                                selected = uricAcid;
                        else if (choice == 9)
                                selected = bun;
                        else if (choice == 10)
                                selected = ast;
                        else if (choice == 11)
                                selected = alt;
                        else if (choice == 12)
                                selected = sodium;
                        else if (choice == 13)
                                selected = potassium;
                        else if (choice == 14)
                                selected = chloride;
                        else if (choice == 15)
                                selected = totalCalcium;
                        else if (choice == 16)
                                selected = ionizedCalcium;
                        else
                                System.out.println("Invalid choice, try again.");

                        if (selected != null) {
                                System.out.println(selected.name + " added.");
                                System.out.print("Enter result for " + selected.name + ": ");
                                double value = input.nextDouble();
                                input.nextLine();
                                selected.setResult(value);
                                selected.display(sex);
                        }
                }

                System.out.println("===== END OF LAB REPORT =====");
                input.close();
        }
}
