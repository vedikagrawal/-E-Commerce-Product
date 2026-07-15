const minPriceEl = document.getElementById('minPrice');
const maxPriceEl = document.getElementById('maxPrice');
const priceRangeLabel = document.getElementById('priceRangeLabel');
const trackActive = document.getElementById('trackActive');
const resultCount = document.getElementById('resultCount');

// Keeps the two handles from crossing over each other, and repaints the highlighted track + label
function updatePriceSliderUI() {
    let min = parseInt(minPriceEl.value, 10);
    let max = parseInt(maxPriceEl.value, 10);

    if (min > max) {
        if (document.activeElement === minPriceEl) {
            max = min;
            maxPriceEl.value = max;
        } else {
            min = max;
            minPriceEl.value = min;
        }
    }

    const sliderMax = parseInt(minPriceEl.max, 10);
    const leftPct = (min / sliderMax) * 100;
    const rightPct = (max / sliderMax) * 100;
    trackActive.style.left = leftPct + '%';
    trackActive.style.width = (rightPct - leftPct) + '%';

    priceRangeLabel.textContent = `$${min} - $${max}`;
}

// The core fetch function that instantly updates the grid
async function fetchProducts() {
    const params = new URLSearchParams();

    document.querySelectorAll('.cat-filter:checked').forEach(cb => {
        params.append('categories', cb.value);
    });

    params.append('minPrice', minPriceEl.value);
    params.append('maxPrice', maxPriceEl.value);

    const ratingNode = document.querySelector('input[name="rating"]:checked');
    if (ratingNode) params.append('minRating', ratingNode.value);

    const sortBy = document.getElementById('sortBy').value;
    if (sortBy) params.append('sortBy', sortBy);

    try {
        const response = await fetch('/api/products?' + params.toString());
        const products = await response.json();
        renderProducts(products);
    } catch (error) {
        console.error("Error fetching data: ", error);
    }
}

// Render logic with Graceful Null Handling
function renderProducts(products) {
    const grid = document.getElementById('productGrid');
    grid.innerHTML = '';
    resultCount.textContent = `${products.length} product${products.length !== 1 ? 's' : ''} found`;

    if (products.length === 0) {
        grid.innerHTML = `
            <div class="empty-state">
                <div class="empty-icon">🔍</div>
                <h2>No items match your criteria.</h2>
                <p>Try adjusting your filters to find what you're looking for.</p>
                <button onclick="resetFilters()">Reset Filters</button>
            </div>
        `;
        return;
    }

    products.forEach(p => {
        const card = document.createElement('div');
        card.className = 'card';
        card.innerHTML = `
            <img src="${p.imageUrl}" alt="${p.name}">
            <div class="card-body">
                <div class="card-category">${p.category}</div>
                <h3 class="card-title">${p.name}</h3>
                <div class="card-price">$${p.price.toFixed(2)}</div>
                <div class="card-rating">${'★'.repeat(p.rating)}${'☆'.repeat(5 - p.rating)}</div>
            </div>
        `;
        grid.appendChild(card);
    });
}

// Reset button functionality
function resetFilters() {
    document.getElementById('filterForm').reset();
    minPriceEl.value = 0;
    maxPriceEl.value = 1000;
    updatePriceSliderUI();
    document.getElementById('sortBy').value = '';
    fetchProducts();
}

// Attach event listeners for INSTANT state feedback
minPriceEl.addEventListener('input', () => { updatePriceSliderUI(); fetchProducts(); });
maxPriceEl.addEventListener('input', () => { updatePriceSliderUI(); fetchProducts(); });
document.querySelectorAll('.cat-filter').forEach(el => el.addEventListener('input', fetchProducts));
document.getElementById('sortBy').addEventListener('change', fetchProducts);

// Rating radios: clicking an already-selected rating clears it
document.querySelectorAll('input[name="rating"]').forEach(radio => {
    radio.addEventListener('mousedown', function () {
        this._wasChecked = this.checked;
    });
    radio.addEventListener('click', function () {
        if (this._wasChecked) {
            this.checked = false;
            fetchProducts();
        }
    });
    radio.addEventListener('input', fetchProducts);
});

// Initial paint + load
updatePriceSliderUI();
fetchProducts();