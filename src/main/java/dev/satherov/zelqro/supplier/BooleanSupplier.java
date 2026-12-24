package dev.satherov.zelqro.supplier;

///
/// Represents a supplier of `boolean` results.
///
/// This is also a [java.util.function.BooleanSupplier], so it can be passed wherever the JDK expects one.
///
@FunctionalInterface
public interface BooleanSupplier extends java.util.function.BooleanSupplier {
    
    ///
    /// Returns a `boolean` value.
    ///
    /// @return The `boolean` result.
    ///
    @Override
    boolean getAsBoolean();
}
