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

The supplied training repository's README lists these 15 areas. Each is represented by an original example below; the source does not assign calendar dates to the foundational topics, so they are grouped in `Core-Java/`.

| Reference topic | HCL example |
| --- | --- |
| JDK/JRE/JVM and runtime information | `Core-Java/JvmEnvironmentReport.java` |
| Primitive types, constants, arrays, operators, and casting | `Core-Java/PrimitiveOperatorLab.java` |
| Conditions, switch, loops, break, and continue | `Core-Java/BranchingAndLoops.java` |
| Classes, constructors, `this`, `super`, and encapsulation | `Core-Java/EncapsulatedAccountDemo.java`, `Core-Java/AppliancePolymorphismDemo.java` |
| Abstract classes, interfaces, overloading, and overriding | `Core-Java/AppliancePolymorphismDemo.java` |
| Checked/unchecked and custom exceptions | `Core-Java/ExceptionHandlingDemo.java` |
| List, Set, Map, Queue, iterator, comparable, and comparator | `Core-Java/CollectionPatternsDemo.java` |
| Generics, bounds, wildcards, and try-with-resources | `Core-Java/GenericsAndAutoCloseable.java` |
| Stack/heap concepts, garbage collection, and `StringBuilder` | `Core-Java/HeapStackAndStringBuilderDemo.java` |
| Inventory mini-project | `Core-Java/StoreInventoryApp.java` |
| Functional interfaces and attendance eligibility | `Core-Java/AttendanceEligibilityReport.java`, `16-11/CartOrderProcessor.java` |
| Streams and collectors | `16-11/EmployeeMain.java`, `17-11/EcommerceOrderAnalytics.java` |
| `Optional` and `java.time` | `19-11/OptionalContactLookup.java`, `18-11/DateBasics.java` |
| Threads, executors, futures, and `CompletableFuture` | `20-11/OrderLifecycle.java`, `25-11/StudentResultsExecutor.java`, `26-11/ParallelOrderBilling.java`, `27-11/OrderCompletionPipeline.java` |
| Modern Java syntax | `Core-Java/ModernJavaSyntax.java` |

`Core-Java/ModernJavaSyntax.java` requires Java 21; the other examples in `Core-Java/` are Java 8 compatible. Assign dates to this work only after confirming the class schedule.

## CRUD-Operations

Database exercises sourced from https://github.com/prudhvikumarmiriyala/hcl.
Each file is a self-contained SQL script that creates sample tables, runs the
relevant DML/DDL statements, and prints results with a final `SELECT`.

| File | CRUD operation | Topic |
| ---- | -------------- | ----- |
| `CRUD-Operations/crud-create-and-insert.sql` | Create | `CREATE TABLE` + single/multiple-row `INSERT` |
| `CRUD-Operations/crud-in-between-like.sql` | Read | `IN`, `NOT IN`, `BETWEEN`, and `LIKE` pattern filters |
| `CRUD-Operations/crud-select-where.sql` | Read | `SELECT` with `WHERE`, `AND`, `OR`, `NOT`, `ORDER BY` |
| `CRUD-Operations/crud-update-and-delete.sql` | Update + Delete | `UPDATE` and `DELETE` with safe `WHERE` clauses |
| `CRUD-Operations/sql-tables-constraints.sql` | Create / Read | RDBMS tables, primary/foreign keys, `CHECK`, `UNIQUE`, `DEFAULT` |
| `CRUD-Operations/sql-table-relationships.sql` | Create / Read | 1:1, 1:N, and M:N table relationships with junction tables |
| `CRUD-Operations/sql-normalization-1nf-2nf-3nf.sql` | Create / Read | Normalization: 1NF → 2NF → 3NF, removing partial/transitive dependencies |
| `CRUD-Operations/food-delivery-sql-practice.sql` | All CRUD | Food delivery app schema with customers, restaurants, orders, payments |

