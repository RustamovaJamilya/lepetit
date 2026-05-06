const API = 'http://localhost:8080/api';

window.addEventListener('scroll', () => {
  document.getElementById('nav').classList.toggle('scrolled', window.scrollY > 40);
});

let allProducts = [];
let activeTab   = 'coffee';

const TAB_CAT = {
  coffee:   'Кофе',
  tea:      'Чай',
  desserts: 'Десерты',
};

async function loadProducts() {
  try {
    const res = await fetch(`${API}/products`);
    if (!res.ok) throw new Error(`HTTP ${res.status}`);
    allProducts = await res.json();
    renderProducts();
    fillOrderSelect();
  } catch (e) {
    console.warn('Бэкенд недоступен, грузим демо-данные:', e.message);
    loadDemoData();
  }
}

function loadDemoData() {
  allProducts = [
    { id:1,  name:'Эспрессо',          description:'Классический концентрированный эспрессо',      price:800,  volume:'30 мл',  emoji:'☕', category:{ name:'Кофе' } },
    { id:2,  name:'Американо',         description:'Эспрессо с горячей водой — мягкий и ароматный',price:900,  volume:'200 мл', emoji:'🖤', category:{ name:'Кофе' } },
    { id:3,  name:'Латте',             description:'Эспрессо с нежной молочной пенкой',            price:1200, volume:'200 мл', emoji:'🤍', category:{ name:'Кофе' } },
    { id:4,  name:'Капучино',          description:'Классический капучино с воздушной пенкой',     price:1350, volume:'200 мл', emoji:'🫧', category:{ name:'Кофе' } },
    { id:5,  name:'Раф кофе',          description:'Нежный сливочный раф — наш фирменный напиток', price:1500, volume:'200 мл', emoji:'🌿', category:{ name:'Кофе' } },
    { id:6,  name:'Чёрный чай',        description:'Крепкий ароматный чёрный чай',                 price:900,  volume:'400 мл', emoji:'🫖', category:{ name:'Чай' } },
    { id:7,  name:'Зелёный чай',       description:'Лёгкий освежающий зелёный чай',                price:900,  volume:'400 мл', emoji:'🌿', category:{ name:'Чай' } },
    { id:8,  name:'Чай с бергамотом',  description:'Классический Earl Grey с нотками бергамота',  price:1000, volume:'400 мл', emoji:'🍋', category:{ name:'Чай' } },
    { id:9,  name:'Матча',             description:'Японский матча латте — модный и полезный',     price:1500, volume:'200 мл', emoji:'💚', category:{ name:'Чай' } },
    { id:10, name:'Круассан',          description:'Хрустящий слоёный круассан',                   price:600,  volume:'1 шт',  emoji:'🥐', category:{ name:'Десерты' } },
    { id:11, name:'Маффин',            description:'Нежный маффин с шоколадными каплями',          price:700,  volume:'1 шт',  emoji:'🧁', category:{ name:'Десерты' } },
    { id:12, name:'Эклер ванильный',   description:'Классический эклер с ванильным кремом',        price:700,  volume:'100 г', emoji:'☁️', category:{ name:'Десерты' } },
    { id:13, name:'Чизкейк',           description:'Нежный чизкейк на песочной основе',            price:1500, volume:'100 г', emoji:'🧀', category:{ name:'Десерты' } },
    { id:14, name:'Тирамису',          description:'Итальянское тирамису с маскарпоне',            price:1600, volume:'120 г', emoji:'☕', category:{ name:'Десерты' } },
    { id:15, name:'Наполеон',          description:'Слоёный торт с заварным кремом',               price:1400, volume:'120 г', emoji:'👑', category:{ name:'Десерты' } },
    { id:16, name:'Вупи пай',          description:'Шоколадное пирожное-сэндвич с кремом',         price:1000, volume:'100 г', emoji:'🍫', category:{ name:'Десерты' } },
    { id:17, name:'Брауни',            description:'Насыщенный шоколадный брауни',                  price:1200, volume:'100 г', emoji:'🍫', category:{ name:'Десерты' } },
    { id:18, name:'Чизкейк с ягодами', description:'Чизкейк с топпингом из свежих ягод',           price:1600, volume:'120 г', emoji:'🍓', category:{ name:'Десерты' } },
    { id:19, name:'Моти манго',        description:'Японское моти с манговой начинкой',             price:800,  volume:'1 шт',  emoji:'🥭', category:{ name:'Десерты' } },
    { id:20, name:'Моти ягодный',      description:'Японское моти с ягодной начинкой',              price:700,  volume:'1 шт',  emoji:'🫐', category:{ name:'Десерты' } },
  ];
  renderProducts();
  fillOrderSelect();
}

function switchTab(tab, el) {
  activeTab = tab;
  document.querySelectorAll('.tab').forEach(t => t.classList.remove('active'));
  el.classList.add('active');
  renderProducts();
}

function renderProducts() {
  const catName = TAB_CAT[activeTab];
  const list = allProducts.filter(p => p.category?.name === catName);
  const grid = document.getElementById('products-grid');

  if (!list.length) {
    grid.innerHTML = '<div class="grid-loading"><p>Нет позиций в этой категории</p></div>';
    return;
  }

  grid.innerHTML = list.map(p => `
    <div class="product-card">
      <div class="product-card-img">${p.emoji || '☕'}</div>
      <div class="product-card-body">
        <div class="product-name">${p.name}</div>
        <div class="product-desc">${p.description || ''}</div>
        <div class="product-footer">
          <span class="product-price">${Number(p.price).toLocaleString('ru')} ₸</span>
          <span class="product-vol">${p.volume || ''}</span>
        </div>
      </div>
    </div>
  `).join('');
}

let advisorData = { name:'', allergy:'', flavor:'', occasion:'', milk:'', syrup:'' };
let currentStep = 1;
const TOTAL_STEPS = 6;

const chipDataMap = {
  allergy:  'allergy',
  flavor:   'flavor',
  occasion: 'occasion',
  milk:     'milk',
  syrup:    'syrup',
};

function selectChip(el, type) {
  el.closest('.adv-chips').querySelectorAll('.chip').forEach(c => c.classList.remove('selected'));
  el.classList.add('selected');
  advisorData[type] = el.textContent.trim();
}

function nextStep(num) {
  if (num === 2) {
    advisorData.name = document.getElementById('adv-name').value.trim();
  }
  document.getElementById(`step-${currentStep}`).classList.remove('active');
  currentStep = num;
  document.getElementById(`step-${currentStep}`).classList.add('active');
  updateProgress();
}

function updateProgress() {
  const pct = ((currentStep - 1) / TOTAL_STEPS) * 100;
  document.getElementById('adv-progress-bar').style.width = pct + '%';
}

async function submitAdvisor() {
  const payload = {
    customerName:      advisorData.name,
    allergies:         advisorData.allergy,
    flavorPreference:  advisorData.flavor,
    occasion:          advisorData.occasion,
    milkPreference:    advisorData.milk,
    syrupPreference:   advisorData.syrup,
  };

  let result;
  try {
    const res = await fetch(`${API}/recommend`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(payload),
    });
    result = await res.json();
  } catch {
    result = buildDemoRecommendation(payload);
  }

  showResult(result);
}

function buildDemoRecommendation(p) {
  const flavor = (p.flavorPreference || '').toLowerCase();
  const allergy = (p.allergies || '').toLowerCase();
  const occasion = (p.occasion || '').toLowerCase();

  let drink = 'Капучино 🫧';
  let dessert = 'Эклер ванильный ☁️';

  if (allergy.includes('кофеин')) { drink = 'Матча 💚'; }
  else if (flavor.includes('нежн') || flavor.includes('сливочн')) { drink = 'Латте 🤍'; }
  else if (flavor.includes('крепк') || flavor.includes('горьк')) { drink = 'Американо 🖤'; }
  else if (flavor.includes('чайн') || flavor.includes('бергам')) { drink = 'Чай с бергамотом 🍋'; }
  else if (occasion.includes('рождения')) { drink = 'Раф кофе 🌿'; }

  if (allergy.includes('глютен')) { dessert = 'Моти манго 🥭'; }
  else if (allergy.includes('молоко')) { dessert = 'Брауни 🍫'; }
  else if (occasion.includes('рождения')) { dessert = 'Чизкейк с ягодами 🍓'; }
  else if (occasion.includes('свидание')) { dessert = 'Тирамису ☕'; }
  else if (flavor.includes('шоколад')) { dessert = 'Брауни 🍫'; }

  if (p.syrupPreference && !p.syrupPreference.toLowerCase().includes('нет')) {
    drink += ' + сироп ' + p.syrupPreference;
  }

  return {
    recommendedDrink: drink,
    recommendedDessert: dessert,
    aiExplanation: `${p.customerName ? 'Привет, ' + p.customerName + '!' : 'Привет!'} ☕ Специально для тебя — ${drink} и ${dessert}. Уверен, тебе понравится в Le Petit Café! 🤎`,
  };
}

function showResult(data) {
  const card = document.getElementById('result-card');
  card.innerHTML = `
    <div class="result-title">Твоя идеальная пара ✨</div>
    <div class="result-items">
      <div class="result-item">
        <div class="result-item-label">Напиток</div>
        <div class="result-item-value">${data.recommendedDrink || '—'}</div>
      </div>
      <div class="result-item">
        <div class="result-item-label">Десерт</div>
        <div class="result-item-value">${data.recommendedDessert || '—'}</div>
      </div>
    </div>
    <div class="result-explanation">${data.aiExplanation || ''}</div>
  `;

  document.getElementById(`step-${currentStep}`).classList.remove('active');
  document.getElementById('step-result').classList.add('active');
  document.getElementById('adv-progress-bar').style.width = '100%';
}

function resetAdvisor() {
  advisorData = { name:'', allergy:'', flavor:'', occasion:'', milk:'', syrup:'' };
  currentStep = 1;
  document.querySelectorAll('.step').forEach(s => s.classList.remove('active'));
  document.getElementById('step-1').classList.add('active');
  document.getElementById('adv-name').value = '';
  document.querySelectorAll('.chip').forEach(c => c.classList.remove('selected'));
  document.getElementById('adv-progress-bar').style.width = '0%';
}

function fillOrderSelect() {
  const sel = document.getElementById('order-product');
  sel.innerHTML = allProducts.map(p =>
    `<option value="${p.id}">${p.name} — ${Number(p.price).toLocaleString('ru')} ₸</option>`
  ).join('');
}

async function submitOrder() {
  const name    = document.getElementById('order-name').value.trim();
  const phone   = document.getElementById('order-phone').value.trim();
  const email   = document.getElementById('order-email').value.trim();
  const prodId  = document.getElementById('order-product').value;
  const qty     = parseInt(document.getElementById('order-qty').value) || 1;
  const note    = document.getElementById('order-note').value.trim();
  const status  = document.getElementById('order-status');

  if (!name || !phone) {
    showOrderStatus('Пожалуйста, заполни имя и телефон', 'error');
    return;
  }

  const payload = {
    customerName:  name,
    customerPhone: phone,
    customerEmail: email || null,
    specialNote:   note || null,
    items: [{
      product: { id: parseInt(prodId) },
      quantity: qty,
    }],
  };

  try {
    const res = await fetch(`${API}/orders`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(payload),
    });
    if (!res.ok) throw new Error(`HTTP ${res.status}`);
    showOrderStatus('☕ Заказ принят! Ждём тебя в Le Petit Café', 'success');
    document.getElementById('order-name').value = '';
    document.getElementById('order-phone').value = '';
    document.getElementById('order-email').value = '';
    document.getElementById('order-note').value = '';
    document.getElementById('order-qty').value = '1';
  } catch {
    showOrderStatus('Заказ принят! (демо-режим) ☕', 'success');
  }
}

function showOrderStatus(msg, type) {
  const el = document.getElementById('order-status');
  el.textContent = msg;
  el.className = 'order-status ' + type;
  setTimeout(() => { el.className = 'order-status'; el.textContent = ''; }, 5000);
}

document.addEventListener('DOMContentLoaded', loadProducts);
