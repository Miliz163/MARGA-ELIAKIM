public class LabTest {

    String name;
    ReferenceRange maleRange;
    ReferenceRange femaleRange;
    double result;

    public LabTest(String name, ReferenceRange maleRange, ReferenceRange femaleRange) {
        this.name = name;
        this.maleRange = maleRange;
        this.femaleRange = femaleRange;
    }

    public void setResult(double result) {
        this.result = result;
    }

    public void display(String sex) {
        ReferenceRange range = sex.equalsIgnoreCase("M") ? maleRange : femaleRange;

        String status;
        if (result < range.low) {
            status = "LOW";
        } else if (result > range.high) {
            status = "HIGH";
        } else {
            status = "NORMAL";
        }

        System.out.println("Test Name: " + name);
        System.out.println("Result: " + result);
        System.out.println("Reference Range: " + range.low + " - " + range.high);
        System.out.println("Interpretation: " + status);
        System.out.println("----------------------");
    }
}