public class ReferenceRange {

    double low;
    double high;

    public ReferenceRange(double low, double high) {
        this.low = low;
        this.high = high;
    }

    public String interpret(double value) {
        if (value < low)
            return "LOW";
        if (value > high)
            return "HIGH";
        return "NORMAL";
    }

    public String getRange() {
        return low + "-" + high;
    }
}
