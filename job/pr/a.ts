import 'dotenv/config';
import { PrismaClient } from './generated/prisma/client.js';
import { PrismaPg } from '@prisma/adapter-pg';

const adapter = new PrismaPg({ connectionString: process.env.DATABASE_URL });
const prisma = new PrismaClient({ adapter });

await prisma.product.create({ data: { name: 'shoes', price: 90 } });
console.log(await prisma.product.findMany());
await prisma.$disconnect();
