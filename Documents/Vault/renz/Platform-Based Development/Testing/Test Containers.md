#platformBasedDevelopment #testing 

## Definition

>Uses docker to create temporary **real** environments for tests (usually integration tests)

Like for example when you want to test a person's ability to drive instead of in a real road you put them in a disposable test track

### Characteristics
- Isolated environment: Creates an instance of PostgreSQL before the tests
- Consistent configuration: Same database version, setting, etc., for every developer
- Realistic Integration Tests: The code talks to a real database
- CI/CD friendly: Integration with GitHub actions

### What problems does it solve?
- The "*But it works on my machine*"
- The database pollution -> Solved because of a Isolated environment
