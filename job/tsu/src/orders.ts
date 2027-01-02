type Customer = { name: string; address?: { city: string } };
type Order = { id: number; customer?: Customer };

const orders: Order[] = [
  { id: 1, customer: { name: 'Ann', address: { city: 'Boston' } } },
  { id: 2 },
];

const order = orders.find(o => o.id === 2);
console.log(order.customer.name);
