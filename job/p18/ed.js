// node ed.js <from> <to> '<js>': copy of a folder with changes. f(name) chooses the file, r(a,b) replaces, del(a) takes out a function, w(name,text) writes a file, rm(name)
const fs=require('fs'),p=require('path');const [src,dst,code]=process.argv.slice(2);fs.cpSync(src,dst,{recursive:true});let cur;
const rd=n=>fs.readFileSync(p.join(dst,n),'utf8'),w=(n,t)=>{fs.mkdirSync(p.dirname(p.join(dst,n)),{recursive:true});fs.writeFileSync(p.join(dst,n),t)},rm=n=>fs.rmSync(p.join(dst,n)),f=n=>{cur=n;rd(n)};
const r=(a,b)=>{const s=rd(cur);if(!s.includes(a))throw cur+', not found: '+a;w(cur,s.replace(a,()=>b))},del=n=>{const s=rd(cur),i=s.indexOf('def '+n+'(');if(i<0)throw 'no def '+n;const j=s.indexOf('\n\n\n',i);w(cur,s.slice(0,i)+(j<0?'':s.slice(j+3)))},get=(file,n)=>{const s=rd(file),i=s.indexOf('def '+n+'('),j=s.indexOf('\n\n\n',i);return s.slice(i,j<0?undefined:j)};
try{eval(code)}catch(e){console.log('FAILED '+dst+': '+e)}
