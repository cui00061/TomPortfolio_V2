# Tom Cui — Portfolio V2

Personal portfolio website built with Vue 3 and Spring Boot, deployed on AWS EC2.

**Live:** [tomcui.com](https://tomcui.com)

---

## Tech Stack

| Layer | Technology |
|---|---|
| Frontend | Vue 3, Vue Router 4, Axios, Vite 7, Tailwind CSS 4 |
| Backend | Spring Boot 3.4.4, Spring Data JPA, Spring Security |
| Database | MySQL / MariaDB |
| Auth | JWT (JJWT 0.12.6) |
| AI | Anthropic Claude via Spring AI 1.0.0 |
| Deployment | AWS EC2 (Amazon Linux 2023), Nginx, systemd |

---

## Features

- **Project showcase** — project cards with a tabbed detail modal (Overview, What I Built, Tech Used, What I Learned, Additional Info)
- **Admin panel** — JWT-protected dashboard at `/admin` for creating, editing, and deleting projects with multi-image upload
- **AI chat widget** — Claude-powered assistant embedded in the portfolio
- **Photo gallery** — lightbox gallery
- **Skills & Education** — animated skill cards and education timeline
- **Responsive design** — dark monospace aesthetic, mobile-friendly

---

## Project Structure

```
portfolio-v2/
├── front-end/          # Vue 3 + Vite
│   └── src/
│       ├── components/ # Reusable components (ProjectCase, ProjectDetailModal, …)
│       ├── sections/   # Page sections (Hero, Projects, Gallery, Contact, …)
│       ├── views/      # Route views (Portfolio, Admin, Login)
│       └── composables/
└── back-end/           # Spring Boot
    └── src/main/java/com/tomcui/portfolioV2/
        ├── controller/ # REST controllers
        ├── service/    # Business logic
        ├── model/      # JPA entities
        ├── dto/        # Data transfer objects
        └── config/     # Security, CORS, JWT
```

---

## Local Development

### Prerequisites
- Node.js 18+
- Java 21
- MySQL 8+ running locally with a `portfolio_v2` database

### Backend

1. Copy the credentials template:
   ```bash
   cp back-end/src/main/resources/application-local.properties.example \
      back-end/src/main/resources/application-local.properties
   ```
   Fill in your MySQL password, admin credentials, and JWT secret.

2. Run:
   ```bash
   cd back-end
   mvn spring-boot:run -Dspring-boot.run.profiles=local
   ```
   The API starts on `http://localhost:8080`.

### Frontend

```bash
cd front-end
npm install
npm run dev
```
The dev server starts on `http://localhost:5173` and proxies `/api` and `/uploads` to the backend.

---

## Deployment (EC2)

1. **Build**
   ```bash
   # Frontend
   cd front-end && npm run build      # → front-end/dist/

   # Backend
   cd back-end && mvn clean package -DskipTests  # → back-end/target/app.jar
   ```

2. **Upload to EC2**
   ```bash
   scp -r front-end/dist/  ec2-user@<EIP>:/opt/portfolio/dist/
   scp back-end/target/portfolioV2-0.0.1-SNAPSHOT.jar ec2-user@<EIP>:/opt/portfolio/app.jar
   scp back-end/src/main/resources/application-prod.properties ec2-user@<EIP>:/opt/portfolio/
   ```

3. **Restart backend**
   ```bash
   sudo systemctl restart portfolio
   ```

### EC2 Configuration

- **Nginx** — reverse proxy at `/api/` → Spring Boot (`:8080`), static files from `/opt/portfolio/dist/`, uploaded images from `/opt/portfolio/uploads/`
- **systemd** — `portfolio.service` keeps the Spring Boot JAR running and restarts it on failure
- **Cloudflare** — DNS + SSL (Flexible mode)

---

## Environment Variables

Sensitive configuration is kept out of version control. Two property files are required (neither is committed):

| File | Used for |
|---|---|
| `application-local.properties` | Local development |
| `application-prod.properties` | EC2 production |

Both files configure: datasource URL/credentials, admin username/password, `upload.dir`, JWT secret, and Anthropic API key.
