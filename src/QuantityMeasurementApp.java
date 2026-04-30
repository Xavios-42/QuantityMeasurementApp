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

        public QuantityLength add(QuantityLength other) {
            if (other == null || other.unit == null) {
                throw new IllegalArgumentException("Invalid operand");
            }
            double thisBase = this.unit.toBase(this.value);
            double otherBase = other.unit.toBase(other.value);
            double sumBase = thisBase + otherBase;
            double sumInTargetUnit = this.unit.fromBase(sumBase);
            return new QuantityLength(sumInTargetUnit, this.unit);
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

    public static void main(String[] args) {
        QuantityLength q1 = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength q2 = new QuantityLength(12.0, LengthUnit.INCH);
        System.out.println("1 ft + 12 in = " + q1.add(q2));

        QuantityLength q3 = new QuantityLength(12.0, LengthUnit.INCH);
        QuantityLength q4 = new QuantityLength(1.0, LengthUnit.FEET);
        System.out.println("12 in + 1 ft = " + q3.add(q4));

        QuantityLength q5 = new QuantityLength(1.0, LengthUnit.YARD);
        QuantityLength q6 = new QuantityLength(3.0, LengthUnit.FEET);
        System.out.println("1 yd + 3 ft = " + q5.add(q6));

        QuantityLength q7 = new QuantityLength(2.54, LengthUnit.CENTIMETER);
        QuantityLength q8 = new QuantityLength(1.0, LengthUnit.INCH);
        System.out.println("2.54 cm + 1 in = " + q7.add(q8));

        QuantityLength q9 = new QuantityLength(5.0, LengthUnit.FEET);
        QuantityLength q10 = new QuantityLength(0.0, LengthUnit.INCH);
        System.out.println("5 ft + 0 in = " + q9.add(q10));

        QuantityLength q11 = new QuantityLength(5.0, LengthUnit.FEET);
        QuantityLength q12 = new QuantityLength(-2.0, LengthUnit.FEET);
        System.out.println("5 ft + (-2 ft) = " + q11.add(q12));
    }
}
