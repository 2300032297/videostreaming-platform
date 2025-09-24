# Frontend Integration Guide

This guide shows how to integrate your existing frontend with the StreamingHub backend API.

## 🔧 Backend Setup

1. **Start the backend server:**
```bash
cd streamhub
mvn spring-boot:run
```

The backend will be available at `http://localhost:8080`

## 🌐 Frontend Integration

### 1. Update Authentication (auth.js)

Replace your existing `auth.js` with this updated version that connects to the backend:

```javascript
const API_BASE_URL = 'http://localhost:8080/api';

// Check login state and update navbar
function updateNavbar() {
  const token = localStorage.getItem('token');
  const user = JSON.parse(localStorage.getItem('currentUser') || 'null');
  
  const profileContainer = document.getElementById("profile-container");
  const profileName = document.getElementById("profile-name");
  const signinLink = document.getElementById("signin-link");
  const signupLink = document.getElementById("signup-link");
  const logoutBtn = document.getElementById("logout-btn");

  if (user && token && profileContainer) {
    profileContainer.style.display = "flex";
    if (profileName) profileName.textContent = user.name;
    if (signinLink) signinLink.parentElement.style.display = "none";
    if (signupLink) signupLink.parentElement.style.display = "none";

    if (logoutBtn) {
      logoutBtn.onclick = () => {
        localStorage.removeItem("currentUser");
        localStorage.removeItem("token");
        window.location.href = "index.html";
      };
    }
  }
}

// API Helper function
async function apiCall(endpoint, options = {}) {
  const token = localStorage.getItem('token');
  const defaultOptions = {
    headers: {
      'Content-Type': 'application/json',
      ...(token && { 'Authorization': `Bearer ${token}` })
    }
  };
  
  const response = await fetch(`${API_BASE_URL}${endpoint}`, {
    ...defaultOptions,
    ...options,
    headers: { ...defaultOptions.headers, ...options.headers }
  });
  
  if (!response.ok) {
    throw new Error(`API call failed: ${response.status}`);
  }
  
  return response.json();
}

document.addEventListener("DOMContentLoaded", () => {
  updateNavbar();

  // Handle Sign Up
  const signupForm = document.getElementById("signup-form");
  if (signupForm) {
    signupForm.addEventListener("submit", async (e) => {
      e.preventDefault();
      const name = document.getElementById("signup-name").value.trim();
      const email = document.getElementById("signup-email").value.trim().toLowerCase();
      const password = document.getElementById("signup-password").value;

      try {
        const response = await apiCall('/auth/signup', {
          method: 'POST',
          body: JSON.stringify({ name, email, password })
        });
        
        localStorage.setItem("token", response.token);
        localStorage.setItem("currentUser", JSON.stringify(response.user));
        
        alert("Sign Up successful! Welcome, " + name);
        window.location.href = "index.html";
      } catch (error) {
        alert("Sign up failed. Please try again.");
        console.error('Signup error:', error);
      }
    });
  }

  // Handle Sign In
  const signinForm = document.getElementById("signin-form");
  if (signinForm) {
    signinForm.addEventListener("submit", async (e) => {
      e.preventDefault();
      const email = document.getElementById("signin-email").value.trim().toLowerCase();
      const password = document.getElementById("signin-password").value;

      try {
        const response = await apiCall('/auth/login', {
          method: 'POST',
          body: JSON.stringify({ email, password })
        });
        
        localStorage.setItem("token", response.token);
        localStorage.setItem("currentUser", JSON.stringify(response.user));
        
        alert("Welcome back, " + response.user.name);
        window.location.href = "index.html";
      } catch (error) {
        alert("Invalid email or password.");
        console.error('Login error:', error);
      }
    });
  }
});
```

### 2. Update Movie Loading (app.js)

Add this to your `app.js` to load movies from the backend:

```javascript
// Add this to your existing app.js

const API_BASE_URL = 'http://localhost:8080/api';

// Load movies from backend
async function loadMovies() {
  try {
    const movies = await fetch(`${API_BASE_URL}/movies`).then(res => res.json());
    displayMovies(movies);
  } catch (error) {
    console.error('Failed to load movies:', error);
    // Fallback to static content if API fails
  }
}

// Display movies in the UI
function displayMovies(movies) {
  const movieContainers = document.querySelectorAll('.movie-list');
  
  movieContainers.forEach(container => {
    // Clear existing content
    container.innerHTML = '';
    
    // Add movies to container
    movies.slice(0, 6).forEach(movie => {
      const movieElement = createMovieElement(movie);
      container.appendChild(movieElement);
    });
  });
}

// Create movie element
function createMovieElement(movie) {
  const movieDiv = document.createElement('div');
  movieDiv.className = 'movie-list-item';
  
  movieDiv.innerHTML = `
    <img class="movie-list-item-img" src="${movie.imageUrl || 'images/placeholder.jpg'}" alt="${movie.title}" />
    <span class="movie-list-item-title">${movie.title}</span>
    <p class="movie-list-item-desc">${movie.description}</p>
    <p class="movie-list-item-rating">Rating: ${'★'.repeat(Math.floor(movie.rating))}${'☆'.repeat(5 - Math.floor(movie.rating))}</p>
    <button class="movie-list-item-button" onclick="watchMovie(${movie.id})">Watch</button>
  `;
  
  return movieDiv;
}

// Watch movie function
async function watchMovie(movieId) {
  try {
    await fetch(`${API_BASE_URL}/movies/${movieId}/watch`, { method: 'POST' });
    // You can add more logic here, like opening a video player
    alert('Movie started!');
  } catch (error) {
    console.error('Failed to start movie:', error);
  }
}

// Load movies when page loads
document.addEventListener('DOMContentLoaded', () => {
  loadMovies();
});
```

### 3. Add Watchlist Functionality

Add this to your main page to enable watchlist features:

```javascript
// Add to watchlist
async function addToWatchlist(movieId) {
  const token = localStorage.getItem('token');
  if (!token) {
    alert('Please login to add movies to watchlist');
    return;
  }
  
  try {
    await fetch(`${API_BASE_URL}/watchlist/add/${movieId}`, {
      method: 'POST',
      headers: {
        'Authorization': `Bearer ${token}`
      }
    });
    alert('Added to watchlist!');
  } catch (error) {
    console.error('Failed to add to watchlist:', error);
  }
}

// Get watchlist
async function loadWatchlist() {
  const token = localStorage.getItem('token');
  if (!token) return;
  
  try {
    const watchlist = await fetch(`${API_BASE_URL}/watchlist/my-watchlist`, {
      headers: {
        'Authorization': `Bearer ${token}`
      }
    }).then(res => res.json());
    
    // Display watchlist in a dedicated section
    displayWatchlist(watchlist);
  } catch (error) {
    console.error('Failed to load watchlist:', error);
  }
}

function displayWatchlist(watchlist) {
  const watchlistContainer = document.getElementById('watchlist-container');
  if (!watchlistContainer) return;
  
  watchlistContainer.innerHTML = '';
  watchlist.forEach(item => {
    const movieElement = createMovieElement(item.movie);
    const removeBtn = document.createElement('button');
    removeBtn.textContent = 'Remove';
    removeBtn.onclick = () => removeFromWatchlist(item.movie.id);
    movieElement.appendChild(removeBtn);
    watchlistContainer.appendChild(movieElement);
  });
}
```

### 4. Update HTML Structure

Add these elements to your HTML files:

#### In index.html, add a watchlist section:
```html
<div class="movie-list-container">
  <h1 class="movie-list-title">MY WATCHLIST</h1>
  <div class="movie-list-wrapper">
    <div class="movie-list" id="watchlist-container">
      <!-- Watchlist items will be loaded here -->
    </div>
  </div>
</div>
```

#### Update movie buttons to include watchlist functionality:
```html
<button class="movie-list-item-button" onclick="watchMovie(${movie.id})">Watch</button>
<button class="movie-list-item-button" onclick="addToWatchlist(${movie.id})">+ Watchlist</button>
```

### 5. Test the Integration

1. **Start the backend:**
```bash
cd streamhub
mvn spring-boot:run
```

2. **Open your frontend** in a browser

3. **Test the features:**
   - Sign up for a new account
   - Login with existing credentials
   - Browse movies (loaded from backend)
   - Add movies to watchlist
   - View your profile

### 6. Sample Test Credentials

The backend comes with sample data including:
- **Admin User:** admin@streamhub.com / password
- **Regular User:** john@example.com / password

## 🔧 Troubleshooting

### CORS Issues
If you encounter CORS errors, ensure your frontend is served from:
- `http://localhost:3000` (for React)
- `file://` (for local HTML files)
- Or update the CORS configuration in `SecurityConfig.java`

### API Connection Issues
1. Verify the backend is running on `http://localhost:8080`
2. Check browser console for error messages
3. Ensure the API_BASE_URL is correct in your frontend code

### Authentication Issues
1. Check if JWT token is being stored in localStorage
2. Verify token is included in request headers
3. Check token expiration (default: 24 hours)

## 🚀 Next Steps

1. **Customize the UI** to match your design
2. **Add video player integration** for actual movie streaming
3. **Implement subscription management** in the frontend
4. **Add search functionality** using the backend search API
5. **Implement user profile management**

## 📱 Mobile Responsiveness

The backend API is mobile-friendly. Ensure your frontend CSS is responsive for the best mobile experience.

---

**Your video streaming platform is now ready! 🎬**
