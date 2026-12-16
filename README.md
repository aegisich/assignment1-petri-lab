# Petri Lab

## Program description

This program simulates microbes in a Petri dish. The microbes can eat, lose energy, divide and die. The program runs for 8 ticks and shows what happens to the microbes. It also removes dead microbes and shows the final results.

## How to run

Java 17 or newer is needed. I used Java 21 and IntelliJ IDEA.

```
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

## Screenshots

Main program:

![Main](docs/screenshots/main1.png)

![Final results](docs/screenshots/main2.png)

Tests (17 passed, 0 failed):

![Tests](docs/screenshots/tests.png)

## Explanation

There is no setter for species because it should not change. Energy changes when a microbe eats, lives or divides. Generation is set when a new microbe is created. These values should not be changed directly from outside the class.

The before variable saves the number of microbes at the start of a tick. The count can increase during division. Even if new microbes cannot divide yet, they should only take part in the next tick.

One mistake was that the constructor was outside the Microbe class. I fixed it by moving the constructor inside the class.

## AI usage

ChatGPT was used to explain Java concepts and help write the code and find the bugs. I ran Main and PetriTests in IntelliJ IDEA.

