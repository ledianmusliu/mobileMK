// Car Selling System - Main JavaScript File

document.addEventListener('DOMContentLoaded', function() {
    initializeEventListeners();
    initializeThemeToggle();
});

function initializeEventListeners() {
    // Search functionality
    const searchForm = document.querySelector('.search-section form');
    if (searchForm) {
        searchForm.addEventListener('submit', handleSearch);
    }

    // Delete confirmations
    const deleteButtons = document.querySelectorAll('.delete-btn');
    deleteButtons.forEach(button => {
        button.addEventListener('click', confirmDelete);
    });

    // Filter price range
    const priceInputs = document.querySelectorAll('input[name="minPrice"], input[name="maxPrice"]');
    priceInputs.forEach(input => {
        input.addEventListener('change', validatePriceRange);
    });
}

function initializeThemeToggle() {
    const storedTheme = getStoredTheme();
    const prefersDark = window.matchMedia && window.matchMedia('(prefers-color-scheme: dark)').matches;
    const initialTheme = storedTheme || (prefersDark ? 'dark' : 'light');

    applyTheme(initialTheme);

    const toggleButton = ensureThemeToggleButton();
    if (!toggleButton) {
        return;
    }

    updateThemeToggle(toggleButton, initialTheme);
    toggleButton.addEventListener('click', function() {
        const nextTheme = document.documentElement.getAttribute('data-theme') === 'dark' ? 'light' : 'dark';
        applyTheme(nextTheme);
        updateThemeToggle(toggleButton, nextTheme);
    });
}

function getStoredTheme() {
    try {
        return localStorage.getItem('mobilemk-theme');
    } catch (error) {
        return null;
    }
}

function setStoredTheme(theme) {
    try {
        localStorage.setItem('mobilemk-theme', theme);
    } catch (error) {
        // Ignore storage errors (e.g., private mode).
    }
}

function applyTheme(theme) {
    document.documentElement.setAttribute('data-theme', theme);
    setStoredTheme(theme);
}

function ensureThemeToggleButton() {
    const existingToggle = document.querySelector('[data-theme-toggle]');
    if (existingToggle) {
        return existingToggle;
    }

    const navList = document.querySelector('.navbar .navbar-nav');
    if (navList) {
        const listItem = document.createElement('li');
        listItem.className = 'nav-item ms-lg-2';

        const button = document.createElement('button');
        button.type = 'button';
        button.className = 'theme-toggle';
        button.setAttribute('data-theme-toggle', 'true');
        button.setAttribute('aria-pressed', 'false');
        button.setAttribute('aria-label', 'Toggle theme');

        listItem.appendChild(button);
        navList.appendChild(listItem);
        return button;
    }

    const floatingButton = document.createElement('button');
    floatingButton.type = 'button';
    floatingButton.className = 'theme-toggle floating';
    floatingButton.setAttribute('data-theme-toggle', 'true');
    floatingButton.setAttribute('aria-pressed', 'false');
    floatingButton.setAttribute('aria-label', 'Toggle theme');
    document.body.appendChild(floatingButton);
    return floatingButton;
}

function updateThemeToggle(button, theme) {
    const isDark = theme === 'dark';
    button.textContent = isDark ? 'Theme: Dark' : 'Theme: Light';
    button.setAttribute('aria-pressed', isDark ? 'true' : 'false');
    button.setAttribute('aria-label', isDark ? 'Switch to light theme' : 'Switch to dark theme');
}

function handleSearch(event) {
    const keyword = event.target.querySelector('input[name="keyword"]').value;
    const minPrice = event.target.querySelector('input[name="minPrice"]').value;
    const maxPrice = event.target.querySelector('input[name="maxPrice"]').value;

    if (minPrice && maxPrice && parseFloat(minPrice) > parseFloat(maxPrice)) {
        event.preventDefault();
        showAlert('Min Price cannot be greater than Max Price', 'warning');
        return false;
    }

    return true;
}

function confirmDelete(event) {
    if (!confirm('Are you sure you want to delete this item? This action cannot be undone.')) {
        event.preventDefault();
    }
}

function validatePriceRange(event) {
    const minPriceInput = document.querySelector('input[name="minPrice"]');
    const maxPriceInput = document.querySelector('input[name="maxPrice"]');

    if (minPriceInput && maxPriceInput) {
        const minPrice = parseFloat(minPriceInput.value);
        const maxPrice = parseFloat(maxPriceInput.value);

        if (minPrice && maxPrice && minPrice > maxPrice) {
            showAlert('Min Price cannot be greater than Max Price', 'danger');
            event.target.value = '';
        }
    }
}

function showAlert(message, type) {
    const alertDiv = document.createElement('div');
    alertDiv.className = `alert alert-${type} alert-dismissible fade show`;
    alertDiv.role = 'alert';
    alertDiv.innerHTML = `
        ${message}
        <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
    `;

    const container = document.querySelector('.container');
    if (container) {
        container.insertBefore(alertDiv, container.firstChild);
    }
}

// REST API Helper Functions
function fetchCars(page = 0, size = 10) {
    return fetch(`/api/cars?page=${page}&size=${size}`)
        .then(response => response.json())
        .catch(error => console.error('Error fetching cars:', error));
}

function searchCarsByBrand(brand, page = 0, size = 10) {
    return fetch(`/api/cars/search/brand?brand=${brand}&page=${page}&size=${size}`)
        .then(response => response.json())
        .catch(error => console.error('Error searching cars:', error));
}

function searchCarsByKeyword(keyword, page = 0, size = 10) {
    return fetch(`/api/cars/search/keyword?keyword=${keyword}&page=${page}&size=${size}`)
        .then(response => response.json())
        .catch(error => console.error('Error searching cars:', error));
}

function searchCarsByPrice(minPrice, maxPrice, page = 0, size = 10) {
    return fetch(`/api/cars/search/price?minPrice=${minPrice}&maxPrice=${maxPrice}&page=${page}&size=${size}`)
        .then(response => response.json())
        .catch(error => console.error('Error searching cars:', error));
}

function getCarDetails(carId) {
    return fetch(`/api/cars/${carId}`)
        .then(response => response.json())
        .catch(error => console.error('Error fetching car details:', error));
}
