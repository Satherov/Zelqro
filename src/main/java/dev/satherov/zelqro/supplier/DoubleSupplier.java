package dev.satherov.zelqro.supplier;

///
/// Represents a supplier of `double` results.
///
/// This is also a [java.util.function.DoubleSupplier], so it can be passed wherever the JDK expects one.
///
@FunctionalInterface
public interface DoubleSupplier extends java.util.function.DoubleSupplier {
    
    ///
    /// Returns a `double` value.
    ///
    /// @return The `double` result.
    ///
    @Override
    double getAsDouble();
}
