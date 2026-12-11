# Form Extraction Spotcheck

Help operations teams check automatically extracted fields against fictional source forms before accepting a sample.

## Live demo

[Watch the walkthrough](docs/demo.webm). Run both services below to try it locally. There is no hosted version.

## Screenshots

![Field reviews queue](docs/screenshot.png)
![Field review editor](docs/editor.png)

## Main features

- Search by title, team, notes or reference, filter by document family and progress, and sort by date, title, recorded value or work left.
- Create and edit items with unique references and two checked values.
- Review completed evidence and export it as CSV.

## Technology used

Lit/Web Components, TypeScript, Java 21, Spring Boot, JDBC and H2.

## Installation instructions

Install Node.js 24, Java 21 and Maven. In `backend/`, run `mvn spring-boot:run`. In the project folder run `npm ci`, then `npm run dev`. Open the address printed by the frontend.

## Commercial licensing/contact

Contact [Amitesh2022](https://github.com/Amitesh2022) for commercial licensing.

## Business problem and users

Help operations teams check automatically extracted fields against fictional source forms before accepting a sample. [Official background](https://interoperable-europe.ec.europa.eu/node/735014).

## Key workflows

Add a field review and update it after review. Clear a check only after all sampled mismatches are resolved. This app records human review and does not extract document contents. Open Cleared checks to read and export the evidence.

## Framework highlights

Lit updates a reactive custom element using keyed templates and Shadow DOM styles.

## Java backend highlights

`GET /api/records` lists and searches records and supports a stage filter. `POST /api/records` creates, `PUT /api/records/{id}` updates, and `GET /api/health` reports service health. The backend checks the completion rule and rejects duplicate references.

## Architecture and state flow

The queue, editor, guide and results have separate hash routes. The frontend calls Spring Boot through the development proxy, displays the saved response and keeps records in H2 through a controller, service and JDBC data layer.

## Accessibility and responsive behaviour

The interface labels fields, shows keyboard focus, announces saves and errors, and stacks the queue on small screens.

## Verification commands

- `npm test`, `npm run lint --if-present` and `npm run build`.
- In `backend/`, run `mvn verify`.

## Structure

- `src/`: interface, state and frontend tests.
- `backend/`: Java API, rules, database and tests.
- `docs/`: screenshots and walkthrough.

## Tradeoffs

This sample uses fictional records in a single workspace without accounts or live integrations.

## Roadmap

Track review history and add an independent second review for completed records.
