package com.F1.app.agregator.services;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class DirkeStoritev {

    private final DirkaDao dirkaDao;

    public DirkeStoritev(DirkaDao dirkaDao) {
        this.dirkaDao = dirkaDao;
    }

    public StranDirk vrniKoledar(int sezona, int limit, int offset) {
        return new StranDirk(
                dirkaDao.najdiPoSezoni(sezona, limit, offset),
                dirkaDao.prestejPoSezoni(sezona));
    }

    public Dirka vrniDirko(String dirkaId) {
        return dirkaDao.najdi(dirkaId)
                .orElseThrow(() -> new DirkaNeObstajaIzjema(dirkaId));
    }
}
