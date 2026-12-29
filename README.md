# Agregator

Mikrostoritev s podatki o Formuli 1. Iz zunanjega vira uvozi koledar dirk, dirkače, ekipe in rezultate, jih shrani in ponudi prek REST API-ja. Po dirki prve tri pošlje storitvi Fantasy, ki izračuna točke.

Je del aplikacije [F1](https://github.com/PRPO-F1-API-APP), projekta pri predmetu Postopki razvoja programske opreme (PRPO), UL FRI, 2026/27.

> **Stanje:** repozitorij za zdaj vsebuje samo dokumentacijo.

## Lastništvo

Za Agregator skrbi Luka Ocepek ([@LUOPEK05](https://github.com/LUOPEK05)).

Agregator je lastnik podatkov o dirkah, rezultatih, dirkačih in ekipah. Hrani jih v svoji bazi, druge storitve pa do njih dostopajo samo prek API-ja.

## Zagon

Navodila bodo dodana skupaj z ogrodjem aplikacije. Potrebna bo Java 25; Maven bo vključen kot Maven Wrapper.

## Testi

Navodila bodo dodana skupaj z ogrodjem aplikacije.

## Dokumentacija

- [ADR-001: zunanji vir podatkov](docs/adr/001-zunanji-vir.md)
- [C4: kontekst](docs/c4/kontekst.md)

## Vir podatkov

Podatke zagotavlja [Jolpica F1](https://github.com/jolpica/jolpica-f1) pod licenco [CC BY-NC-SA 4.0](https://creativecommons.org/licenses/by-nc-sa/4.0/). Dovoljena je samo nekomercialna raba.
