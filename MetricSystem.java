public class MetricSystem {
    
    /**
     * Converts metric units to other metric units
     * @param value the value to convert
     * @param fromUnit source unit (m, km, cm, mm)
     * @param toUnit target unit (m, km, cm, mm)
     * @return converted value
     */
    public double convertMetric(double value, String fromUnit, String toUnit) {
        double meters = toMeters(value, fromUnit);
        return fromMeters(meters, toUnit);
    }
    
    /**
     * Converts any metric unit to meters
     */
    private double toMeters(double value, String unit) {
        switch (unit.toLowerCase()) {
            case "mm": return value / 1000.0;
            case "cm": return value / 100.0;
            case "m": return value;
            case "km": return value * 1000.0;
            default: throw new IllegalArgumentException("Unsupported metric unit: " + unit);
        }
    }
    
    /**
     * Converts meters to any metric unit
     */
    private double fromMeters(double meters, String unit) {
        switch (unit.toLowerCase()) {
            case "mm": return meters * 1000.0;
            case "cm": return meters * 100.0;
            case "m": return meters;
            case "km": return meters / 1000.0;
            default: throw new IllegalArgumentException("Unsupported metric unit: " + unit);
        }
    }
    
    /**
     * Gets supported metric units
     */
    public String getMetricUnits() {
        return "mm, cm, m, km";
    }
}
