import { api } from './api.js';

const next = { RECEIVED: 'IN_WORK', IN_WORK: 'READY', READY: 'COLLECTED' };
const find = id => document.getElementById(id);
const say = text => { find('message').textContent = text; };

async function showList() {
  const text = encodeURIComponent(find('search').value);
  const page = await api(`/repairs?size=50&text=${text}`);
  find('list').replaceChildren(...page.content.map(row));
}

function row(repair) {
  const tr = document.createElement('tr');
  for (const value of [repair.id, repair.bike, repair.customer, repair.state]) {
    tr.insertCell().textContent = value;
  }
  const last = tr.insertCell();
  if (next[repair.state]) {
    const button = document.createElement('button');
    button.textContent = next[repair.state];
    button.onclick = () => attempt(async () => {
      await api(`/repairs/${repair.id}/state`, 'PUT',
        { state: next[repair.state], version: repair.version });
      return `Repair ${repair.id} is now ${next[repair.state]}`;
    });
    last.append(button);
  }
  return tr;
}

async function attempt(action) {
  try {
    say(await action());
  } catch (e) {
    say(e.message);
  }
  await showList();
}

find('new').onsubmit = event => {
  event.preventDefault();
  const form = event.target;
  attempt(async () => {
    const repair = await api('/repairs', 'POST', Object.fromEntries(new FormData(form)));
    form.reset();
    return `Repair ${repair.id} received, code ${repair.pickupCode}`;
  });
};
find('search').oninput = showList;

find('shop').textContent = (await api('/shop')).name;
await showList();
