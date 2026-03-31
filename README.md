# Spring Boot Learning Journey

Complete guide to mastering Spring Boot with hands-on projects.

## 📚 Topics & Branches

### 1. **spring-boot-auditing**
JPA Auditing with Hibernate Envers - Track entity changes, revisions, and audit history.

**Topics Covered:**
- @CreatedDate, @LastModifiedDate
- @CreatedBy, @LastModifiedBy
- @EnableJpaAuditing
- Hibernate Envers @Audited
- Audit trail queries
- Revision history tracking

**Key Files:**
- `PostEntity.java` - Entity with audit annotations
- `AuditController.java` - Audit trail endpoints
- `AppConfig.java` - JPA auditing configuration

**Learn More:** Check out the `spring-boot-auditing` branch

---

### 2. **spring-boot-security** (Coming Soon)
Spring Security - Authentication, authorization, and JWT tokens.

**Topics Covered:**
- Spring Security configuration
- User authentication
- JWT tokens
- Role-based access control
- Password encryption

---

### 3. **spring-boot-microservices** (Coming Soon)
Microservices architecture - Service discovery, circuit breakers, API gateway.

---

### 4. **spring-boot-docker** (Coming Soon)
Docker containerization - Build, deploy, and run applications in containers.

---

### 5. **spring-boot-aws-deployment** (Coming Soon)
AWS deployment - EC2, RDS, load balancing, and scaling.

---

## 🚀 Quick Start

### Clone Repository
```bash
git clone https://github.com/ujjawal1971/spring-boot-learning.git
cd spring-boot-learning
```

### Switch to a Topic Branch
```bash
# View all branches
git branch -a

# Switch to a branch
git checkout spring-boot-auditing
```

### Set Up & Run
```bash
# Follow README in each branch for specific setup
cd src/main/resources
# Edit application.properties with your database config

mvn clean install
mvn spring-boot:run
```

## 📋 Prerequisites
- Java 21+
- MySQL 8.0+
- Maven 3.9+
- Git
- IntelliJ IDEA (recommended)

## 🔄 Git Workflow

### View All Branches
```bash
git branch -a
```

### Create New Branch
```bash
git checkout -b spring-boot-security
```

### Switch Between Branches
```bash
git checkout spring-boot-auditing
git checkout spring-boot-security
```

### Merge Branches (if needed)
```bash
git checkout main
git merge spring-boot-auditing
```

## 📚 Learning Path

1. **Start with:** `spring-boot-auditing` - Learn basics of JPA auditing
2. **Then:** `spring-boot-security` - Secure your applications
3. **Next:** `spring-boot-microservices` - Build scalable systems
4. **Finally:** `spring-boot-docker` & `spring-boot-aws-deployment` - Deploy to production

## 🎯 Goals

- ✅ Master Spring Boot fundamentals
- ✅ Understand real-world architecture patterns
- ✅ Build production-ready applications
- ✅ Learn DevOps (Docker, AWS)
- ✅ Prepare for startup interviews

## 📝 Each Branch Contains

- Complete working code
- `README.md` with detailed explanations
- API endpoints documentation
- Database schema
- Configuration files
- Best practices examples

## 🤝 Contributing

Feel free to fork, modify, and create your own branches for learning!

## ⭐ Topics Covered

| Topic | Branch | Status |
|-------|--------|--------|
| JPA Auditing | `spring-boot-auditing` | ✅ Complete |
| Spring Security | `spring-boot-security` | 🔄 In Progress |
| Microservices | `spring-boot-microservices` | 📅 Planned |
| Docker | `spring-boot-docker` | 📅 Planned |
| AWS Deployment | `spring-boot-aws-deployment` | 📅 Planned |

## 📖 Resources

- [Spring Boot Official Docs](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [Hibernate Envers](https://hibernate.org/orm/envers/)
- [Spring Security](https://spring.io/projects/spring-security)

## 👨‍💻 Author
Ujjawal Kumar (ujjawal1971)

## 📄 License
MIT

---

**Happy Learning! 🚀**
