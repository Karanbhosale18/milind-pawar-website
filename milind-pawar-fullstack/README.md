# Milind Pawar Website + Registration Backend

## Project Structure

```
project/
├── website/                    ← Frontend (open in browser)
│   ├── index.html
│   ├── assets/
│   │   ├── css/
│   │   ├── images/
│   │   └── js/
│   └── megacity_president/
│       └── megacity-form1.html  ← Registration form (connected to backend)
│
└── backend/                    ← Node.js + Express + MongoDB backend
    ├── server.js               ← Main server entry point
    ├── package.json
    ├── models/
    │   └── user.js             ← Mongoose schema for registrations
    ├── routes/
    │   └── register.js         ← POST /api/register & GET /api/register
    ├── uploads/                ← Uploaded files stored here
    └── excel/
        └── registrations.xlsx  ← Auto-generated Excel of all registrations
```

## Setup Instructions

### Step 1: Install MongoDB
- Install MongoDB Community Edition: https://www.mongodb.com/try/download/community
- OR use MongoDB Atlas (cloud): https://www.mongodb.com/atlas
- Make sure MongoDB is running on `mongodb://localhost:27017`

### Step 2: Setup Backend
```bash
cd backend
npm install
node server.js
```
You should see:
```
✅ MongoDB connected successfully
🚀 Server running on http://localhost:3000
```

### Step 3: Open the Website
- Open `website/index.html` in your browser
- Navigate to Registration → Form
- Fill in the form and submit

### Step 4: (Optional) Change Backend URL
If you deploy the backend to a server (e.g. Render, Railway, Vercel), 
update the `API_BASE_URL` variable in `megacity-form1.html`:

```javascript
const API_BASE_URL = "https://your-deployed-server.com";
```

## API Endpoints

| Method | Endpoint          | Description                    |
|--------|-------------------|--------------------------------|
| POST   | /api/register     | Submit a new registration      |
| GET    | /api/register     | Get all registrations (JSON)   |
| GET    | /api/health       | Server health check            |

## Features
- All 24 form fields connected to MongoDB
- File uploads (photo, ID card, documents) saved to `/uploads`
- Auto-saves every registration to Excel file
- Loading spinner during submission
- Success/error messages in Marathi
- Auto-calculates age from date of birth
- CORS enabled for cross-origin requests
