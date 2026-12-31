import { api } from './api.js';

const words = {
  RECEIVED: 'is waiting for a mechanic', IN_WORK: 'is on the stand',
  READY: 'is ready, come and get it', COLLECTED: 'was collected'
};

document.getElementById('ask').onsubmit = async event => {
  event.preventDefault();
  const answer = document.getElementById('answer');
  const code = new FormData(event.target).get('code').trim().toUpperCase();
  try {
    const status = await api(`/status/${encodeURIComponent(code)}`);
    answer.textContent = `${status.bike}: ${words[status.state]}.`;
  } catch (e) {
    answer.textContent = e.message;
  }
};
