package dev.satherov.zelqro.supplier;

///
/// Represents a supplier of `int` results.
///
@FunctionalInterface
public interface IntSupplier {
    
    ///
    /// Returns an `int` value.
    ///
    /// @return The `int` result.
    ///
    int getAsInt();
}
