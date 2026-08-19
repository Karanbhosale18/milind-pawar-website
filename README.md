# Milind Pawar — Official Website

<p align="center">
  <strong>Official website and digital presence of Milind Pawar</strong>
</p>

<p align="center">
  <a href="https://www.milindpawar.in">🌐 Live Website</a>
  ·
  <a href="https://github.com/Karanbhosale18/milind-pawar-website">💻 Source Code</a>
</p>

---

## 📌 Overview

This repository contains the source code for the official website of **Milind Pawar**, an architectural consultant and the Chairman & Managing Director of **Pawar Consultancy Services Pvt. Ltd.**

The website serves as a professional digital presence showcasing Milind Pawar's background, architectural work, professional positions, vision, community contributions, gallery, contact information, and an online registration/application system.

🌐 **Live Website:** https://www.milindpawar.in

The project combines a responsive frontend with backend services supporting form submissions and registration-related functionality.

---

## ✨ Features

### 🌐 Public Website

* Responsive and mobile-friendly design
* Professional hero section
* About / profile section
* Vision & Contributions section
* Professional positions timeline
* Image gallery
* Contact / Get Involved form
* Registration section
* Footer with contact information
* Smooth section-based navigation
* Scroll animations using AOS
* Google Translate integration
* English, Hindi and Marathi language options

### 📝 Registration System

The website also contains a dedicated registration workflow under:

```text
website-final/megacity_president/
```

The registration system is designed to collect application information and communicate with backend services.

The repository contains backend infrastructure for handling application data, uploaded files, database persistence and Excel-related processing.

### ⚙️ Backend Capabilities

Depending on the backend module being used, the repository contains support for:

* REST APIs
* Form submission handling
* CORS
* File uploads
* MySQL database connectivity
* Spring Boot REST services
* JPA / Hibernate persistence
* Email integration
* Excel file generation/processing using Apache POI

---

## 🏗️ Project Architecture

At a high level, the repository is structured as follows:

```text
milind-pawar-website/
│
├── .idea/
│
└── milind-pawar-fullstack/
    │
    ├── .vscode/
    │
    ├── website-final/
    │   ├── assets/
    │   │   ├── css/
    │   │   ├── images/
    │   │   └── js/
    │   │
    │   ├── megacity_president/
    │   │   └── registration / application pages
    │   │
    │   ├── index.html
    │   ├── package.json
    │   └── package-lock.json
    │
    ├── backend-final/
    │   ├── appliedforms/
    │   │   ├── src/
    │   │   ├── excel/
    │   │   ├── uploads/
    │   │   ├── pom.xml
    │   │   └── mvnw
    │   │
    │   ├── package.json
    │   └── package-lock.json
    │
    └── README.md
```

---

## 🖥️ Frontend

The main public website is implemented using standard web technologies:

* **HTML5**
* **CSS3**
* **JavaScript**
* **AOS (Animate On Scroll)**
* **Google Translate**

The primary entry point is:

```text
milind-pawar-fullstack/
└── website-final/
    └── index.html
```

The homepage contains the following major sections:

```text
Home
│
├── About
├── Vision & Contributions
├── Positions Held
├── Gallery
├── Contact / Get Involved
└── Registration
```

---

## 🎨 Website Sections

### Home

The hero section introduces Milind Pawar and highlights his professional role.

### About

The About section presents professional information including architectural consulting experience, company information, specialization and project experience.

### Vision & Contributions

The website highlights three major areas:

* Architecture & Planning
* Redevelopment Awareness
* Community Development

### Positions Held

The website presents professional positions including:

* Chairman & Managing Director — Pawar Consultancy Services Pvt. Ltd.
* Empanelled Architect — MHADA
* Empanelled Architect — CIDCO
* Empanelled Architect — Navi Mumbai Municipal Corporation

### Gallery

The gallery displays selected images using assets stored inside:

```text
website-final/assets/images/
```

### Contact

The Get Involved section provides a form for visitors to submit:

* Name
* Email
* Mobile number
* Message

### Registration

A separate registration page is available through:

```text
website-final/megacity_president/
```

---

## 🔧 Technology Stack

### Frontend

| Technology       | Purpose                             |
| ---------------- | ----------------------------------- |
| HTML5            | Website structure                   |
| CSS3             | Styling and responsive layout       |
| JavaScript       | Interactivity and API communication |
| AOS              | Scroll-based animations             |
| Google Translate | Language switching                  |

### Node.js Backend

The repository contains a Node.js backend module using:

| Package     | Purpose                     |
| ----------- | --------------------------- |
| Express     | HTTP server / REST APIs     |
| CORS        | Cross-origin requests       |
| Multer      | File uploads                |
| MySQL2      | MySQL database connectivity |
| Body Parser | Request body parsing        |

### Spring Boot Backend

The `appliedforms` module uses:

| Technology        | Purpose                         |
| ----------------- | ------------------------------- |
| Java 17           | Backend runtime                 |
| Spring Boot 3.5.x | Application framework           |
| Spring Web        | REST APIs                       |
| Spring Data JPA   | Database persistence            |
| MySQL Connector/J | MySQL connectivity              |
| Spring Mail       | Email functionality             |
| Apache POI        | Excel processing                |
| Lombok            | Java boilerplate reduction      |
| Maven             | Build and dependency management |

---

## 📂 Important Directories

### `website-final`

Contains the public-facing website.

```text
website-final/
├── assets/
│   ├── css/
│   ├── images/
│   └── js/
├── megacity_president/
├── index.html
├── package.json
└── package-lock.json
```

### `backend-final`

Contains backend-related services.

```text
backend-final/
├── appliedforms/
├── package.json
└── package-lock.json
```

### `appliedforms`

Spring Boot application responsible for application/form-related backend functionality.

```text
appliedforms/
├── src/
├── excel/
├── uploads/
├── pom.xml
├── mvnw
└── mvnw.cmd
```

---

## 🚀 Getting Started

### Prerequisites

Depending on which part of the application you want to run, install:

* Git
* Node.js
* npm
* Java 17+
* Maven or Maven Wrapper
* MySQL

---

## 1. Clone the Repository

```bash
git clone https://github.com/Karanbhosale18/milind-pawar-website.git
```

Then enter the project:

```bash
cd milind-pawar-website
```

---

## 2. Run the Website Locally

Navigate to the frontend:

```bash
cd milind-pawar-fullstack/website-final
```

Because the main website is built using static HTML/CSS/JavaScript, it can be served using any static web server.

For example, with VS Code Live Server:

1. Open the project in VS Code.
2. Open `website-final/index.html`.
3. Start Live Server.
4. Open the generated local URL.

You can also use another static server of your choice.

---

## 3. Install Frontend Dependencies

If JavaScript dependencies are required:

```bash
cd milind-pawar-fullstack/website-final
npm install
```

The frontend package currently declares Express, CORS and Multer dependencies.

---

## 4. Run the Spring Boot Backend

Navigate to:

```bash
cd milind-pawar-fullstack/backend-final/appliedforms
```

Using the Maven Wrapper on Linux/macOS:

```bash
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

Or, if Maven is installed globally:

```bash
mvn spring-boot:run
```

The application is configured for Java 17 and Spring Boot 3.5.x.

---

## 🗄️ Database Configuration

The backend uses **MySQL**.

Create a MySQL database and configure the application's database connection properties according to your local environment.

Do **not** commit credentials to Git.

Recommended approach:

```text
Database credentials
        ↓
Environment variables / external configuration
        ↓
Spring Boot application
        ↓
MySQL
```

Example environment variables:

```env
DB_HOST=localhost
DB_PORT=3306
DB_NAME=your_database
DB_USERNAME=your_username
DB_PASSWORD=your_password
```

Use the variable names expected by your application's configuration.

---

## 📡 API Integration

The frontend communicates with backend APIs for dynamic form submission.

The contact form currently contains a development endpoint similar to:

```text
http://localhost:3000/api/contact
```

Before deploying a production build, this should point to the deployed backend API instead of localhost.

For example:

```javascript
const API_BASE_URL = "https://api.example.com";
```

Then:

```javascript
fetch(`${API_BASE_URL}/api/contact`, {
    method: "POST",
    headers: {
        "Content-Type": "application/json"
    },
    body: JSON.stringify(data)
});
```

> **Important:** The current source code contains a localhost API URL, so production deployments should verify and update the endpoint configuration.

---

## 🌍 Deployment

The public website is available at:

**https://www.milindpawar.in**

The architecture can be deployed as separate services:

```text
                 ┌──────────────────────┐
                 │   milindpawar.in     │
                 │      Frontend        │
                 └──────────┬───────────┘
                            │
                            │ HTTPS / API
                            ▼
                 ┌──────────────────────┐
                 │      Backend         │
                 │ Node / Spring Boot   │
                 └──────────┬───────────┘
                            │
             ┌──────────────┴──────────────┐
             ▼                             ▼
      ┌──────────────┐              ┌──────────────┐
      │    MySQL     │              │ File Storage │
      │   Database   │              │   /uploads   │
      └──────────────┘              └──────────────┘
```

For production deployment, ensure:

* HTTPS is enabled.
* CORS allows only trusted frontend origins.
* Database credentials are stored securely.
* Uploaded files are protected.
* API URLs are environment-specific.
* Production secrets are never committed to Git.
* Debug/development endpoints are removed or disabled.

---

## 🔐 Security Considerations

Because this project handles user-submitted information and potentially uploaded files, production deployments should pay particular attention to security.

### Recommended improvements

* Move database credentials to environment variables.
* Never commit passwords, API keys or SMTP credentials.
* Restrict CORS to the production domain.
* Validate uploaded file types and sizes.
* Generate safe filenames for uploads.
* Prevent executable files from being uploaded.
* Add server-side validation to every form field.
* Add rate limiting to public form endpoints.
* Protect administrative/application data endpoints.
* Avoid exposing uploaded files directly without authorization.
* Use HTTPS everywhere.
* Add authentication/authorization for private application data.
* Avoid exposing sensitive application records through public GET endpoints.

---

## ⚠️ Current Repository Notes

The repository currently contains multiple backend implementations/modules.

The nested project documentation describes a MongoDB/Express architecture, while the current `backend-final/package.json` declares MySQL-related dependencies and the `appliedforms` module is a Spring Boot application using JPA and MySQL.

For maintainability, the recommended next step is to document the **actual production architecture** separately from older/experimental backend implementations.

A cleaner future structure could be:

```text
milind-pawar-website/
│
├── frontend/
│
├── backend/
│
├── database/
│
├── docs/
│
├── README.md
└── .gitignore
```

---

## 🧪 Testing

The current frontend/backend packages do not contain a comprehensive automated testing setup.

Before production releases, consider adding:

### Frontend

* Form validation tests
* Navigation tests
* Responsive UI testing
* Browser compatibility testing
* Accessibility checks

### Backend

* API unit tests
* Integration tests
* Database tests
* File-upload validation tests
* Authentication/authorization tests
* Error-handling tests

### Production QA

Test at minimum:

```text
✓ Desktop
✓ Tablet
✓ Mobile
✓ Chrome
✓ Firefox
✓ Safari
✓ Edge
✓ Contact form
✓ Registration form
✓ File uploads
✓ Language switching
✓ API connectivity
✓ Database persistence
```

---

## 📈 Recommended Improvements

The project already provides a solid foundation, but the following improvements would make it more maintainable and production-ready.

### 1. Environment-based API configuration

Replace hard-coded API URLs such as:

```text
http://localhost:3000
```

with environment-specific configuration.

### 2. Consolidate backend implementations

There are currently multiple backend technologies/modules in the repository.

Choose one production backend architecture where possible.

### 3. Remove committed dependencies

The repository currently contains a `node_modules` directory under the website project. Dependencies generally should not be committed; use `package.json` and `package-lock.json` instead.

### 4. Add `.env.example`

Provide configuration documentation without exposing secrets:

```env
DB_HOST=
DB_PORT=
DB_NAME=
DB_USERNAME=
DB_PASSWORD=
MAIL_HOST=
MAIL_USERNAME=
MAIL_PASSWORD=
```

### 5. Add CI/CD

A GitHub Actions workflow could automatically:

```text
Push
 ↓
Install dependencies
 ↓
Lint
 ↓
Test
 ↓
Build
 ↓
Deploy
```

### 6. Improve SEO

Recommended additions:

* Meta description
* Open Graph metadata
* Twitter/X card metadata
* Canonical URL
* `robots.txt`
* `sitemap.xml`
* Structured data / JSON-LD
* Proper image `alt` attributes
* Semantic HTML

### 7. Improve accessibility

Recommended improvements:

* Keyboard navigation
* Better focus states
* ARIA labels where required
* Form error messaging
* Color contrast validation
* Descriptive image alt text

---

## 📜 License

The repository currently declares the `ISC` license in the frontend package configuration.

If this project is intended to be publicly reused or distributed, consider adding an explicit root-level `LICENSE` file and clearly defining ownership and permitted usage of:

* Source code
* Website content
* Photographs
* Branding
* Logos
* Personal information
* Other media assets

---

## 👨‍💻 Project

**Milind Pawar Official Website**

🌐 Website: https://www.milindpawar.in

💻 Repository: https://github.com/Karanbhosale18/milind-pawar-website

---

## 🙌 Credits

Designed and developed as the official digital presence for **Milind Pawar**.

The website brings together professional information, architectural experience, community initiatives, public engagement and online registration functionality in a single platform.

---

<p align="center">
  <strong>Milind Pawar</strong><br>
  Architecture • Planning • Community Development
</p>
