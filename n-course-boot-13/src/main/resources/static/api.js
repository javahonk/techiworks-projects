export async function api(path, method = 'GET', body) {
  const response = await fetch(path, {
    method,
    headers: body ? { 'Content-Type': 'application/json' } : {},
    body: body && JSON.stringify(body)
  });
  const answer = await response.json();
  if (!response.ok) {
    const fields = Object.entries(answer.fields ?? {}).map(([f, text]) => `${f}: ${text}`);
    throw new Error([answer.detail, ...fields].join(' '));
  }
  return answer;
}
