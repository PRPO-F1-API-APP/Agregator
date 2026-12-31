package com.F1.app.agregator.api;

import com.F1.app.agregator.services.Dirka;
import com.F1.app.agregator.services.StranDirk;
import java.time.ZoneOffset;
import si.unilj.fri.prpo.agregator.api.model.SeznamDirk;
import si.unilj.fri.prpo.agregator.api.model.StatusDirke;

/** Pretvori domenske razrede v modele iz pogodbe. */
final class DirkaPreslikava {

    private DirkaPreslikava() {
    }

    static SeznamDirk vSeznam(StranDirk stran) {
        return new SeznamDirk()
                .items(stran.dirke().stream().map(DirkaPreslikava::vModel).toList())
                .total(stran.skupaj());
    }

    // Domena in pogodba imata razred z istim imenom, zato je model zapisan s polnim imenom.
    static si.unilj.fri.prpo.agregator.api.model.Dirka vModel(Dirka dirka) {
        return new si.unilj.fri.prpo.agregator.api.model.Dirka()
                .id(dirka.id())
                .sezona(dirka.sezona())
                .krog(dirka.krog())
                .naziv(dirka.naziv())
                .proga(dirka.proga())
                .drzava(dirka.drzava())
                .datum(dirka.datum())
                .zacetek(dirka.zacetek() == null ? null : dirka.zacetek().atOffset(ZoneOffset.UTC))
                .status(StatusDirke.valueOf(dirka.status().name()));
    }
}
