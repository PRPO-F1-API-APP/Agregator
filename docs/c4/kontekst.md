# C4: kontekst Agregatorja

Diagram kaže, kdo uporablja Agregator in s katerimi sistemi se povezuje. Prikazuje načrtovano stanje; povezave še niso izvedene.

```mermaid
flowchart TB
    uporabnik["<b>Uporabnik</b><br/>[oseba]<br/>gleda koledar in rezultate dirk"]
    skrbnik["<b>Skrbnik</b><br/>[oseba]<br/>sproži uvoz podatkov"]

    frontend["<b>Frontend</b><br/>[sistem]<br/>spletni vmesnik aplikacije F1"]
    agregator["<b>Agregator</b><br/>[naš sistem]<br/>uvozi, hrani in ponudi podatke o F1"]
    fantasy["<b>Fantasy</b><br/>[sistem]<br/>stave, točke in lestvica"]
    jolpica["<b>Jolpica F1</b><br/>[zunanji sistem]<br/>javni API s podatki o F1"]

    uporabnik -->|uporablja| frontend
    frontend -->|"bere dirke, rezultate,<br/>dirkače in ekipe [HTTP/JSON]"| agregator
    skrbnik -->|"sproži uvoz [HTTP/JSON]"| agregator
    agregator -->|"uvozi podatke [HTTPS/JSON]"| jolpica
    agregator -->|"pošlje prve tri po dirki [HTTP/JSON]"| fantasy

    classDef oseba fill:#08427b,stroke:#052e56,color:#ffffff
    classDef nas fill:#1168bd,stroke:#0b4884,color:#ffffff
    classDef drugi fill:#6b6b6b,stroke:#4a4a4a,color:#ffffff
    class uporabnik,skrbnik oseba
    class agregator nas
    class frontend,fantasy,jolpica drugi
```

Smer puščice pove, kdo začne klic. Agregator zato sam pokliče Jolpico in Fantasy, frontend pa pokliče Agregator.

Zakaj uporabljamo Jolpico, piše v [ADR-001](../adr/001-zunanji-vir.md).
