OOP Practical Task: Inheritance, Composition and Aggregation
=============================================================

PART 1: Comparison of Inheritance, Composition and Aggregation (Lecture 3)

+----------------------+-----------------------------+-----------------------------+-----------------------------+
| Criterion            | Inheritance                 | Composition                 | Aggregation                 |
+----------------------+-----------------------------+-----------------------------+-----------------------------+
| Relationship type    | is-a                        | owns / is-part-of           | has-a / uses                |
| Example              | Car is a Vehicle            | Car owns an Engine          | Car has a Driver            |
| Java mechanism       | "extends" keyword           | Field of the other class,   | Field of the other class,   |
|                      |                             | created inside the owner    | passed in from outside      |
|                      |                             | (new Engine() in Car)       | (setDriver(driver))         |
| Lifetime             | Subclass is part of the     | Part cannot exist without   | Both objects live           |
|                      | superclass hierarchy        | the whole; destroyed with   | independently; the part     |
|                      |                             | the owner                   | survives the owner          |
| Coupling             | Strong (subclass depends on | Strong (owner controls      | Weak (owner only uses the   |
|                      | superclass internals)       | the part's creation)        | object it is given)         |
| Overriding behavior  | Yes, subclass can override  | No; behavior is delegated   | No; behavior is delegated   |
|                      | superclass methods          | to the contained object     | to the referenced object    |
| Code reuse           | Reuse by inheriting         | Reuse by delegation         | Reuse by delegation, and   |
|                      | members                     |                             | the same object can be     |
|                      |                             |                             | shared by many owners       |
| Flexibility          | Fixed at compile time       | Fixed once the owner is     | High; the reference can be  |
|                      |                             | constructed                 | changed at any time         |
| Modifier hint        | Use "final" on the class    | Use "private final" for the | Use "private" (not final)   |
|                      | to prevent extension        | part field                  | for the reference           |
+----------------------+-----------------------------+-----------------------------+-----------------------------+

Summary:
- Inheritance models a specialization ("is-a") and gives the subclass the
  superclass behavior, with the option to override it.
- Composition is a strong "whole-part" relationship: the owner creates and
  controls its parts, and the parts do not outlive it.
- Aggregation is a weak "has-a" relationship: the owner only references
  objects created elsewhere, and those objects survive on their own.
- Aggregation and composition are generally preferred over inheritance for
  code reuse ("favor composition over inheritance"), because they create
  less coupling and are easier to change.


PART 2: Code Examples

Files:
- InheritanceDemo.java  - Vehicle (superclass) and Car (subclass) using extends
- CompositionDemo.java  - Car owns its Engine; the Engine is created inside Car
- AggregationDemo.java  - Car has a Driver; the Driver is created outside and shared

How to compile and run (any JDK 8+):
  javac InheritanceDemo.java && java InheritanceDemo
  javac CompositionDemo.java && java CompositionDemo
  javac AggregationDemo.java && java AggregationDemo


SUBMISSION
- Git repository link: <paste your repository URL here>
- Part 1 of the task is saved in this README.txt file.
