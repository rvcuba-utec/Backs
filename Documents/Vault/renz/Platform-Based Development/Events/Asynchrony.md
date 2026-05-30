#platformBasedDevelopment #testing 

## Definition
> *Start a task but don't wait for it to finish before moving on*

| Situation         | Synchronous (Blocking)              | Asynchronous (Non-Blocking)                         |
| ----------------- | ----------------------------------- | --------------------------------------------------- |
| Loading a profile | App freezes until data arrives      | App shows skeleton screen, loads data in background |
| Uploading a file  | Can't click anything until done     | Keep using app while upload progresses              |
| Searching         | Wait for results before typing more | Type ahead, results update as you go                |

## Advantages
### Scalability
> *"Handle more users without slowing down."*

- Synchronous = Only 1 cashier open → Long lines, frustrated customers
- Asynchronous = Many cashiers + self-checkout → More customers served at once

### Reduced wait times
> "*Users don't stare at frozen screens*"

### Handling Long-Running Operations
> "*Do heavy work in the background without blocking the user.*"

## Use Cases
- Loading Content in Web/Mobile apps
- Video/Music Streaming
- Sending emails with large attachments
- Online Payment Processing