
```bash
docker build -t my-java-app .
```

```bash
docker build -t my-java-app -f Dockerfile-multistage .
```

```bash
docker run -p 8080:8080 my-java-app
```

```bash
docker-compose up --build
```

```bash
jdbc:postgresql://postgres:5432/app_db
```