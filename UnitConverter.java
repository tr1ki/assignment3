public interface UnitConverter {
    double convertToMetric(double value, String unit);
    double convertToImperial(double value, String unit);
    String getSupportedUnits();
}
