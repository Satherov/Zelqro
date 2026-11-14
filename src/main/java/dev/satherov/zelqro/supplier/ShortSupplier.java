package dev.satherov.zelqro.supplier;

///
/// Represents a supplier of `short` results.
///
@FunctionalInterface
public interface ShortSupplier {
    
    ///
    /// Returns a `short` value.
    ///
    /// @return The `short` result.
    ///
    short getAsShort();
}
