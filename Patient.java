public class Patient {
    String name;
    int age;
    String sex;

    public Patient(String name, int age, String sex) {
        this.name = name;
        this.age = age;
        this.sex = sex;
    }

    public void displayInfo() {
        System.out.println("=====PATIENT INFORMATION=====");

        System.out.println("Patient Name: " + name);
        System.out.println("Age: " + age);
        if (sex.equalsIgnoreCase("M")) {
            System.out.println("Sex: Male");
        } else {
            System.out.println("Sex: Female");
        }
        System.out.println("==============================");
    }
}
