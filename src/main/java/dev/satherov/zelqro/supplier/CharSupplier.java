package dev.satherov.zelqro.supplier;

///
/// Represents a supplier of `char` results.
///
@FunctionalInterface
public interface CharSupplier {
    
    ///
    /// Returns a `char` value.
    ///
    /// @return The `char` result.
    ///
    char getAsChar();
}
