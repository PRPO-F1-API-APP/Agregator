package com.F1.app.agregator.api;

import com.F1.app.agregator.services.DirkeStoritev;
import com.F1.app.agregator.services.RezultatNiNaVoljoIzjema;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.core.Response;
import si.unilj.fri.prpo.agregator.api.DirkeApi;

/** Poti in omejitve parametrov so v vmesniku DirkeApi, ki nastane iz pogodbe. */
@ApplicationScoped
public class DirkeVir implements DirkeApi {

    private final DirkeStoritev dirkeStoritev;

    public DirkeVir(DirkeStoritev dirkeStoritev) {
        this.dirkeStoritev = dirkeStoritev;
    }

    @Override
    public Response vrniDirke(Integer sezona, Integer limit, Integer offset) {
        return Response.ok(DirkaPreslikava.vSeznam(dirkeStoritev.vrniKoledar(sezona, limit, offset))).build();
    }

    @Override
    public Response vrniDirko(String dirkaId) {
        return Response.ok(DirkaPreslikava.vModel(dirkeStoritev.vrniDirko(dirkaId))).build();
    }

    /** Uvoza rezultatov še ni, zato obstoječa dirka vrne 404 z razlogom v polju detail. */
    @Override
    public Response vrniRezultat(String dirkaId) {
        dirkeStoritev.vrniDirko(dirkaId);
        throw new RezultatNiNaVoljoIzjema(dirkaId);
    }
}
