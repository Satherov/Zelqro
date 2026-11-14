package dev.satherov.zelqro.supplier;

///
/// Represents a supplier of `byte` results.
///
@FunctionalInterface
public interface ByteSupplier {
    
    ///
    /// Returns a `byte` value.
    ///
    /// @return The `byte` result.
    ///
    byte getAsByte();
}
