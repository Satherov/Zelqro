# Zelqro

Just a tiny java library for the stuff I reuse across all my projects.
Mainly shortcuts for ternary operators and other random stuff.

I don't exactly plan on anyone else using this, so...

## Mapping

The currently biggest part of this library are mapping utilities, 
simply because I don't like ugly ternary operators :3

See the mapping package for the different mapping utilities.

## Functions

Base java only provides primitive functions, predicates and suppliers for ints, longs and doubles 
(and a single supplier for booleans), so the missing ones are provided here.

The ones base java does have exist here too, just with a few more methods. 
They extend the java versions, so both work with the mapping utilities and with streams.

## Result

A sealed `Result` that is either `Ok` with a value or `Error` with an error, 
for failures you expect and want to handle without throwing.

```java
Result<Integer, String> result = Result.ok(1);
String text = switch (result) {
    case Result.Ok(Integer value) -> "Got " + value;
    case Result.Error(String error) -> "Failed: " + error;
};
```

`Result.attempt` runs a call that may throw and gives you the exception as the error.

## Utils

- `StringUtils`: basic formatting and case conversion I keep reimplementing, so now also here.
- `SplittingUtils`: splitting strings on delimiters, at case or digit boundaries, or by length.
- `ReflectionUtils`: converting between primitive classes and their wrappers.
