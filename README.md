# Agregator

Mikrostoritev s podatki o Formuli 1. Iz zunanjega vira uvozi koledar dirk, dirkače, ekipe in rezultate, jih shrani in ponudi prek REST API-ja. Po dirki prve tri pošlje storitvi Fantasy, ki izračuna točke.

Je del aplikacije [F1](https://github.com/PRPO-F1-API-APP), projekta pri predmetu Postopki razvoja programske opreme (PRPO), UL FRI, 2026/27.

> **Stanje:** delata `GET /dirke` in `GET /dirke/{dirkaId}`, za zdaj z nekaj dirkami iz leta 2026 v pomnilniku. Baza, uvoz in ostali klici iz pogodbe še niso izvedeni.

## Lastništvo

Za Agregator skrbi Luka Ocepek ([@LUOPEK05](https://github.com/LUOPEK05)).

Agregator je lastnik podatkov o dirkah, rezultatih, dirkačih in ekipah. Hrani jih v svoji bazi, druge storitve pa do njih dostopajo samo prek API-ja.

## Zagon

Potrebuješ Javo 25. Mavna ni treba namestiti, ker je vključen Maven Wrapper.

```shell
./mvnw compile quarkus:dev
```

V ukazni vrstici Windows namesto `./mvnw` uporabi `.\mvnw.cmd`.

- API: <http://localhost:8082/api/v1>
- pogodba: <http://localhost:8082/api/v1/q/openapi>
- Swagger UI: <http://localhost:8082/api/v1/q/swagger-ui>

## Testi

```shell
./mvnw verify
```

Ukaz prevede vse module in požene teste. Isto ob vsakem PR-ju naredi GitHub Actions.

## Zgradba

| Modul | Vsebina |
| --- | --- |
| `agregator-services` | domena in pravila, brez baze in HTTP-ja |
| `agregator-persistance` | dostop do baze |
| `agregator-api` | pogodba OpenAPI, REST viri in nastavitve |

`agregator-api` in `agregator-persistance` sta odvisna od `agregator-services`, obratno ne. To preverja test `ZgradbaTest`.

Vmesniki REST se ob gradnji ustvarijo iz [pogodbe](agregator-api/src/main/resources/META-INF/openapi.yaml). Spreminjaj pogodbo, ne ustvarjene kode.

## Dokumentacija

- [ADR-001: zunanji vir podatkov](docs/adr/001-zunanji-vir.md)
- [C4: kontekst](docs/c4/kontekst.md)

## Vir podatkov

Podatke zagotavlja [Jolpica F1](https://github.com/jolpica/jolpica-f1) pod licenco [CC BY-NC-SA 4.0](https://creativecommons.org/licenses/by-nc-sa/4.0/). Dovoljena je samo nekomercialna raba.
