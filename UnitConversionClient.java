public class UnitConversionClient {
    
    public static void main(String[] args) {
        // Create the adaptee (existing system)
        MetricSystem metricSystem = new MetricSystem();
        
        // Create the adapter
        UnitConverter converter = new UnitConverterAdapter(metricSystem);
        
        // Demonstrate conversions
        demonstrateConversions(converter);
    }
    
    /**
     * Demonstrates various unit conversions
     */
    private static void demonstrateConversions(UnitConverter converter) {
        System.out.println("=== Unit Conversion Demo ===");
        System.out.println("Supported units: " + converter.getSupportedUnits());
        System.out.println();
        
        // Convert imperial to metric
        System.out.println("Imperial to Metric Conversions:");
        convertAndDisplay(converter, 12.0, "in", "to metric");
        convertAndDisplay(converter, 5.0, "ft", "to metric");
        convertAndDisplay(converter, 1.0, "mi", "to metric");
        
        System.out.println();
        
        // Convert metric to imperial
        System.out.println("Metric to Imperial Conversions:");
        convertAndDisplay(converter, 100.0, "cm", "to imperial");
        convertAndDisplay(converter, 1.0, "km", "to imperial");
        convertAndDisplay(converter, 2.5, "m", "to imperial");
    }
    
    /**
     * Helper method to perform and display conversions
     */
    private static void convertAndDisplay(UnitConverter converter, double value, String unit, String direction) {
        try {
            double result;
            String resultUnit;
            
            if (direction.equals("to metric")) {
                result = converter.convertToMetric(value, unit);
                resultUnit = "meters";
            } else {
                result = converter.convertToImperial(value, unit);
                resultUnit = "inches";
            }
            
            System.out.printf("%.2f %s = %.4f %s%n", value, unit, result, resultUnit);
        } catch (IllegalArgumentException e) {
            System.out.printf("Error converting %.2f %s: %s%n", value, unit, e.getMessage());
        }
    }
}
