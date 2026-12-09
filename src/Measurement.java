public class Measurement {
    private static final String[] SI_UNITS = {"s", "m", "kg", "A", "K", "mol", "cd"};
    private static final String[] IMPERIAL_UNITS = {"ft", "lb", "F"};

    private static final double ft2m = 0.3048;
    private static final double lb2kg = 0.4536;

    private String note;
    private double value;
    private String unit;

    public Measurement(String note, double value, String unit) {
        this.note = (note == null) ? "No Notes" : note;
        if (isSI(unit)) {
            this.unit = unit;
            this.value = value;
        } else if (isImperial(unit)) {
            this.unit = convertUnit(unit);
            this.value = convertValue(unit, value);
        }
    }

    public static String convertUnit(String unit) {
        return switch (unit) {
            case "ft" -> SI_UNITS[1];
            case "lb" -> SI_UNITS[2];
            case "F" -> SI_UNITS[4];
            default -> unit;
        };
    }

    public static double convertValue(String unit, double value) {
        return switch (unit) {
            case "ft" -> value * ft2m;
            case "lb" -> value * lb2kg;
            case "F" -> (value - 32) * 5 / 9 + 273.15;
            default -> value;
        };
    }

    public String getNote() {
        return note;
    }

    public double getValue() {
        return value;
    }

    public String getUnit() {
        return unit;
    }

    public boolean isSI(String unit) {
        for (int i = 0; i <= SI_UNITS.length - 1; i++) {
            if (unit.equals(SI_UNITS[i])) {
                return true;
            }
        }
        return false;
    }

    public boolean isImperial(String unit) {
        for (String u : IMPERIAL_UNITS) {
            if (u.equals(unit)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return note + "\t" + value + "\t" + unit;
    }
}
