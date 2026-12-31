package com.F1.app.agregator.persistance;

import com.F1.app.agregator.services.Dirka;
import com.F1.app.agregator.services.DirkaDao;
import com.F1.app.agregator.services.StatusDirke;
import jakarta.enterprise.context.ApplicationScoped;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/** Začasna shramba z nekaj dirkami iz leta 2026, dokler ni baze. */
@ApplicationScoped
public class InMemoryDirkaDao implements DirkaDao {

    // Namenoma niso urejene po krogu: za vrstni red poskrbi najdiPoSezoni.
    private static final List<Dirka> DIRKE = List.of(
            dirka("interlagos", 20, "Brazilian Grand Prix", "Autódromo José Carlos Pace", "Brazil",
                    "2026-11-08T17:00:00Z"),
            dirka("catalunya", 7, "Barcelona Grand Prix", "Circuit de Barcelona-Catalunya", "Spain",
                    "2026-06-14T13:00:00Z"),
            dirka("madring", 14, "Spanish Grand Prix", "Madring", "Spain",
                    "2026-09-13T13:00:00Z"),
            dirka("yas_marina", 23, "Abu Dhabi Grand Prix", "Yas Marina Circuit", "UAE",
                    "2026-12-06T13:00:00Z"));

    @Override
    public List<Dirka> najdiPoSezoni(int sezona, int limit, int offset) {
        return DIRKE.stream()
                .filter(dirka -> dirka.sezona() == sezona)
                .sorted(Comparator.comparingInt(Dirka::krog))
                .skip(offset)
                .limit(limit)
                .toList();
    }

    @Override
    public int prestejPoSezoni(int sezona) {
        return (int) DIRKE.stream()
                .filter(dirka -> dirka.sezona() == sezona)
                .count();
    }

    @Override
    public Optional<Dirka> najdi(String id) {
        return DIRKE.stream()
                .filter(dirka -> dirka.id().equals(id))
                .findFirst();
    }

    private static Dirka dirka(
            String progaId, int krog, String naziv, String proga, String drzava, String zacetek) {
        return new Dirka(progaId + "-2026", 2026, krog, naziv, proga, drzava,
                LocalDate.parse(zacetek.substring(0, 10)), Instant.parse(zacetek), StatusDirke.KONCANA);
    }
}
