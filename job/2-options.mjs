// The four values of "offset", with the old Vancouver text and with the second 1:30 in a night with a clock change.
const { ZonedDateTime } = Temporal;
const texts = ['2027-01-15T09:00:00-08:00[America/Vancouver]', '2027-11-07T01:30:00-05:00[America/New_York]'];
for (const text of texts) {
  console.log('\n' + text);
  for (const offset of ['reject', 'use', 'ignore', 'prefer']) {
    try { console.log(' ', offset.padEnd(7), String(ZonedDateTime.from(text, { offset }))); }
    catch (e) { console.log(' ', offset.padEnd(7), e.name); }
  }
}
