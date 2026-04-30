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

        public double fromBase(double baseValue) {
            return baseValue / toInches;
        }
    }

    public static class QuantityLength {
        private final double value;
        private final LengthUnit unit;

        public QuantityLength(double value, LengthUnit unit) {
            if (unit == null || !Double.isFinite(value)) {
                throw new IllegalArgumentException("Invalid value or unit");
            }
            this.value = value;
            this.unit = unit;
        }

        public QuantityLength convertTo(LengthUnit targetUnit) {
            if (targetUnit == null) {
                throw new IllegalArgumentException("Target unit cannot be null");
            }
            double baseValue = unit.toBase(value);
            double converted = targetUnit.fromBase(baseValue);
            return new QuantityLength(converted, targetUnit);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            QuantityLength other = (QuantityLength) obj;
            double thisBase = this.unit.toBase(this.value);
            double otherBase = other.unit.toBase(other.value);
            return Double.compare(thisBase, otherBase) == 0;
        }

        @Override
        public String toString() {
            return value + " " + unit.name();
        }
    }

    public static double convert(double value, LengthUnit source, LengthUnit target) {
        if (source == null || target == null || !Double.isFinite(value)) {
            throw new IllegalArgumentException("Invalid input");
        }
        double baseValue = source.toBase(value);
        return target.fromBase(baseValue);
    }

    public static void main(String[] args) {
        System.out.println("1 ft to inches: " + convert(1.0, LengthUnit.FEET, LengthUnit.INCH));
        System.out.println("3 yards to feet: " + convert(3.0, LengthUnit.YARD, LengthUnit.FEET));
        System.out.println("36 inches to yards: " + convert(36.0, LengthUnit.INCH, LengthUnit.YARD));
        System.out.println("1 cm to inches: " + convert(1.0, LengthUnit.CENTIMETER, LengthUnit.INCH));
        System.out.println("0 ft to inches: " + convert(0.0, LengthUnit.FEET, LengthUnit.INCH));

        QuantityLength q1 = new QuantityLength(1.0, LengthUnit.YARD);
        QuantityLength q2 = q1.convertTo(LengthUnit.FEET);
        System.out.println("1 yard converted to feet: " + q2);
    }
}
