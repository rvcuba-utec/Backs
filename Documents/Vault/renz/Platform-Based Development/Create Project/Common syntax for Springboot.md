
## Commands

| Commands                                                                                            | What do they do?                           |
| --------------------------------------------------------------------------------------------------- | ------------------------------------------ |
| `spring init --dependencies=web,lombok,data-jpa,postgresql --java-version=21 --build=maven project` | Initialize the project                     |
| `./mvnw spring-boot:run`                                                                            | Run the project                            |
| `./mvnw dependency:resolve`                                                                         | Verify all the dependencies                |
| `export $(grep -v '^#' .env \| xargs) && ./mvnw spring-boot:run`                                    | Run the project after creating the .env    |
| `chmod +x mvnw`                                                                                     | if mvnw is not executable                  |
| `pkill -f jdtls && rm -rf ~/.local/share/zed/extensions/work/java/workspace`                        | if ctrl space doesnt work                  |
| `chmod +x runtest`                                                                                  | If I don't have permission to run the test |
| `export JAVA_HOME=$(dirname $(dirname $(readlink -f $(which java))))`                               | Make java run                              |

## Add to the pom.xml

```xml
		<!-- ModelMapper -->
		<dependency>
		    <groupId>org.modelmapper</groupId>
		    <artifactId>modelmapper</artifactId>
		    <version>3.2.1</version>
		</dependency>
		
		<!-- Validation -->
		<dependency>
		    <groupId>org.springframework.boot</groupId>
		    <artifactId>spring-boot-starter-validation</artifactId>
		</dependency>
```

Then run the `./mvnw dependecy:resolve`

## Docker
1. Kill the port/container
2. Create `docker-compose.yml`

```yml
services:
  postgres:
    image: postgres:16-alpine
    container_name: <name>
    environment:
      POSTGRES_DB: <name>
      POSTGRES_USER: postgres
      POSTGRES_PASSWORD: postgres
    ports:
      - "5432:5432"
```

3. Modify `application.properties`

```properties
spring.application.name=<name>
spring.datasource.url=jdbc:postgresql://${DB_HOST}:${DB_PORT}/${DB_NAME}
spring.datasource.username=${DB_USER}
spring.datasource.password=${DB_PASSWORD}
spring.jpa.hibernate.ddl-auto=create-drop
```

4. Modify the .env

```
DB_NAME=<name>
DB_USER=postgres
DB_PASSWORD=postgres
DB_PORT=5432
DB_HOST=localhost
```

| Commands                 | What do they do?        |
| ------------------------ | ----------------------- |
| `docker rm -f <name>`    | Delete the container    |
| `docker compose up -d`   | To create the container |
| `docker ps`              | List of containers      |
| `sudo fuser -k 8080/tcp` | Kill the port           |
