package dev.satherov.zelqro.supplier;

///
/// Represents a supplier of `long` results.
///
@FunctionalInterface
public interface LongSupplier {
    
    ///
    /// Returns a `long` value.
    ///
    /// @return The `long` result.
    ///
    long getAsLong();
}
