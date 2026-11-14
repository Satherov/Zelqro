package dev.satherov.zelqro.supplier;

///
/// Represents a supplier of `float` results.
///
@FunctionalInterface
public interface FloatSupplier {
    
    ///
    /// Returns a `float` value.
    ///
    /// @return The `float` result.
    ///
    float getAsFloat();
}
