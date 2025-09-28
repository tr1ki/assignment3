public class UnitConverterAdapter implements UnitConverter {
    private MetricSystem metricSystem;
    
    public UnitConverterAdapter(MetricSystem metricSystem) {
        this.metricSystem = metricSystem;
    }
    
    /**
     * Converts imperial units to metric units
     * @param value the value to convert
     * @param unit imperial unit (in, ft, yd, mi)
     * @return converted value in meters
     */
    @Override
    public double convertToMetric(double value, String unit) {
        double meters = imperialToMeters(value, unit);
        return meters;
    }
    
    /**
     * Converts metric units to imperial units
     * @param value the value to convert
     * @param unit metric unit (mm, cm, m, km)
     * @return converted value in inches
     */
    @Override
    public double convertToImperial(double value, String unit) {
        double meters = metricSystem.convertMetric(value, unit, "m");
        return metersToInches(meters);
    }
    
    /**
     * Converts imperial units to meters
     */
    private double imperialToMeters(double value, String unit) {
        switch (unit.toLowerCase()) {
            case "in": return value * 0.0254;  // inches to meters
            case "ft": return value * 0.3048;  // feet to meters
            case "yd": return value * 0.9144;  // yards to meters
            case "mi": return value * 1609.344; // miles to meters
            default: throw new IllegalArgumentException("Unsupported imperial unit: " + unit);
        }
    }
    
    /**
     * Converts meters to inches
     */
    private double metersToInches(double meters) {
        return meters / 0.0254;
    }
    
    /**
     * Gets all supported units (both metric and imperial)
     */
    @Override
    public String getSupportedUnits() {
        return "Metric: " + metricSystem.getMetricUnits() + 
               " | Imperial: in, ft, yd, mi";
    }
}
