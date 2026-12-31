const http = require('node:http');

http.createServer((request, response) => {
  request.on('data', text => console.log(String(text)));
  request.on('end', () => {
    response.writeHead(200, { 'Content-Type': 'application/json' });
    response.end(JSON.stringify({
      id: 'test', object: 'chat.completion', created: 1, model: 'fake',
      choices: [{ index: 0, finish_reason: 'stop',
        message: { role: 'assistant', content: 'This is a test answer.' } }],
      usage: { prompt_tokens: 10, completion_tokens: 5, total_tokens: 15 }
    }));
  });
}).listen(18290, '127.0.0.1');
