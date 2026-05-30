#database #relationalAlgebral 

# Union
## Definition
> It combines all the rows from two different tables into a new table.

It uses the symbol union ($union$).
Based on set theory so **duplicates are deleted**. 
### Syntax
"_Give me all the rows from table $R_1$ plus all the rows from table $R_2$_"
$$
R_1 union R_2
$$
### Requirements
Both tables have to have the same exact columns with the same names.

---

# Intersection
## Definition
> Gives only the rows repeated in both tables.

It uses the symbol union ($inter$).
Based on set theory so **duplicates are deleted**. 
### Syntax
_"Give me only the rows that exist in table $R_1$ AND in table $R_2$."_
$$
R_1 inter R_2
$$
### Requirements
Both tables have to have the same exact columns with the same names.

---

# Difference
## Definition
> Gives all the rows of the first table that are not in the second table.

It uses the symbol union ($inter$).
Based on set theory so **duplicates are deleted**. 
### Syntax
*"Give me rows in $R_1$ that are NOT in $R_2$."*
$$
R_1 - R_2
$$
### Requirements
Both tables have to have the same exact columns with the same names.

---

# Cross Product
## Definition
> Takes every single row of the first table and pairs it with all the rows of the second table.

It uses the symbol union ($times$). 
If the ${} R_2$ has $m$ rows and $R_2$ has $n$ rows, then $R_1 times R_2$ will have $m times n$ rows
### Syntax
_"Pair each row in $R_1$ with each row in $R_2$"_
$$
R_1 times R_2
$$
