A module has its own dependencies, it could have
- Inside the model layer, there are 2 classes, the repository and ..
- It appears to be better to have dependency injection than having dependencies
- `@Configuration` allows configuration, via methods `@Bean`, in case of not putting `@COnfiguration` i wont be able to put configurations (beans)
- `@Entity` means is being mapped to a database, if i dont put `@Table` the name by default of the database it would be the name of the class
- In the ID attributtes i can add `@Id` to make it act as the primary key, `@GeneratedVale(strategy = Generation.Type.IDENTITY)` generates the ID and the teacher said of a secuential manner (1, 2, 3, ..).
- If i want to add characteristics to the column of the database add `@Column`, for example `@COlumn(nullabe = false)` to dont accept null values
- I could eliminate the get and setters with lombok (class 1)
- `@Data` combinates lomnok while making it an Entity
- `@Autowired` means that im injecting dependencies
- El `@Service` indicates that is a service and its needed for the controller to know who to comunicate with
- `RequqestMapping` specifies the route of the localhost:8080
- 

## Gemini
- **`@Data` (Optional Alternative)**: You could also just use `@Data`, which combines `@Getter`, `@Setter`, `@ToString`, `@EqualsAndHashCode`, and `@RequiredArgsConstructor` into one. However, in JPA, many developers prefer explicit `@Getter` and `@Setter` to avoid performance issues with `hashCode` and `equals` in lazy-loaded relationships.