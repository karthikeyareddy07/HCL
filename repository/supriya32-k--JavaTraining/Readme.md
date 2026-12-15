1 Basic Java

JDK: Provides tools to develop, compile, and run Java programs.

JRE: Provides the libraries and JVM needed to run Java applications.

JVM: Executes Java bytecode on different operating systems.

Variables and Data Types: Store values using types such as int, double, char, and boolean.

Operators: Perform arithmetic, comparison, logical, and assignment operations.

Conditional Statements: Use if, else, and switch to make decisions.

Loops: Repeat tasks using for, while, and do-while loops.

Arrays: Store multiple values of the same type in a fixed-size structure.

Strings: Represent and manipulate sequences of characters.

Methods: Group reusable code to perform specific tasks.

Constructors: Initialize objects when they are created.

Classes and Objects: Define blueprints and create instances of those blueprints.

Encapsulation: Protects data by controlling access to class members.

Inheritance: Allows a class to reuse and extend another class.

Polymorphism: Allows the same method or interface to have different implementations.

Abstraction: Hides implementation details and exposes essential functionality.

Interfaces: Define contracts that implementing classes follow.

Exception Handling: Handles runtime errors using try, catch, finally, throw, and throws.

Collections: Store and manipulate groups of objects using List, Set, and Map.

2 Modern Java

Lambda Expressions: Provide a concise way to implement functional interfaces.

Functional Interfaces: Contain one abstract method and support lambda expressions.

Predicate: Accepts a value and returns a boolean result.

Consumer: Accepts a value without returning a result.

Supplier: Produces a value without accepting an input.

Function: Accepts a value and transforms it into another value.

Method References: Refer to existing methods using the :: operator.

Streams: Process collections of data using a sequence of operations.

Intermediate Operations: Transform or filter stream elements using methods such as filter and map.

Terminal Operations: Produce a result or complete a stream pipeline using methods such as collect and count.

Optional: Represents a value that may or may not be present.

Generics: Enable reusable, type-safe classes and methods.

Date and Time API: Provides classes for working with dates, times, durations, and time zones.

Runnable: Represents a task that runs without returning a result.

Callable: Represents a task that returns a result and can throw checked exceptions.

Future: Represents the result of an asynchronous computation.

Concurrency: Allows multiple tasks to make progress during overlapping periods.

Parallelism: Executes multiple tasks simultaneously using available processing resources.

CompletableFuture: Supports asynchronous programming and chaining of dependent tasks.

thenApply: Transforms the result of a completed asynchronous task.

thenCompose: Chains dependent asynchronous operations.

thenCombine: Combines the results of two independent asynchronous tasks.

exceptionally: Handles failures in a CompletableFuture pipeline.

join: Waits for a CompletableFuture to complete and returns its result.

3.Java Methods

String Methods

length(): Returns the number of characters in a string.

charAt(): Returns the character at a specified index.

substring(): Extracts a portion of a string.

equals(): Compares the contents of two strings.

toUpperCase(): Converts a string to uppercase.

split(): Splits a string into an array using a delimiter.

Stream Methods

filter(): Selects elements that satisfy a condition.

map(): Transforms each element into another value.

flatMap(): Flattens nested streams into a single stream.

limit(): Restricts the number of elements processed.

skip(): Skips the specified number of elements.

takeWhile(): Takes elements while a condition is true.

dropWhile(): Skips elements while a condition is true.

sorted(): Sorts stream elements.

distinct(): Removes duplicate elements.

forEach(): Performs an action on each element.

collect(): Collects stream elements into a result.

count(): Returns the number of elements.

min(): Finds the minimum element.

max(): Finds the maximum element.

reduce(): Combines elements into a single result.

allMatch(): Checks whether all elements satisfy a condition.

anyMatch(): Checks whether any element satisfies a condition.

noneMatch(): Checks whether no elements satisfy a condition.

findFirst(): Returns the first element as an Optional.

findAny(): Returns any available element as an Optional.

groupingBy(): Groups elements by a common property.

partitioningBy(): Divides elements into true and false groups.

toArray(): Converts stream elements into an array.

Optional Methods

of(): Creates an Optional containing a non-null value.

ofNullable(): Creates an Optional that may contain null.

empty(): Creates an empty Optional.

isPresent(): Checks whether a value is present.

isEmpty(): Checks whether the Optional is empty.

get(): Returns the value or throws an exception if empty.

ifPresent(): Executes an action when a value is present.

ifPresentOrElse(): Executes an action based on whether a value exists.

orElse(): Returns the value or a default value.

orElseGet(): Generates a default value only when empty.

orElseThrow(): Returns the value or throws an exception.

map(): Transforms the contained value.

flatMap(): Transforms the value using an Optional-returning function.

filter(): Keeps the value only if it satisfies a condition.

Date and Time Methods

now(): Returns the current date or time.

of(): Creates a date or time from specified values.

plusDays(): Adds days to a date.

minusDays(): Subtracts days from a date.

getYear(): Returns the year from a date.

getMonth(): Returns the month from a date.

getDayOfMonth(): Returns the day of the month.

format(): Converts a date or time into formatted text.

parse(): Converts formatted text into a date or time.

between(): Calculates the difference between two dates or times.

CompletableFuture Methods

supplyAsync(): Runs an asynchronous task that returns a value.

runAsync(): Runs an asynchronous task without returning a value.

thenApply(): Transforms the result of an asynchronous task.

thenAccept(): Consumes the result without returning a new value.

thenRun(): Executes an action after a task completes.

thenCompose(): Chains dependent asynchronous tasks.

thenCombine(): Combines results from two independent asynchronous tasks.

exceptionally(): Provides a fallback result when a task fails.

join(): Waits for completion and returns the result.

get(): Waits for and retrieves the result.

cancel(): Attempts to cancel the task.

isCancelled(): Checks whether the task was cancelled.

isDone(): Checks whether the task has completed.

Concurrency Methods

run(): Contains the task performed by a Runnable.

call(): Executes a Callable task and returns a result.

submit(): Submits a task to an ExecutorService.

shutdown(): Stops an executor from accepting new tasks.

start(): Starts a new thread.

sleep(): Pauses the current thread for a specified duration.

join(): Waits for a thread to finish.