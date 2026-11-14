package dev.satherov.zelqro.supplier;

///
/// Represents a supplier of `boolean` results.
///
@FunctionalInterface
public interface BooleanSupplier {
    
    ///
    /// Returns a `boolean` value.
    ///
    /// @return The `boolean` result.
    ///
    boolean getAsBoolean();
}
