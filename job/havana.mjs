const z='America/Havana';console.log('Node',process.versions.node,'rules',process.versions.tz,String(Temporal.Instant.from('2027-01-02T17:00Z').toZonedDateTimeISO(z)));
