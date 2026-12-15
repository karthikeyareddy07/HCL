# HCL Java coursework

Exercises are grouped by submission date. Compile and run one exercise at a time from the repository root; the date folders contain independent Java programs.

| Date | Topics |
| --- | --- |
| 16-11 | Calculator, employee streams, array consumers, functional-interface order processing |
| 17-11 | E-commerce streams (`EcommerceOrderAnalytics`), lambda operations, shopping-cart pricing |
| 18-11 | Employee streams and Java date/time |
| 19-11 | Thread sleep (`ThreadSleepDemo`) and optional contact lookup |
| 20-11 | Coordinating order-processing threads |
| 25-11 | Executor service, futures, and student results |
| 26-11 | Asynchronous order billing |
| 27-11 | Asynchronous order completion |

## Audited topic coverage

The supplied training repository's README lists these 15 areas. Each is represented by an original example below; the source does not assign calendar dates to the foundational topics, so they remain in `undated/`.

| Reference topic | HCL example |
| --- | --- |
| JDK/JRE/JVM and runtime information | `undated/JvmEnvironmentReport.java` |
| Primitive types, constants, arrays, operators, and casting | `undated/PrimitiveOperatorLab.java` |
| Conditions, switch, loops, break, and continue | `undated/BranchingAndLoops.java` |
| Classes, constructors, `this`, `super`, and encapsulation | `undated/EncapsulatedAccountDemo.java`, `undated/AppliancePolymorphismDemo.java` |
| Abstract classes, interfaces, overloading, and overriding | `undated/AppliancePolymorphismDemo.java` |
| Checked/unchecked and custom exceptions | `undated/ExceptionHandlingDemo.java` |
| List, Set, Map, Queue, iterator, comparable, and comparator | `undated/CollectionPatternsDemo.java` |
| Generics, bounds, wildcards, and try-with-resources | `undated/GenericsAndAutoCloseable.java` |
| Stack/heap concepts, garbage collection, and `StringBuilder` | `undated/HeapStackAndStringBuilderDemo.java` |
| Inventory mini-project | `undated/StoreInventoryApp.java` |
| Functional interfaces and attendance eligibility | `undated/AttendanceEligibilityReport.java`, `16-11/CartOrderProcessor.java` |
| Streams and collectors | `16-11/EmployeeMain.java`, `17-11/ecommerce.java` |
| `Optional` and `java.time` | `19-11/OptionalContactLookup.java`, `18-11/DateBasics.java` |
| Threads, executors, futures, and `CompletableFuture` | `20-11/OrderLifecycle.java`, `25-11/StudentResultsExecutor.java`, `26-11/ParallelOrderBilling.java`, `27-11/OrderCompletionPipeline.java` |
| Modern Java syntax | `undated/ModernJavaSyntax.java` |

`ModernJavaSyntax.java` requires Java 21; the other undated examples are Java 8 compatible. Keep undated work separate until its class dates are confirmed.

The `repository/` folder is an attributed reference archive. Its source inventory and duplicate/exclusion reports are in `repository/SOURCES.csv`, `repository/DUPLICATES.csv`, and `repository/OMITTED.csv`. Referenced code is not original coursework; preserve its attribution and check redistribution permissions.
