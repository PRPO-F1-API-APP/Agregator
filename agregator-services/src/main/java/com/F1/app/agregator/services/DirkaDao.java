package com.F1.app.agregator.services;

import java.util.List;
import java.util.Optional;

/** Port: kaj storitev potrebuje od shrambe dirk. */
public interface DirkaDao {

    /** Vrne največ {@code limit} dirk sezone, urejenih po krogu; prvih {@code offset} preskoči. */
    List<Dirka> najdiPoSezoni(int sezona, int limit, int offset);

    int prestejPoSezoni(int sezona);

    Optional<Dirka> najdi(String id);
}
