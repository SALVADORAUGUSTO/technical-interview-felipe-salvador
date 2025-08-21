# Tech Interview Workspace


This repository is organized for fast live-coding:

📁 Repository structure

```aiignore
.
├─ README.md
├─ .gitignore
├─ .editorconfig
├─ .github/
│ └─ workflows/
│ └─ maven-ci.yml
├─ java/
│ └─ algo-katas/
│ ├─ pom.xml
│ └─ src/
│ ├─ main/java/app/
│ │ └─ Solution.java
│ ├─ test/java/app/
│ └── SolutionTest.java
├─ sql/
│ ├─ docker-compose.yml
│ ├─ init/
│ │ ├─ 001_schema.sql
│ │ └─ 002_seed.sql
│ └─ exercises/
│ └─ queries.sql
└─ system-design/
└─ template.md
```


- **java/algo-katas** – Maven, Java 21, JUnit 5
- **sql/** – PostgreSQL via Docker Compose with starter schema + seed
- **system-design/** – lightweight template for structured answers


## How to run
- **Java**: `cd java/algo-katas && mvn clean test`
- **SQL**: `cd sql && docker compose up -d` then `psql postgres://postgres:postgres@localhost:5432/interview`
- **System Design**: edit `system-design/template.md`


## Conventions
- Create a branch per exercise: `feat/<number>-<slug>`
- Keep solutions self-contained; add tests first when possible.
- Prefer O(n) / O(log n) over clever but opaque code.