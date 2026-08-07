# Movie API

A full-stack web application for browsing movies, watching trailers, and leaving reviews. Built with a **Spring Boot** REST API backend, a **React** frontend, and **MongoDB Atlas** as the database. 10 movies are pre-seeded into the database via a JSON file.

---

## Overview

Users can browse a movie carousel, click into any film to watch its YouTube trailer, and navigate to a dedicated reviews page where they can read and submit reviews. Each review is saved to MongoDB and linked back to its movie via a document reference.

---

## Live Demo

- **Frontend:** [https://movie-api-n4si.onrender.com](https://movie-api-n4si.onrender.com)
- **Backend API:** [https://movie-api-ejom.onrender.com](https://movie-api-ejom.onrender.com)
  
---

## Tech Stack

### Backend
| Technology | Version | Purpose |
|---|---|---|
| Java | 21 | Language |
| Spring Boot | 4.0.3 | REST API framework |
| Spring Data MongoDB | — | MongoDB integration |
| Lombok | — | Boilerplate reduction |
| Maven | — | Build tool |

### Frontend
| Technology | Version | Purpose |
|---|---|---|
| React | 19 | UI framework |
| React Router DOM | 7 | Client-side routing |
| Axios | 1 | HTTP client |
| React Bootstrap | 2 | UI components & layout |
| react-material-ui-carousel | 3 | Movie carousel |
| React Player | 3 | YouTube trailer playback |
| MUI | 7 | Material UI components |
| Font Awesome | 7 | Icons |

---

## Features

- **Movie Carousel** — browse all 10 pre-seeded movies with backdrop images, poster thumbnails, and titles
- **Trailer Playback** — click the play button on any movie to watch its YouTube trailer in a full-page player
- **Reviews Page** — navigate to a movie's dedicated page to read all existing reviews and submit new ones
- **MongoDB Document References** — reviews are stored in a separate collection and referenced from their movie document
- **Environment-based config** — MongoDB credentials kept out of source code via a `.env` file

---

## Project Structure

```
├── backend/
│   ├── MovieApiApplication.java       # Spring Boot entry point
│   ├── Movie.java                     # MongoDB document (movies collection)
│   ├── Review.java                    # MongoDB document (reviews collection)
│   ├── MovieRepository.java           # Repository — find by imdbId
│   ├── ReviewRepository.java          # Repository — insert reviews
│   ├── MovieService.java              # Business logic for movies
│   ├── ReviewService.java             # Creates review + pushes ref to movie
│   ├── MovieController.java           # GET /api/v1/movies endpoints
│   ├── ReviewController.java          # POST /api/v1/reviews endpoint
│   ├── MongoConfig.java               # MongoDB client configuration
│   ├── .env                           # Local secrets (gitignored)
│   └── .env.example                   # Template for required env vars
│
└── frontend/
    ├── App.js                         # Root component, routing, state & API calls
    ├── api/axiosConfig.js             # Axios base URL config
    ├── components/
    │   ├── header/Header.js           # Top navigation bar
    │   ├── hero/Hero.js               # Movie carousel with play & review buttons
    │   ├── home/Home.js               # Home page wrapper
    │   ├── trailer/Trailer.js         # Full-page YouTube trailer player
    │   ├── reviews/Reviews.js         # Reviews list + review form
    │   ├── reviewForm/ReviewForm.js   # Controlled review input form
    │   ├── notFound/NotFound.js       # 404 fallback page
    │   └── Layout.js                  # Shared page layout with Outlet
    └── index.js                       # React entry point
```

---

## Getting Started

### Prerequisites

- Java 25+
- Maven 3.9+
- Node.js 18+
- A [MongoDB Atlas](https://www.mongodb.com/cloud/atlas) account (free tier works)

---

### 1. MongoDB Atlas Setup

1. Create a free cluster on [MongoDB Atlas](https://www.mongodb.com/cloud/atlas)
2. Create a database (e.g. `moviedb`)
3. Create a database user with read/write permissions
4. Whitelist your IP address under **Network Access**
5. Import the 10 movies JSON file into a collection named `movies`:

```bash
mongoimport --uri "mongodb+srv://<user>:<password>@<cluster>.mongodb.net/moviedb" \
  --collection movies --file movies.json --jsonArray
```

---

### 2. Backend Setup

Create a `.env` file in the `backend/` directory based on the provided template:

```
MONGO_DATABASE=moviedb
MONGO_USERNAME=your_username
MONGO_PASSWORD=your_password
MONGO_CLUSTER=your-cluster.mongodb.net
FRONTEND_URL=http://localhost:3000
```

Then run the backend:

```bash
cd backend
./mvnw spring-boot:run
```

The API will be available at `http://localhost:8080`.

---

### 3. Frontend Setup

```bash
cd frontend
npm install --legacy-peer-deps
npm start
```

The app will be available at `http://localhost:3000`.

> The frontend is pre-configured to call `http://localhost:8080` via `axiosConfig.js`.

---

## API Reference

Base URL: `http://localhost:8080`

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/api/v1/movies` | Fetch all movies |
| `GET` | `/api/v1/movies/{imdbId}` | Fetch a single movie by IMDb ID |
| `POST` | `/api/v1/reviews` | Submit a review for a movie |

### POST /api/v1/reviews — Request Body

```json
{
  "reviewBody": "An absolute masterpiece.",
  "imdbId": "tt1234567"
}
```

### Example Movie Response

```json
{
  "id": "64a1f...",
  "imdbId": "tt1234567",
  "title": "Inception",
  "releaseDate": "2010-07-16",
  "trailerLink": "https://www.youtube.com/watch?v=YoHD9XEInc0",
  "poster": "https://...",
  "genres": ["Action", "Sci-Fi"],
  "backdrops": ["https://..."],
  "reviewIds": [
    { "objectId": "64b2c...", "body": "An absolute masterpiece." }
  ]
}
```

---

## Data Models

**Movie** — stored in the `movies` collection

| Field | Type | Description |
|-------|------|-------------|
| `id` | `ObjectId` | MongoDB auto-generated ID |
| `imdbId` | `String` | IMDb identifier |
| `title` | `String` | Movie title |
| `releaseDate` | `String` | Release date |
| `trailerLink` | `String` | Full YouTube trailer URL |
| `poster` | `String` | Poster image URL |
| `genres` | `List<String>` | Genre tags |
| `backdrops` | `List<String>` | Backdrop image URLs |
| `reviewIds` | `List<Review>` | Document references to reviews |

**Review** — stored in the `reviews` collection

| Field | Type | Description |
|-------|------|-------------|
| `objectId` | `String` | MongoDB auto-generated ID |
| `body` | `String` | Review text content |

---

## Environment Variables

Never commit your `.env` file. Use `.env.example` as a reference:

```
MONGO_DATABASE=
MONGO_PASSWORD=
MONGO_CLUSTER=
```
