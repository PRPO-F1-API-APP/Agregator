package com.F1.app.agregator.services;

import java.time.Instant;
import java.time.LocalDate;

/**
 * Ena dirka v koledarju.
 *
 * @param id proga in sezona, npr. interlagos-2026
 * @param zacetek začetek dirke v UTC; null, če ura še ni znana
 */
public record Dirka(
        String id,
        int sezona,
        int krog,
        String naziv,
        String proga,
        String drzava,
        LocalDate datum,
        Instant zacetek,
        StatusDirke status) {
}
