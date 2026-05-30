
## What is Docker?

- **Container** — a lightweight, isolated process that packages your app + its dependencies. Runs the same everywhere.
- **Image** — a read-only blueprint to create containers. Like a class in OOP. Pulled from Docker Hub or built with a Dockerfile.
- **Volume** — persistent storage that survives container restarts. Without it, data is lost when the container stops.
- **Docker Compose** — runs multi-container apps with a single `docker-compose.yml`.

```
Dockerfile → Image → Container → Volume (data)
```

## Core Commands

### Basic
```bash
docker info                        # check Docker is running
docker pull postgres:16            # pull an image
docker ps                          # running containers
docker ps -a                       # all containers
docker images                      # downloaded images
docker logs                  # view logs
docker logs -f               # follow logs live
```

### Container lifecycle

```bash
docker run -d --name myapp -p 8080:80 nginx   # detached with port
docker run -it ubuntu bash                     # interactive shell
docker stop 
docker start 
docker restart 
docker exec -it  bash                   # shell into running container
docker rm -f                            # force remove
```

### Images & Dockerfile

```bash
docker build -t myapp:latest .     # build from Dockerfile
docker tag myapp:latest myapp:v1.0
docker push username/myapp:latest
docker image prune -a              # remove unused images
```

```dockerfile
FROM node:20-alpine
WORKDIR /app
COPY package*.json ./
RUN npm install
COPY . .
EXPOSE 3000
CMD ["node", "index.js"]
```

### Volumes

```bash
docker volume create pgdata
docker volume ls
docker volume inspect pgdata
docker volume rm pgdata
docker volume prune
```

---

## Postgres in Docker

```bash
docker run -d \
  --name postgres \
  -e POSTGRES_PASSWORD=postgres \
  -e POSTGRES_USER=postgres \
  -e POSTGRES_DB=mydb \
  -p 5432:5432 \
  -v pgdata:/var/lib/postgresql/data \
  postgres:16
```

```bash
docker exec -it postgres psql -U postgres     # open psql shell
docker exec -it postgres pg_isready           # health check
docker stop postgres
docker start postgres
docker rm -f postgres                         # remove container, keep data
docker rm -f postgres && docker volume rm pgdata  # remove everything
```

### Inside psql

```sql
\l          -- list databases
\c mydb     -- connect to database
\dt         -- list tables
\d table    -- describe table
\q          -- quit
```

---

## Docker Compose

```yaml
services:
  db:
    image: postgres:16
    environment:
      POSTGRES_USER: postgres
      POSTGRES_PASSWORD: postgres
      POSTGRES_DB: mydb
    ports:
      - "5432:5432"
    volumes:
      - pgdata:/var/lib/postgresql/data

  app:
    build: .
    ports:
      - "3000:3000"
    depends_on:
      - db
    environment:
      DATABASE_URL: postgres://postgres:postgres@db:5432/mydb

volumes:
  pgdata:
```

```bash
docker compose up -d           # start all
docker compose down            # stop all
docker compose down -v         # stop + wipe volumes
docker compose logs -f         # live logs
docker compose up -d --build   # rebuild and start
docker compose exec db psql -U postgres
```

---

## Common Flags

```
-d          detached (background)
-it         interactive + TTY
--name      name the container
-p 8080:80  host:container port
-v vol:/path  mount volume
-e KEY=VAL  environment variable
--rm        auto-remove when stopped
```

---

## Nuclear Options

```bash
docker container prune         # remove stopped containers
docker image prune -a          # remove unused images
docker volume prune            # remove unused volumes
docker system prune -a --volumes  # remove EVERYTHING unused
```
````

That's everything you need. Next step whenever you're ready — setting up Postgres and connecting DBeaver to it!