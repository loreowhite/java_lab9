const API = '/api/items';

const list = document.getElementById('list');
const form = document.getElementById('addForm');
const titleInput = document.getElementById('title');

async function load() {
  const res = await fetch(API);
  const items = await res.json();
  render(items);
}

function render(items) {
  list.innerHTML = items.map(i => `
    <li>
      <label>
        <input type="checkbox" data-id="${i.id}" ${i.purchased ? 'checked' : ''}>
        ${i.title} ${i.purchased ? '(куплено)' : ''}
      </label>
      <button data-del="${i.id}">Удалить</button>
    </li>
  `).join('');
}

// Добавление
form.addEventListener('submit', async (e) => {
  e.preventDefault();
  const title = titleInput.value.trim();
  if (!title) return;
  await fetch(API, {
    method: 'POST',
    headers: {'Content-Type':'application/json'},
    body: JSON.stringify({ title })
  });
  titleInput.value = '';
  load();
});

// Удаление
list.addEventListener('click', async (e) => {
  const delId = e.target.getAttribute('data-del');
  if (!delId) return;
  await fetch(`${API}/${delId}`, { method: 'DELETE' });
  load();
});

// Отметка куплено
list.addEventListener('change', async (e) => {
  const id = e.target.getAttribute('data-id');
  if (!id) return;
  const value = e.target.checked;
  await fetch(`${API}/${id}/purchased?value=${value}`, { method: 'PATCH' });
  load();
});

load();