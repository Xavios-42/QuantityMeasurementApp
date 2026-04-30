public class QuantityMeasurementApp {
    public enum Unit {
        FEET, INCH
    }

    public static class Quantity {
        private final double value;
        private final Unit unit;

        public Quantity(double value, Unit unit) {
            this.value = value;
            this.unit = unit;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Quantity other = (Quantity) obj;
            return this.unit == other.unit && Double.compare(this.value, other.value) == 0;
        }
    }

    public static boolean checkEquality(double v1, Unit u1, double v2, Unit u2) {
        Quantity q1 = new Quantity(v1, u1);
        Quantity q2 = new Quantity(v2, u2);
        return q1.equals(q2);
    }

    public static void main(String[] args) {
        System.out.println("Feet equality (1.0 vs 1.0): " + checkEquality(1.0, Unit.FEET, 1.0, Unit.FEET));
        System.out.println("Feet equality (1.0 vs 2.0): " + checkEquality(1.0, Unit.FEET, 2.0, Unit.FEET));
        System.out.println("Inches equality (1.0 vs 1.0): " + checkEquality(1.0, Unit.INCH, 1.0, Unit.INCH));
        System.out.println("Inches equality (1.0 vs 2.0): " + checkEquality(1.0, Unit.INCH, 2.0, Unit.INCH));
        System.out.println("Feet vs Inches (1.0 ft vs 1.0 in): " + checkEquality(1.0, Unit.FEET, 1.0, Unit.INCH));
    }
}