package dev.satherov.zelqro.supplier;

///
/// Represents a supplier of `long` results.
///
/// This is also a [java.util.function.LongSupplier], so it can be passed wherever the JDK expects one.
///
@FunctionalInterface
public interface LongSupplier extends java.util.function.LongSupplier {
    
    ///
    /// Returns a `long` value.
    ///
    /// @return The `long` result.
    ///
    @Override
    long getAsLong();
}
