// A payment on the last day of January, and the months after it.
const { PlainDate } = Temporal;
const start = PlainDate.from('2027-01-31');
const row = (name, list) => console.log(name.padEnd(22), list.join('  '));

const old = new Date(2027, 0, 31), dates = [];
for (let i = 0; i < 5; i++) { dates.push(old.toLocaleDateString('en-CA')); old.setMonth(old.getMonth() + 1); }
row('Date, step by step', dates);

let d = start; const chain = [];
for (let i = 0; i < 5; i++) { chain.push(String(d)); d = d.add({ months: 1 }); }
row('Temporal, step by step', chain);

row('Temporal, from start', [0, 1, 2, 3, 4].map(months => String(start.add({ months }))));
