#platformBasedDevelopment #events

## Definition
> Is any detectable action that a software can notice

### Key Ideas
- Events are signals -> to the software
- Triggers: Are events that start reactions or processes

## Workflow

| Step | Name                  | What Happens                        | Real Example                 |
| ---- | --------------------- | ----------------------------------- | ---------------------------- |
| 1️   | **Event Occurs**      | Something detectable happens        | User clicks "Submit"         |
| 2️   | **Listener Detects**  | Code is waiting & notices it        | App has a click listener     |
| 3️   | **Handler Activates** | The function tied to the event runs | `onSubmit()` function starts |
| 4️   | **Action Executes**   | The actual work gets done           | Form data is sent to server  |
| 5️   | **Result/Feedback**   | User sees what happened             | "Thank you!" message appears |

## Advantages
### Decoupling of Components
> "*Parts of the app can interact without knowing each other secrets*"

### Scalability
> "*Adds new features without breaking old ones*"

Order placed is an event, later I could add more signals to that event

### Improved Interactivity
> "*The app responds instantly to users*"

It allows immediate response to actions of the user