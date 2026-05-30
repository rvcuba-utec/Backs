
## Exercises (1)
| Relation   | Attributes        |
| ---------- | ----------------- |
| Student    | id, name, major   |
| Course     | id, name, credits |
| Enrollment | S.id, C.id, grade |
1. Names of the Data Science Students
$$
{a."name" \/ space a in "Student" and a."major" = "Data Science"}
$$
2. Name of student and name of the course he is enrolled
$$
{a."name", b."name" \/ \ space a in "Student" and b in "Major" and c in "Enrollment" and \ c.S.id = a.id and c.C.id and b.id}
$$
3. Name of the students that have a grade of more than 11
$$
{s."name" \/ "Student"(s) and exists c("Enrollement"(e) and e.id = s.id and e."grade" > 11} 
$$
4. Names of students enrolled to DB
$$
{s."name" \/ \ space s in "Student" and exists m exists c ("Enrollement"(e) and "Course"(c) and e.S.id = s.id and e.C.id and c.id \ and c."name" = "Databases")}
$$
5. Names of the students who approved all the courses
$$
{s."name" \/ "Student"(s) and forall e ("Enrollment"(e) and e.S.id = s.id and e."grade" > 11)}
$$
