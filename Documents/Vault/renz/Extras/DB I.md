# Concepts
## Database
- Organized collection of related data
- Represents some aspect of the real world
- Stored electronically in a computer system.

## Database management system (DBMS)
- Software that lies between the the programs and the stored data, is responsible for:
	- Creating a database
	- Managing a database
	- Data manipulation

## Application/program
- Access the database via queries

## Stored Database
- Physical disk that stores the data

## Meta-Data
- Like the .info() in pandas is just the names of rows, cols, the relations between them, data types, constraints, etc.
- The meta-data tells the DBMS how the data is structured before even checking the stored database

The combination of both results in a **Database System**
![[Pasted image 20260323172538.png]]


# Isolation between Programs and Data

## Problem
Traditionally, the meta-data was in each program, so when adding for example a column to a table in my database, every program will fail since the meta-data will vary
## Isolation
The meta-data is treated differently so each program consults the file so they can know how the data is structured
## Abstraction
The programs and users don't need to be given huge complexity in order to work, so there are gin different levels of complexity
- External: Viewer and apps (Interact via queries)
- Conceptual: Whole schema
- Internal: Physical database

# W