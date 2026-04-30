enum WeightUnit {
    KILOGRAM(1.0),
    GRAM(0.001),
    POUND(0.453592);

    private final double factor;

    WeightUnit(double factor) {
        this.factor = factor;
    }

    double getConversionFactor() {
        return factor;
    }

    double convertToBaseUnit(double value) {
        return value * factor;
    }

    double convertFromBaseUnit(double baseValue) {
        return baseValue / factor;
    }
}

final class QuantityWeight {
    private final double value;
    private final WeightUnit unit;
    private static final double EPSILON = 1e-6;

    QuantityWeight(double value, WeightUnit unit) {
        if (unit == null || !Double.isFinite(value)) {
            throw new IllegalArgumentException();
        }
        this.value = value;
        this.unit = unit;
    }

    public double getValue() {
        return value;
    }

    public WeightUnit getUnit() {
        return unit;
    }

    public QuantityWeight convertTo(WeightUnit targetUnit) {
        if (targetUnit == null) {
            throw new IllegalArgumentException();
        }
        double base = unit.convertToBaseUnit(value);
        double converted = targetUnit.convertFromBaseUnit(base);
        return new QuantityWeight(converted, targetUnit);
    }

    public static QuantityWeight add(QuantityWeight a, QuantityWeight b) {
        if (a == null || b == null) {
            throw new IllegalArgumentException();
        }
        return add(a, b, a.unit);
    }

    public static QuantityWeight add(QuantityWeight a, QuantityWeight b, WeightUnit targetUnit) {
        if (a == null || b == null || targetUnit == null) {
            throw new IllegalArgumentException();
        }
        if (!Double.isFinite(a.value) || !Double.isFinite(b.value)) {
            throw new IllegalArgumentException();
        }
        double baseSum = a.unit.convertToBaseUnit(a.value) + b.unit.convertToBaseUnit(b.value);
        double result = targetUnit.convertFromBaseUnit(baseSum);
        return new QuantityWeight(result, targetUnit);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        QuantityWeight other = (QuantityWeight) o;
        double base1 = unit.convertToBaseUnit(value);
        double base2 = other.unit.convertToBaseUnit(other.value);
        return Math.abs(base1 - base2) < EPSILON;
    }

    @Override
    public int hashCode() {
        long bits = Double.doubleToLongBits(unit.convertToBaseUnit(value));
        return (int) (bits ^ (bits >>> 32));
    }

    @Override
    public String toString() {
        return "Quantity(" + value + ", " + unit + ")";
    }
}

public class QuantityMeasurementApp {
    public static void main(String[] args) {
        System.out.println(new QuantityWeight(1.0, WeightUnit.KILOGRAM).equals(new QuantityWeight(1000.0, WeightUnit.GRAM)));
        System.out.println(new QuantityWeight(2.0, WeightUnit.POUND).convertTo(WeightUnit.KILOGRAM));
        System.out.println(QuantityWeight.add(new QuantityWeight(1.0, WeightUnit.KILOGRAM), new QuantityWeight(1000.0, WeightUnit.GRAM)));
        System.out.println(QuantityWeight.add(new QuantityWeight(1.0, WeightUnit.KILOGRAM), new QuantityWeight(1000.0, WeightUnit.GRAM), WeightUnit.GRAM));
        System.out.println(new QuantityWeight(500.0, WeightUnit.GRAM).equals(new QuantityWeight(0.5, WeightUnit.KILOGRAM)));
        System.out.println(QuantityWeight.add(new QuantityWeight(2.0, WeightUnit.KILOGRAM), new QuantityWeight(4.0, WeightUnit.POUND), WeightUnit.KILOGRAM));
    }
}
