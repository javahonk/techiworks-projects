t(){ echo "## $1"; printf '%s\n' "$PRE" "$2" > src/x.ts; npx tsc --noEmit --strict --target es2024 --module nodenext --types node $3 src/x.ts 2>&1 | head -6; [ "$4" ] && node src/x.ts 2>&1 | grep -vE '^\s+at |^$|Node.js v' | head -5; }
PRE='type Customer = { name: string; address?: { city: string }; notes?: string[] };
type Order = { id: number; customer?: Customer };
const orders: Order[] = [{ id: 1, customer: { name: "Ann", address: { city: "Boston" } } }, { id: 2 }];
function load(id: number): Order | undefined { return orders.find(o => o.id === id); }'
t two 'const order = orders.find(o => o.id === 2);
console.log(order.customer.name);' "" run
t call 'console.log(load(2).customer);' 
t guard 'const order = orders.find(o => o.id === 2);
if (!order?.customer) { console.log("no customer for this order"); } else { console.log(order.customer.name); }' "" run
t optional 'const order = orders.find(o => o.id === 2);
console.log(order?.customer?.name ?? "guest");' "" run
t optionalAssign 'const order = orders.find(o => o.id === 2);
const n: string = order?.customer?.name;'
t bang 'const order = orders.find(o => o.id === 2);
console.log(order!.customer!.name);' "" run
t arith 'const order = load(1);
const n = order?.customer?.notes?.length + 1;'
t compare 'const order = load(1);
if (order?.customer?.notes?.length > 1) {}'
t callback 'function f(order: Order) {
  if (order.customer) {
    [1, 2].forEach(n => { console.log(n, order.customer.name); });
  }
}'
t callbackFix 'function f(order: Order) {
  const { customer } = order;
  if (customer) {
    [1, 2].forEach(n => { console.log(n, customer.name); });
  }
}
f(orders[0]);' "" run
t twice 'if (load(1)) { console.log(load(1).id); }'
t map 'const m = new Map([["a", { n: 1 }]]);
if (m.has("a")) { console.log(m.get("a").n); }'
t mapFix 'const m = new Map([["a", { n: 1 }]]);
const a = m.get("a");
if (a) { console.log(a.n); }' "" run
t letcb 'let order = load(1);
if (order) { setTimeout(() => console.log(order.id)); }
order = load(2);'
t filter 'const names = orders.map(o => o.customer).filter(c => c !== undefined).map(c => c.name);
console.log(names);' "" run
t filterBool 'const names = orders.map(o => o.customer).filter(Boolean).map(c => c.name);' 
t index 'const first = orders[5];
console.log(first.id);' "" run
t indexStrict 'const first = orders[5];
console.log(first.id);' "--noUncheckedIndexedAccess"
t none 'const x = load(2)?.customer;
console.log(x.name);' "--strictNullChecks false" run
t throws 'const order = load(7);
if (!order) throw new Error("order 7 does not exist");
console.log(order.id);' "" run
t nullish 'const el: { value: string } | null = JSON.parse("null") as { value: string } | null;
console.log(el.value);'
t env 'const port: string = process.env.PORT;'
