# Simple Math Library

A simple Java library providing basic arithmetic operations.

## Features

- Addition
- Subtraction
- Multiplication
- Division
- Power calculation
- Square root

## Usage

```java
import io.github.vikaspoddar.MathUtils;

public class Example {
    public static void main(String[] args) {
        double sum = MathUtils.add(2.0, 3.0); // 5.0
        double diff = MathUtils.subtract(5.0, 3.0); // 2.0
        double product = MathUtils.multiply(2.0, 3.0); // 6.0
        double quotient = MathUtils.divide(6.0, 3.0); // 2.0
        double power = MathUtils.power(2.0, 3); // 8.0
        double sqrt = MathUtils.sqrt(9.0); // 3.0
    }
}
```

## Installation

Add to your `pom.xml`:

```xml
<dependency>
    <groupId>io.github.vikaspoddar</groupId>
    <artifactId>math</artifactId>
    <version>1.0.0</version>
</dependency>
```

## Building

```bash
mvn clean install
```

## Testing

```bash
mvn test
```

## License

MIT License