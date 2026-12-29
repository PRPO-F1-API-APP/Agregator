# ADR-001: Jolpica F1 kot zunanji vir podatkov

- **Status:** sprejeto
- **Datum:** 29. 12. 2026

## Kontekst

Agregator potrebuje koledar dirk, dirkače, ekipe in rezultate Formule 1. Teh podatkov ne ustvarjamo sami, zato jih moramo uvoziti iz zunanjega vira.

Od vira pričakujemo:

- podatke o celotni sezoni in rezultat posamezne dirke,
- stalne oznake dirkačev, ekip in prog,
- odgovore v obliki JSON,
- brezplačno uporabo za študijski projekt.

## Odločitev

Uporabimo [Jolpica F1](https://github.com/jolpica/jolpica-f1), naslednika API-ja Ergast. Osnovni naslov je `https://api.jolpi.ca/ergast/f1`, ključ za dostop ni potreben.

Podatke uvozimo in shranimo v svojo bazo. Zahteve odjemalcev Agregatorja vedno strežemo iz nje, nikoli neposredno iz Jolpice.

Koda, ki pozna obliko odgovorov Jolpice, bo na enem mestu, za vmesnikom `VirPodatkov`. Ostala koda bo poznala samo ta vmesnik.

## Posledice

Dobre:

- Že uvoženi podatki so na voljo tudi, ko Jolpica ne dela.
- Število zahtev do Jolpice ni odvisno od števila naših uporabnikov.
- Ob menjavi vira zamenjamo izvedbo vmesnika `VirPodatkov`. Ker so oznake dirkačev, ekip in prog iz Jolpice, bi morali preslikati tudi te.

Slabe in omejitve:

- Podatki v naši bazi so sveži toliko, kot je svež zadnji uvoz.
- Brez ključa so dovoljene 4 zahteve na sekundo in 500 na uro. Jolpica napoveduje, da se bodo te omejitve znižale. Ob odgovoru 429 moramo upoštevati glavo `Retry-After`.
- Vsaka zahteva mora imeti glavo `User-Agent` z imenom in verzijo aplikacije.
- Projekt vodijo prostovoljci in ne jamčijo za dostopnost ali pravilnost podatkov.
- Podatki so pod licenco CC BY-NC-SA 4.0: raba je samo nekomercialna, vir moramo navesti.

## Alternative

- **[OpenF1](https://openf1.org):** brezplačen API z rezultati od leta 2023, ki ponuja tudi telemetrijo. Namenjen je predvsem podatkom o posameznih vožnjah: dirkači so vezani na vožnjo, rezultat pa vsebuje samo startno številko. Oznako dirkača, ki jo potrebuje Fantasy, bi morali poiskati z dodatno zahtevo. Telemetrije ne potrebujemo.
- **[FastF1](https://github.com/theOehrly/Fast-F1):** knjižnica za Python, naša storitev pa je v Javi. Zgodovinske podatke tudi sama bere iz Jolpice, zato bi dobili samo dodaten vmesni člen.
- **Ročni vnos:** ne bi bili odvisni od zunanjega vira, vendar bi morali za vsako dirko sami vnesti vse uvrstitve. To je zamudno in hitro pride do napak.
- **Jolpica brez lastne baze:** vsako zahtevo bi samo posredovali naprej. Bilo bi manj kode in podatki bi bili vedno sveži, vendar bi ob izpadu Jolpice odpovedal tudi Agregator, z več uporabniki pa bi hitro presegli omejitev zahtev.

## Viri

- [Dokumentacija](https://github.com/jolpica/jolpica-f1/blob/main/docs/README.md)
- [Omejitve zahtev](https://github.com/jolpica/jolpica-f1/blob/main/docs/rate_limits.md)
- [Pogoji uporabe](https://github.com/jolpica/jolpica-f1/blob/main/TERMS.md)
