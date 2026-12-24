package dev.satherov.zelqro.supplier;

///
/// Represents a supplier of `int` results.
///
/// This is also a [java.util.function.IntSupplier], so it can be passed wherever the JDK expects one.
///
@FunctionalInterface
public interface IntSupplier extends java.util.function.IntSupplier {
    
    ///
    /// Returns an `int` value.
    ///
    /// @return The `int` result.
    ///
    @Override
    int getAsInt();
}
