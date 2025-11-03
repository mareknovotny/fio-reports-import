# FIO IBSchema — Java JAXB classes

[![CI](https://github.com/mareknovotny/fio-reports-import/actions/workflows/ci.yml/badge.svg)](https://github.com/mareknovotny/fio-reports-import/actions/workflows/ci.yml)

This small module contains Jakarta JAXB-annotated Java classes that map the main
elements of `IBSchema.xsd` and `fio_xml_type.xsd` so you can unmarshal Fio XML
statements into Java objects.

## Highlights

- Jakarta JAXB (jakarta.xml.bind) adapted sources are committed under
  `src/main/java/cz/fio/ibschema/jaxb`.
- `java.time` adapters (`LocalDate`, `OffsetDateTime`) are registered at package
  level in `cz.fio.ibschema.jaxb.package-info`.
- Unit and integration tests (JUnit 5) are under `src/test/java`.
- A GitHub Actions workflow at `.github/workflows/ci.yml` runs `mvn test`.
- CI caching: the workflow uses `actions/setup-java` built-in Maven cache
  (`cache: 'maven'`) to speed up dependency downloads between runs.

## Quick start

Build (from project root):

```bash
mvn -q -DskipTests package
```

Run tests:

```bash
mvn test -f pom.xml
```

## Unmarshal example

```java
jakarta.xml.bind.JAXBContext ctx = jakarta.xml.bind.JAXBContext.newInstance(AccountStatement.class);
jakarta.xml.bind.Unmarshaller u = ctx.createUnmarshaller();
AccountStatement as = (AccountStatement) u.unmarshal(new File("account-statement.xml"));
```

## Adapters & behavior

- `cz.fio.ibschema.jaxb.adapters.LocalDateAdapter` maps `xs:date` <-> `java.time.LocalDate`.
- `cz.fio.ibschema.jaxb.adapters.OffsetDateTimeAdapter` maps `xs:dateTime` <-> `java.time.OffsetDateTime`.

Behavior notes:

- `xs:date` values are parsed using ISO-8601 and produce `LocalDate` instances.
- `xs:dateTime` values with an explicit offset are parsed to the corresponding
  `OffsetDateTime`.
- `xs:dateTime` values without an offset are parsed as `LocalDateTime` and then
  converted to UTC (`ZoneOffset.UTC`) by the adapter. Change this behavior if
  you need a different zone semantics.

## Where to look

- Generated Jakarta-adapted classes: `src/main/java/cz/fio/ibschema/jaxb`.
- XmlAdapters: `src/main/java/cz/fio/ibschema/jaxb/adapters`.
- Tests and samples: `src/test/java` and `src/test/resources`.
