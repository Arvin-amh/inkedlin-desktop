# InkedLin Desktop

InkedLin is a Java desktop professional network. A JavaFX client connects to a server for account features, profiles, posts, messages, job listings, and social interactions.

- **Team** · Arvin Amirhosseini and Arian Kheirandish

## What it does

- Presents sign-in and account creation, professional profiles, a feed and post interactions, messaging, and job views through a JavaFX desktop client.
- Uses FXML and Java controllers for the UI, with REST calls to the InkedLin backend.
- The server models professional-network records, stores them in PostgreSQL, and issues tokens for authenticated application flows.

## Repository layout

| Path | Purpose |
| --- | --- |
| `Client/` | Maven JavaFX desktop client, FXML views, controllers, UI assets, and HTTP calls. |
| `InkedLin/` | Maven backend, HTTP handlers, models, and database access. |

The default branch combines the verified server and client histories. See the [original server](https://github.com/Arvin-amh/InkedLin) and [original client](https://github.com/ArianKheir/Client) for the development repositories.

## Local setup

Install a suitable JDK for both Maven modules and start a local PostgreSQL instance. Set `INKEDLIN_JDBC_URL`, `INKEDLIN_DB_USER`, and `INKEDLIN_DB_PASSWORD` for the server when required by its database configuration. The optional `INKEDLIN_LEGACY_KEY` controls the legacy helper in local development. Use the DAO table definitions and queries to prepare the schema for the flows you exercise.

From `InkedLin/`, build with `mvn package` and launch `Com.Arvian.Server` with the Maven runtime classpath. Review the server addresses used by the desktop controllers, then run `mvn javafx:run` from `Client/`. Check both POM files if your JavaFX SDK version differs.

## Explore the application

Start with account sign-in, then open a profile, add a sample post, and try the message and job views. The two modules need to be running against the same local setup for end-to-end testing.
