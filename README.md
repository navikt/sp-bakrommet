# Bakrommet
[![Bygg og deploy bakrommet-demo](https://github.com/navikt/sp-bakrommet/actions/workflows/main-bakrommet-demo.yml/badge.svg)](https://github.com/navikt/sp-bakrommet/actions/workflows/main-bakrommet-demo.yml)

## Beskrivelse

Backend for frontenden [Spillerom](https://github.com/navikt/sp-spillerom). Appen skal ikke i produksjon. Vi bruker Spillerom og Bakrommet i produktutviklingen, og tilsvarende støtte skal bygges inn i Speil og backendene rundt.

## Hva appen gjør

- Gir Spillerom et API for å behandle sykepengesaker: opprette behandlinger, vurdere vilkår, fastsette sykepengegrunnlag og beregne utbetaling.
- Bare demoversjonen er i drift. Den kjører i dev med en åpen adresse (`bakrommet-demo.ekstern.dev.nav.no`). Den bruker testpersoner og ferdige scenarioer, lagrer alt i minnet per økt og henter ingen data fra andre systemer.

## Integrasjoner

- **Svarer** på HTTP-kall fra Spillerom.
- Koden har klienter mot Aa-registeret, Enhetsregisteret, a-inntekt, inntektsmeldinger, PDL, Sigrun og sykepengesøknader, og kan sende meldinger på Kafka. Demoversjonen bruker falske utgaver av alle disse.

## Moduler

| Modul | Hva den gjør |
|---|---|
| `bakrommet-demo` | Demoversjonen som deployes, med testdata og falske integrasjoner |
| `bakrommet-bootstrap` | Oppstart av appen med ekte database, klienter og Kafka |
| `bakrommet-api`, `bakrommet-api-dto` | HTTP-API-et Spillerom bruker |
| `bakrommet-services` | Tjenestelaget mellom API og domene |
| `bakrommet-domain` | Domenemodellen for saksbehandlingen |
| `bakrommet-db`, `bakrommet-db-dto` | Lagring i PostgreSQL |
| `bakrommet-kafka`, `bakrommet-kafka-dto` | Utgående Kafka-meldinger |
| `bakrommet-clients` | Klienter mot eksterne kilder |
| `bakrommet-e2e-tests` | Ende-til-ende-tester |
| `sykepenger-model`, `sykepenger-utbetaling`, `sykepenger-primitiver` (med `-dto`) | Beregningsmodell, utbetaling og tidsprimitiver |

Domenemodellen er tegnet i [docs/domenemodell.puml](docs/domenemodell.puml).

## Henvendelser
Spørsmål knyttet til koden eller prosjektet kan stilles som issues her på GitHub.

### For NAV-ansatte
Interne henvendelser kan sendes via Slack i kanalen [#sykepenger-værsågod](https://nav-it.slack.com/archives/C019637N90X).

## Kode generert av GitHub Copilot

Dette repoet bruker GitHub Copilot til å generere kode.
