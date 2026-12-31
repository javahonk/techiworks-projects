import { useEffect, useState } from 'react';

export default function App() {
  const [walks, setWalks] = useState([]);
  const [error, setError] = useState(null);

  useEffect(() => {
    const stop = new AbortController();
    fetch('/api/walks', { signal: stop.signal })
      .then(answer => {
        if (!answer.ok) throw new Error('Status ' + answer.status);
        return answer.json();
      })
      .then(setWalks)
      .catch(e => { if (!stop.signal.aborted) setError(e); });
    return () => stop.abort();
  }, []);

  if (error) return <p role="alert">Not loaded. {error.message}</p>;
  return <ul>{walks.map(w => <li key={w.id}>{w.title}, {w.minutes} minutes</li>)}</ul>;
}
