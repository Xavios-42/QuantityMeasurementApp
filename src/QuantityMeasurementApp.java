public class QuantityMeasurementApp {
    public enum LengthUnit {
        FEET(12.0),
        INCH(1.0),
        YARD(36.0),
        CENTIMETER(0.393701);

        private final double toInches;

        LengthUnit(double toInches) {
            this.toInches = toInches;
        }

        public double toBase(double value) {
            return value * toInches;
        }
    }

    public static class QuantityLength {
        private final double value;
        private final LengthUnit unit;

        public QuantityLength(double value, LengthUnit unit) {
            this.value = value;
            this.unit = unit;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            QuantityLength other = (QuantityLength) obj;
            double thisInches = this.unit.toBase(this.value);
            double otherInches = other.unit.toBase(other.value);
            return Double.compare(thisInches, otherInches) == 0;
        }
    }

    public static boolean checkEquality(double v1, LengthUnit u1, double v2, LengthUnit u2) {
        QuantityLength q1 = new QuantityLength(v1, u1);
        QuantityLength q2 = new QuantityLength(v2, u2);
        return q1.equals(q2);
    }

    public static void main(String[] args) {
        System.out.println("1 yard vs 3 feet: " + checkEquality(1.0, LengthUnit.YARD, 3.0, LengthUnit.FEET));
        System.out.println("1 yard vs 36 inches: " + checkEquality(1.0, LengthUnit.YARD, 36.0, LengthUnit.INCH));
        System.out.println("2 yards vs 2 yards: " + checkEquality(2.0, LengthUnit.YARD, 2.0, LengthUnit.YARD));
        System.out.println("2 cm vs 2 cm: " + checkEquality(2.0, LengthUnit.CENTIMETER, 2.0, LengthUnit.CENTIMETER));
        System.out.println("1 cm vs 0.393701 inches: " + checkEquality(1.0, LengthUnit.CENTIMETER, 0.393701, LengthUnit.INCH));
        System.out.println("1 cm vs 1 foot: " + checkEquality(1.0, LengthUnit.CENTIMETER, 1.0, LengthUnit.FEET));
    }
}
