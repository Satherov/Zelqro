package dev.satherov.zelqro.predicate;

///
/// Represents a predicate of one `double` argument.
///
/// This is also a [java.util.function.DoublePredicate], so it can be passed wherever the JDK expects one.
///
@FunctionalInterface
public interface DoublePredicate extends java.util.function.DoublePredicate {
    
    ///
    /// Evaluates this predicate on the given value.
    ///
    /// @param value The predicate argument.
    ///
    /// @return `true` if the value matches this predicate, `false` otherwise.
    ///
    @Override
    boolean test(double value);
    
    ///
    /// Returns a composed predicate that represents a short-circuiting logical AND of this predicate and the `other` predicate.
    ///
    /// @param other The predicate to combine with this one.
    ///
    /// @return A composed predicate that matches only if both this predicate and the `other` predicate match.
    ///
    @Override
    default DoublePredicate and(java.util.function.DoublePredicate other) {
        return value -> this.test(value) && other.test(value);
    }
    
    ///
    /// Returns a composed predicate that represents a short-circuiting logical OR of this predicate and the `other` predicate.
    ///
    /// @param other The predicate to combine with this one.
    ///
    /// @return A composed predicate that matches if either this predicate or the `other` predicate matches.
    ///
    @Override
    default DoublePredicate or(java.util.function.DoublePredicate other) {
        return value -> this.test(value) || other.test(value);
    }
    
    ///
    /// @return A predicate that matches exactly if this predicate does not.
    ///
    @Override
    default DoublePredicate negate() {
        return value -> !this.test(value);
    }
}
