package com.F1.app.agregator.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;

/** Storitev testiramo brez Quarkusa in baze, ker pozna samo vmesnik DirkaDao. */
class DirkeStoritevTest {

    private static final Dirka MONZA = new Dirka("monza-2026", 2026, 13, "Italian Grand Prix",
            "Autodromo Nazionale di Monza", "Italy", LocalDate.of(2026, 9, 6),
            Instant.parse("2026-09-06T13:00:00Z"), StatusDirke.KONCANA);

    private final DirkeStoritev storitev = new DirkeStoritev(new LazniDirkaDao());

    @Test
    void koledarVsebujeStranInSteviloVsehDirk() {
        StranDirk stran = storitev.vrniKoledar(2026, 1, 12);

        assertEquals(List.of(MONZA), stran.dirke());
        assertEquals(23, stran.skupaj());
    }

    @Test
    void vrneObstojecoDirko() {
        assertEquals(MONZA, storitev.vrniDirko("monza-2026"));
    }

    @Test
    void neobstojecaDirkaSproziIzjemo() {
        var izjema = assertThrows(DirkaNeObstajaIzjema.class, () -> storitev.vrniDirko("monza-2031"));

        assertEquals("Dirka monza-2031 ni v koledarju.", izjema.getMessage());
    }

    /** Odgovori samo na točno pričakovane vrednosti, zato test opazi zamenjana limit in offset. */
    private static class LazniDirkaDao implements DirkaDao {

        @Override
        public List<Dirka> najdiPoSezoni(int sezona, int limit, int offset) {
            return sezona == 2026 && limit == 1 && offset == 12 ? List.of(MONZA) : List.of();
        }

        @Override
        public int prestejPoSezoni(int sezona) {
            return sezona == 2026 ? 23 : 0;
        }

        @Override
        public Optional<Dirka> najdi(String id) {
            return MONZA.id().equals(id) ? Optional.of(MONZA) : Optional.empty();
        }
    }
}
