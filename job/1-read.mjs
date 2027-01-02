// Reads the saved appointment in four ways.
import { readFileSync } from 'node:fs';
const saved = JSON.parse(readFileSync('appointment.json', 'utf8'));
const show = (name, read) => {
  try { console.log(name.padEnd(24), String(read())); }
  catch (e) { console.log(name.padEnd(24), e.name + ': ' + e.message); }
};
const { ZonedDateTime, Instant, PlainDateTime } = Temporal;

console.log('Node', process.versions.node, 'time zone rules', process.versions.tz);
show('UTC time', () => Instant.from(saved.utc).toZonedDateTimeISO(saved.zone));
show('UTC time, with Date', () => new Date(saved.utc).toLocaleString('en-US', { timeZone: saved.zone }));
show('zoned text', () => ZonedDateTime.from(saved.zoned));
show("zoned text, 'prefer'", () => ZonedDateTime.from(saved.zoned, { offset: 'prefer' }));
show('local time and zone', () => PlainDateTime.from(saved.local).toZonedDateTime(saved.zone));
