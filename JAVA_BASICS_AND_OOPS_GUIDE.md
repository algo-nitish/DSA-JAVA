# Java Basics and OOPS Guide

This short guide helps you quickly revise core Java basics and OOPS concepts.

## Java Basics

- Data types: byte, short, int, long, float, double, char, boolean
- Control flow: if/else, switch, for, while, do-while
- Methods: define reusable logic with parameters and return types
- Arrays: fixed-size collections of same-type values
- Strings: immutable text objects with rich utility methods

## OOPS Concepts

1. Class and Object

- Class is a blueprint, object is an instance of a class.

2. Encapsulation

- Wrap data and behavior together.
- Use private fields with public getters/setters.

3. Inheritance

- Child class reuses fields and methods from parent class.
- Promotes code reuse.

4. Polymorphism

- Same method name, different behavior.
- Achieved using method overloading and overriding.

5. Abstraction

- Hide implementation details, show only essential features.
- Achieved using abstract classes and interfaces.

## Quick Example

```java
class Animal {
    void sound() {
        System.out.println("Some sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Bark");
    }
}

public class Main {
    public static void main(String[] args) {
        Animal a = new Dog(); // polymorphism
        a.sound();
    }
}
```

## Revision Checklist

- I can explain all 5 OOPS pillars with examples.
- I can differentiate overloading vs overriding.
- I can write a class with encapsulated fields.
- I can use inheritance and method overriding in one program.
