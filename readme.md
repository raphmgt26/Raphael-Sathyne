# API REST — Gestion d'un Cinéma

API REST développée avec **Spring Boot** et **PostgreSQL** permettant de gérer le catalogue des films d'un cinéma ainsi que la programmation de leurs séances.

## Binôme et répartition
* **Sathyne CAUX** : Gestion de l'entité `Film` (Entity, Repository, DTO, Service, Controller), relation `@OneToMany` et tests Bruno.
* **Raphaël MEGRET** : Gestion de l'entité `Seance` (Entity, Repository, DTO, Service, Controller), relation `@ManyToOne` et tests Bruno.

## Architecture et technologies
* **Backend :** Java, Spring Boot (architecture en couches : `controller`, `service`, `repository`, `dto`, `entity`)
* **Base de données :** PostgreSQL 16 (`base_db`)
* **Conteneurs :** Docker & Docker Compose
* **Tests API :** Bruno (collection disponible dans le dossier `bruno/`)

## Modèle de données
* **Film (`FilmEntity`)** : `id`, `titre`, `realisateur`, `dureeMinutes`, `genre`
* **Séance (`SeanceEntity`)** : `id`, `salle`, `horaire`, `nombrePlaces`, `film_id` (clé étrangère vers `FilmEntity`, relation `@OneToMany` / `@ManyToOne`)

## Lancement du projet

1. Cloner le dépôt et se placer à la racine du projet :
   ```bash
   git clone https://github.com/raphmgt26/Raphael-Sathyne.git
   cd Raphael-Sathyne
   ```
2. Démarrer les services avec Docker :
  ```bash
   docker compose up --build -d
   ```
3. Ports :
* API Spring Boot : [http://localhost:8084](http://localhost:8084)
* PostgreSQL : `localhost:5433` *(connexion via client SQL, pas en HTTP)*
* Adminer : [http://localhost:8081](http://localhost:8081)

## Endpoints de l'API

### Films (`/films`)

| Méthode | Endpoint | Description | Code HTTP |
| :--- | :--- | :--- | :--- |
| `POST` | `/films` | Créer un nouveau film | `201 Created` |
| `GET` | `/films` | Récupérer la liste de tous les films | `200 OK` |
| `GET` | `/films/{id}` | Récupérer un film par son identifiant | `200 OK` |
| `PUT` | `/films/{id}` | Modifier un film existant | `200 OK` |
| `DELETE` | `/films/{id}` | Supprimer un film (et ses séances associées) | `204 No Content` |

**Exemple de body JSON (`POST` / `PUT` `/films`) :**
```json
{
  "titre": "Interstellar",
  "realisateur": "Christopher Nolan",
  "dureeMinutes": 169,
  "genre": "Science-Fiction"
}
```

### Séances (`/seances`)

| Méthode | Endpoint | Description | Code HTTP |
| :--- | :--- | :--- | :--- |
| `POST` | `/seances` | Créer une nouvelle séance liée à un film | `201 Created` |
| `GET` | `/seances` | Récupérer la liste de toutes les séances | `200 OK` |
| `GET` | `/seances/{id}` | Récupérer une séance par son identifiant | `200 OK` |
| `PUT` | `/seances/{id}` | Modifier une séance existante | `200 OK` |
| `DELETE` | `/seances/{id}` | Supprimer une séance | `204 No Content` |

**Exemple de body JSON (`POST` / `PUT` `/seances`) :**
```json
{
  "salle": "Salle 1",
  "horaire": "2026-12-01T20:30:00",
  "nombrePlaces": 150,
  "filmId": 1
}
```

## Tests avec Bruno

La collection complète de tests CRUD est enregistrée dans le dossier `bruno/` à la racine du dépôt : 

1. Ouvrir l'application **Bruno** et cliquer sur **Open Collection**
2. Sélectionner le dossier `bruno/` du projet.
3. Exécuter les requêtes dans l'ordre sur [http://localhost:8084](http://localhost:8084) (créer d'abord un film avec `Create Film` avant d'associer une séance via `filmId`).

## Gestion de projet

Le suivi des tâches est organisé sur un tableau GitHub Projects structuré en trois colonnes (`Backlog`, `In progress`, `Done`) avec répartition des Issues entre les deux membres du binôme.

## Nouveautés du Sprint 2

### 1. Documentation interactive (Swagger / OpenAPI)
L'interface Swagger UI est accessible au démarrage de l'application :
* **Swagger UI :** `http://localhost:8084/swagger-ui/index.html`
* **Spécification OpenAPI (JSON) :** `http://localhost:8084/v3/api-docs`

### 2. Jeu de données initial (`CommandLineRunner`)
Au lancement de l'application, la base de données PostgreSQL est automatiquement initialisée avec :
* Un compte administrateur (`admin@cinema.fr` / `cinema2026`)
* Deux films de démonstration (*Interstellar*, *Inception*) et leurs séances associées.

### 3. Authentification JWT (Spring Security)
Toutes les routes `/films/**` et `/seances/**` sont protégées par un token **Bearer JWT** :
1. Envoyer une requête `POST /auth/login` avec le corps JSON :
   ```json
   {
     "email": "admin@cinema.fr",
     "password": "cinema2026"
   }
   ```
2. Récupérer le champ `accessToken` dans la réponse et l'ajouter dans l'en-tête HTTP `Authorization: Bearer <votre_token>`.

### 4. Intégration d'une API externe (TVMaze)
* Endpoint : `GET /films/externe/{titre}` (authentifié)
* Interroge l'API publique TVMaze ([https://api.tvmaze.com](https://api.tvmaze.com) via `RestClient` pour récupérer les informations détaillées d'une oeuvre (ex : `/films/externe/breaking%20bad`).
