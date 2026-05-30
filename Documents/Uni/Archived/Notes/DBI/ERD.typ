#import "../utils/utils.typ": *
#import "@preview/fletcher:0.5.8" as fletcher: *
#import fletcher.shapes: diamond, ellipse, triangle


#show: setup.with(
  title: "Database Design",
  subject: "DS301 - Databases I",
  author: "Renz",
)

= ER Diagrams

== Entities <entities>
These are just objects of the real world. Those can be Weak or Normal entities. A table it's named an Entity Set

== Attributes
The entities are described by attributes:

#concept([
  1. *Key attribute*: Are unique for an entity
  2. *Multi attribute*: Those can get a number of options and are not limited to one, for example: One person has 3 different emails (In the relational model (@relational-model) those will have a separate table)
  3. *Derivated attribute*: Attributes that are a result of other attributes (In the relational model (@relational-model), those wont appear as rows of the table)
])

=== When attributtes play different roles
Let's say that we have an entity of employee that has two kind of employees, supervisor and subordinates that have basically the same rows and cannot be one another.

In that case we can arrange them in this way so suboordinates report to supervisor. IN a loop kind of way.

#align(center)[
  #diagram(
    node-stroke: 1pt,
    node((0, 0), [Employees], corner-radius: 2pt),
    edge("-", bend: 15deg, [suboordinate]),
    edge("-", bend: -15deg, [supervisor]),
    node((0, 1), [Reports_to], shape: diamond),
  )
]

== Constrainsts
=== Key Constraints
This is the multiplication constrainst. In this example, the employee can, at it's most manage only one department.

#align(center)[
  #diagram(
    node-stroke: 1pt,
    node((0, 0), [Employees], corner-radius: 2pt),
    edge("-"),
    node((1, 0), [Manages], shape: diamond),
    node((2, 0), [Department], corner-radius: 2pt),
    edge((2, 0), (1, 0), "-|>"),
  )
]

For Ternary Relations the model is similar, in this case, the employee can at most manage only one department in one direction, whereas the Department can be managed by various employees and in various locations.

#align(center)[
  #diagram(
    node-stroke: 1pt,
    node((0, 0), [Employees], corner-radius: 2pt),
    edge("-|>"),
    node((1, 0), [Works in], shape: diamond),
    edge("-"),
    edge((1, 0), (2, 1), "-"),
    node((2, -1), [Department], corner-radius: 2pt),
    node((2, 1), [Locations], corner-radius: 2pt),
  )
]

== Weak Entities
This attributes don't contain a proper key.

#align(center)[
  #diagram(
    node-stroke: 1pt,
    node((0, -0.7), [#underline("code")], shape: ellipse),
    edge("-"),
    node((0, 0), [Employees], corner-radius: 2pt),
    edge("-"),
    node((1, 0), [Has], shape: diamond, extrude: (-2, 0)),
    node((2, 0), [Dependents], extrude: (3, 0), corner-radius: 2pt),
    edge((2, 0), (1, 0), "=|>"),

    node((2, -0.7), [name], shape: ellipse),
    edge((2, -0.7), (2, 0), "-"),
  )
]

When an entity is a weak entity has a relation with a Strong entity the relation in between is called Weak Relation, also the key of the `dependents` takes also the key of Employees (we can have two employees with a dependent of the same name).

#note([
  It must follow:
  - The owner (Strong entity) must participate in a *one to many* relation with the son. In the sense that the father can have multiple sons but the son can only have one father
  - The son has to have a *total participation* in the relation.

  As an important note for myself think about the relational model (@relational-model), and see if the relation between the son of the father makes sense to be a one time thing.
])

== Class Hierarchies <hierarchies>
#align(center)[
  #diagram(
    node-stroke: 1pt,
    node-corner-radius: 2pt,
    node((0, 0), [Employee]),
    edge(),
    node((0, 1), [IsA], shape: triangle),
    edge(),
    edge((0, 1), (-1, 2)),
    node((1, 2), [Hourly]),
    node((-1, 2), [Contracted]),
  )
]

== Notes

=== Entity vs Attribute

Let's say in a relation we want to record, the address of the employees we can record it in an *attribute*, the only reasons where we could prefer to use an entity instead are:

- We need to record more than one address (One employee has 2 active houses)
- We want to subdivide the address (Record department, city, state, ...). Specially when the subdivisions contains each other State $->$ city. If they do not contain each other, then use predetermined types like for example (type of building)

In the other case:

#align(center)[
  #diagram(
    node-stroke: 1pt,
    // Employees Entity and Attributes
    node((-1, 0), [Employees], corner-radius: 2pt),
    node((-1.5, -0.5), [#underline([ssn])], shape: ellipse),
    edge((-1.5, -0.5), (-1, 0), "-"),
    node((-1, -0.7), [name], shape: ellipse),
    edge((-1, -0.7), (-1, 0), "-"),
    node((-0.5, -0.5), [lot], shape: ellipse),
    edge((-0.5, -0.5), (-1, 0), "-"),

    // Relationship and its Attributes
    node((1, 0), [Works_In], shape: diamond),
    edge((-1, 0), (1, 0), "-"),
    node((0.5, -0.5), [from], shape: ellipse),
    edge((0.5, -0.5), (1, 0), "-"),
    node((1.5, -0.5), [to], shape: ellipse),
    edge((1.5, -0.5), (1, 0), "-"),

    // Departments Entity and Attributes
    node((3, 0), [Departments], corner-radius: 2pt),
    edge((1, 0), (3, 0), "-"),
    node((2.5, -0.5), [#underline([did])], shape: ellipse),
    edge((2.5, -0.5), (3, 0), "-"),
    node((3, -0.7), [dname], shape: ellipse),
    edge((3, -0.7), (3, 0), "-"),
    node((3.5, -0.5), [budget], shape: ellipse),
    edge((3.5, -0.5), (3, 0), "-"),
  )
]

We can have this diagram, where the relation has a from and to. But if it were possible for a employee to work 2 times, let's say because a lunch break, the relational model (@relational-model) wont allow it, so in that case we create another entity.

#align(center)[
  #diagram(
    node-stroke: 1pt,
    // Employees Entity and Attributes
    node((-1, 0), [Employees], corner-radius: 2pt),
    node((-1.5, -0.5), [#underline([ssn])], shape: ellipse),
    edge((-1.5, -0.5), (-1, 0), "-"),
    node((-1, -0.7), [name], shape: ellipse),
    edge((-1, -0.7), (-1, 0), "-"),
    node((-0.5, -0.5), [lot], shape: ellipse),
    edge((-0.5, -0.5), (-1, 0), "-"),

    // Relationship and its Attributes
    node((1, 0), [Works_In], shape: diamond),
    edge((-1, 0), (1, 0), "-"),
    node((0.5, 1.5), [from], shape: ellipse),
    edge((0.5, 1.5), (1, 1), "-"),
    node((1.5, 1.5), [to], shape: ellipse),
    edge((1.5, 1.5), (1, 1), "-"),

    // Departments Entity and Attributes
    node((3, 0), [Departments], corner-radius: 2pt),
    edge((1, 0), (3, 0), "-"),
    node((2.5, -0.5), [#underline([did])], shape: ellipse),
    edge((2.5, -0.5), (3, 0), "-"),
    node((3, -0.7), [dname], shape: ellipse),
    edge((3, -0.7), (3, 0), "-"),
    node((3.5, -0.5), [budget], shape: ellipse),
    edge((3.5, -0.5), (3, 0), "-"),

    node((1, 1), [Duration], corner-radius: 2pt),
    edge((1, 0)),
  )
]

=== Entity vs Relation
The problem in this case is that, as we can see each employee can manage more than one department and have a budget for each. But what if we want the total budget (and not for each department) to be the important atributte?

#align(center)[
  #diagram(
    node-stroke: 1pt,
    // Employees Entity and Attributes
    node((-1, 0), [Employees], corner-radius: 2pt),
    node((-1.5, -0.5), [#underline([ssn])], shape: ellipse),
    edge((-1.5, -0.5), (-1, 0), "-"),
    node((-1, -0.7), [name], shape: ellipse),
    edge((-1, -0.7), (-1, 0), "-"),
    node((-0.5, -0.5), [lot], shape: ellipse),
    edge((-0.5, -0.5), (-1, 0), "-"),

    // Relationship and its Attributes
    node((1, 0), [Manages], shape: diamond),
    edge((-1, 0), (1, 0), "-"),
    node((1, -0.7), [budget], shape: ellipse),
    edge((1, -0.7), (1, 0), "-"),

    // Departments Entity and Attributes
    node((3, 0), [Departments], corner-radius: 2pt),
    edge((1, 0), (3, 0), "<|-"),
    node((2.5, -0.5), [#underline([did])], shape: ellipse),
    edge((2.5, -0.5), (3, 0), "-"),
    node((3, -0.7), [dname], shape: ellipse),
    edge((3, -0.7), (3, 0), "-"),
    node((3.5, -0.5), [budget], shape: ellipse),
    edge((3.5, -0.5), (3, 0), "-"),
  )
]

We can then create a sub class using hierarchies (@hierarchies) and move the budget there.

=== Binary vs Ternary Relations
- *Ternary to Binary*: A ternary relation works when the relation of one entity to the other 2 is the same, if that is different we need to create 2 binary relations instead of one ternary.
- *Binary to Ternary*: When a relation by almost definition has to cover all 3 relations. The common example is: Parts, Suppliers, and Departments, and a relationship set Contracts.

  As we can see in graph, a contract needs a department, the part and the supplier to exist.

#align(center)[
  #diagram(
    node-stroke: 1pt,
    node-corner-radius: 2pt,
    node((0, 0), [Contracts], shape: diamond),
    node((0, 1), [Suppliers]),
    edge((0, 0)),
    node((0.7, -1), [Parts]),
    edge((0, 0)),
    node((-0.7, -1), [Departments]),
    edge((0, 0)),
  )
]

If we tried to create a non ternary relation we would then have the problem:

The facts that supplier S can supply part P, that department D needs part P, and that D will buy from S do not necessarily imply that department D indeed buys part P from supplier S!

= Relational Model <relational-model>
Easy
= Relational Algebra
== Selection and Projection Operator
Relational algebra includes operators to select rows from a relation ($sigma$) and to project columns ($pi$)
- $sigma_(<"condition">) (R)$
- $pi_(<"columnas">) (R)$

== Set Operations
For this operations, the relations have to be union-compatible.

Two relation instances are said to be union-compatible if the following conditions hold:
- They have the same number of the fields, and
- Corresponding fields, taken in order from left to right, have the same domains.
=== Union
$R union S$ returns a relation that contains all tuples that occur _either_ relation instace R or S.

The schema of the result is defined to be identical to the schema of R.

=== Set-difference
$R - S$ returns a relation instance containing all tuples that occur in R but not in S.

The schema of the result is defined to be identical to the schema of R.

=== Cross-product
$R times S$ returns a relation instance whose schema contains all the fields of R (in the same order as they appear in R) followed by all the fields of S (in the same order as they appear in S).

The result of $R times S$ contains one tuple  r, s (the concatenation of tuples r and s) for each pair of tuples $r in R, s in S$.

The cross-product opertion is sometimes called Cartesian product. We use the convention that the fields of $R times S$ inherit names from the corresponding fields of R and S.

It is possible for both R and S to contain one or more fields having the same name; this situation creates a naming conflict. The corresponding fields in $R times S$ are unnamed and are referred to solely by position.

== Renaming
The expression $rho_("<previous / new>")$ renames the column _previous_ to _new_

== Division
Is useful for expressing this kind of expressions "_find the names of the people that have buyed in all the stores_"
