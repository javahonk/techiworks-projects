// Small things that differ from Date.
const a = Temporal.PlainDate.from('2027-01-31'), b = Temporal.PlainDate.from('2027-01-31');
const show = (code, run) => {
  let r; try { r = run(); } catch (e) { r = e.name; }
  console.log(code.padEnd(44), r);
};
show('a === b', () => a === b);
show('a.equals(b)', () => a.equals(b));
show('a < b', () => a < b);
show('Temporal.PlainDate.compare(a, b)', () => Temporal.PlainDate.compare(a, b));
show('typeof JSON.parse(JSON.stringify({ a })).a', () => typeof JSON.parse(JSON.stringify({ a })).a);
show('structuredClone(a)', () => structuredClone(a));
