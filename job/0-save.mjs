// Writes the appointment. appointment.json in this folder was written by this script with Node 26.0.0.
import { writeFileSync } from 'node:fs';
const at = Temporal.ZonedDateTime.from('2027-01-15T09:00[America/Vancouver]');
writeFileSync('appointment.json', JSON.stringify({
  zoned: at,
  utc: at.toInstant(),
  local: at.toPlainDateTime(),
  zone: at.timeZoneId,
}, null, 2) + '\n');
console.log('Node', process.versions.node, 'time zone rules', process.versions.tz);
