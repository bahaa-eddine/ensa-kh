# Réalisation TP 1 — Student Manager

Première API REST avec Spring Boot : gestion d'une liste d'étudiants gardée en mémoire, sans base de données.

- **Cours :** [Séance 1](<../Cours/Spring Boot Séance 1 première API sans base de données.pdf>)
- **Énoncé :** [TP Séance 1](../TPs/TP_Seance1_Spring_Boot.pdf)

## ▶️ Lancer le projet

Prérequis : **JDK 17** ou plus récent. Maven n'est pas nécessaire, le projet contient le Maven Wrapper.

```bash
# Linux / macOS
./mvnw spring-boot:run

# Windows
mvnw.cmd spring-boot:run
```

L'application démarre sur <http://localhost:8080>.

## 🔗 Endpoints

| Méthode | URL | Description |
| --- | --- | --- |
| `GET` | `/api/hello` | Message de bienvenue |
| `GET` | `/api/bonjour?nom=Ali` | Exemple avec `@RequestParam` |
| `GET` | `/api/hello/{nom}` | Exemple avec `@PathVariable` et un service |
| `GET` | `/api/students` | Lister les étudiants |
| `GET` | `/api/students/{id}` | Obtenir un étudiant par son id |
| `POST` | `/api/students` | Ajouter un étudiant |
| `DELETE` | `/api/students/{id}` | Supprimer un étudiant |

Exemple d'ajout :

```bash
curl -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{"nom":"Alami","prenom":"Sara","email":"sara.alami@example.com","filiere":"GI","moyenne":15.5}'
```

## 🧩 Structure

```text
src/main/java/ma/ensa/student_manager/
├── StudentManagerApplication.java   # Point d'entrée
├── controller/                      # HelloController, StudentController
├── service/                         # GreetingService
└── model/                           # Student
```

## 📌 Notions abordées

- `@RestController`, `@RequestMapping`, `@GetMapping`, `@PostMapping`, `@DeleteMapping`
- `@RequestParam`, `@PathVariable`, `@RequestBody`
- Injection de dépendances par constructeur
- Conversion automatique en JSON

---

[⬅ Retour au module](../README.md)
