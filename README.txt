OOP Practical Task: Inheritance, Composition and Aggregation
=============================================================

PART 1: Comparison (Lecture 3)

+-------------------+----------------------------+----------------------------+----------------------------+
| Question          | Inheritance                | Composition                | Aggregation                |
+-------------------+----------------------------+----------------------------+----------------------------+
| Relationship      | is-a                       | owns                       | has-a (uses)               |
| Example           | A Car is a Vehicle         | A Car owns an Engine       | A Car has a Driver         |
| How it's written  | "extends" keyword in the   | The Car creates its own    | The Car is given a Driver  |
| in Java           | class declaration          | Engine in its constructor  | through a method           |
| Who creates the   | The Vehicle part is set up | The Car creates its own    | The Driver is created      |
| part?             | first; Car adds to it      | Engine                     | outside the Car            |
| Can the part      | No. The Car is also a      | No. The Engine is deleted  | Yes. The Driver still      |
| exist without     | Vehicle, so they are one   | along with the Car         | exists after the link is   |
| the other?        | object                     |                            | removed                    |
| How tightly       | Tightly: the subclass      | Tightly: the Car controls  | Loosely: the Car only uses |
| connected?        | depends on the superclass  | how the Engine is made     | the Driver it is given     |
| Can it change     | Yes. Car can replace the   | No. The work is handed to  | No. The work is handed to  |
| behavior?         | start() method from        | the Engine                 | the Driver                 |
|                   | Vehicle                    |                            |                            |
| Reuse             | Gets Vehicle's code        | Reuses the Engine's code   | Reuses the Driver's code,  |
|                   |                            |                            | and many cars can share    |
|                   |                            |                            | one Driver                 |
| Can the link be   | No, it is set when the     | No, it is set when the Car | Yes, it can be changed     |
| changed later?    | class is written           | is created                 | at any time                |
| Keyword hint      | "final" on the class stops | "private final" on the     | "private" without final,   |
|                   | it from being extended     | field keeps the Engine     | so the link can change     |
|                   |                            | fixed                      |                            |
+-------------------+----------------------------+----------------------------+----------------------------+

Summary:
- Inheritance means a subclass is a more specific version of a superclass.
  It gets the superclass's code and can change it.
- Composition means one object is built from parts it owns. The parts are
  created and deleted with it.
- Aggregation means one object has a link to another object that exists on
  its own. The link can be added, removed, or shared.
- The lecture recommends composition and aggregation over inheritance in most
  cases, because they are easier to change later.


PART 2: Code Examples

Files:
- InheritanceDemo.java: Car extends Vehicle, so Car gets Vehicle's brand and
  start() method, and replaces start() with its own version.
- CompositionDemo.java: a Car creates and owns its Engine.
- AggregationDemo.java: a Car is linked to a Driver who is created outside the Car.

How to run (JDK 8 or newer):
  javac InheritanceDemo.java && java InheritanceDemo
  javac CompositionDemo.java && java CompositionDemo
  javac AggregationDemo.java && java AggregationDemo


SUBMISSION
- Git repository: https://github.com/9sweeter/OOP_task
- Part 1 is saved in this README.txt file.
