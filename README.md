# Legacy Portal

Sample legacy-style Java web application using:

- Java 8
- Java EE 6
- EJB
- JPA
- JSF 2 / RichFaces
- Oracle backend

## Features

- Login page
- Post-login landing page
- Logged-in user profile display
- Form submission flow
- Submission history table

## Default demo login

- Username: `demo`
- Password: `demo123`

## Project layout

- `src/main/java`: EJB, JPA entities, JSF managed beans
- `src/main/resources/META-INF/persistence.xml`: JPA persistence unit
- `src/main/resources/db/schema.sql`: Oracle schema + seed data
- `src/main/webapp`: JSF/RichFaces pages

## Oracle setup

1. Create an Oracle schema/user.
2. Run `src/main/resources/db/schema.sql`.
3. Deploy the WildFly datasource file from `src/main/webapp/WEB-INF/legacy-portal-ds.xml`, or create an equivalent container-managed datasource named `java:jboss/datasources/LegacyPortalDS`.
4. Point it to your Oracle instance with an Oracle JDBC driver available in the app server.

Example datasource values:

- URL: `jdbc:oracle:thin:@localhost:1521/XEPDB1`
- User: `legacy_portal`
- Password: `legacy_portal`

## Build

```bash
mvn clean package
```

## Deploy

Deploy the generated `legacy-portal.war` to a Java EE 6-compatible server that supports JSF and EJB.

Typical targets:

- JBoss AS 7
- WildFly in compatibility mode
- GlassFish 3.x

## WildFly datasource

The project includes a sample WildFly datasource file:

- `src/main/webapp/WEB-INF/legacy-portal-ds.xml`
- `src/main/webapp/WEB-INF/jboss-deployment-structure.xml`
- `wildfly/module/com/oracle/ojdbc/main/module.xml`
- `wildfly/cli/register-oracle-datasource.cli`
- `wildfly/standalone/datasource-snippet.xml`
- `wildfly/standalone/driver-snippet.xml`

Before deploying it:

1. Install an Oracle JDBC driver module in WildFly.
2. Update the connection URL, username, and password if needed.
3. Keep `jboss-deployment-structure.xml` in the WAR so the app can see the Oracle module.
4. Deploy the WAR and datasource together, or register the datasource separately in the server.

### Example WildFly Oracle module layout

Copy these files into your WildFly installation:

1. Create `modules/com/oracle/ojdbc/main/`
2. Copy `wildfly/module/com/oracle/ojdbc/main/module.xml`
3. Copy your Oracle JDBC driver jar into the same folder and name it `ojdbc8.jar`

Resulting layout:

```text
modules/
  com/
    oracle/
      ojdbc/
        main/
          module.xml
          ojdbc8.jar
```

### WildFly CLI registration

If you prefer CLI over manual XML edits:

1. Copy `ojdbc8.jar` to a working folder on the WildFly machine.
2. Open a terminal in `WILDFLY_HOME/bin`.
3. Run:

```bash
jboss-cli.bat --connect --file=G:\Hackathon Prep\legacy-portal\wildfly\cli\register-oracle-datasource.cli
```

The script:

- adds the `com.oracle.ojdbc` module
- registers the Oracle JDBC driver
- creates `java:jboss/datasources/LegacyPortalDS`

Before running it, update the connection URL, username, password, and the `ojdbc8.jar` location if needed.

### standalone.xml option

If you prefer editing `standalone.xml` directly, use:

- `wildfly/standalone/driver-snippet.xml` inside the `<drivers>` section
- `wildfly/standalone/datasource-snippet.xml` inside the `<datasources>` section

## Running The Demo

1. Create the Oracle schema/user.
2. Run `src/main/resources/db/schema.sql`.
3. Install the Oracle module using the provided `module.xml`, or run the CLI script.
4. Register the datasource.
5. Build the WAR with `mvn clean package`.
6. Deploy `target/legacy-portal.war` to WildFly.
7. Open `http://localhost:8080/legacy-portal/login.xhtml`.
8. Sign in with:
   `demo` / `demo123`

Expected flow:

- Login page loads
- Successful sign-in goes to the landing page
- The landing page shows current user data and prior submissions
- The submit page allows the logged-in user to create a new form entry

## Notes

- Password handling is intentionally simple for demo purposes. In a real system, store password hashes instead of plain text.
- The application uses session-scoped JSF managed beans to stay close to an older Java EE style codebase.
