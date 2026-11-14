package dev.satherov.zelqro.supplier;

///
/// Represents a supplier of `double` results.
///
@FunctionalInterface
public interface DoubleSupplier {
    
    ///
    /// Returns a `double` value.
    ///
    /// @return The `double` result.
    ///
    double getAsDouble();
}
