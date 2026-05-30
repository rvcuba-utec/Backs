#platformBasedDevelopment #testing 

> Techniques to replace real dependencies with controlled "fake ones" so the code remains isolated and predictable

## Stubbing
> *Fake the answer*

### Definition
It just creates responses to some methods ignoring the real logic

### Example
If you are testing a dependency that uses info of another one that contacts the database, you can just make that second dependency always return true.

> Instead of hitting the real database you *stub it*

## Mocking
> *Spy the behavior*

You create a fake object that records everything that happens to it. SO you can know what methods that object call, if it really called it, etc.