package com.F1.app.agregator.persistance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.F1.app.agregator.services.Dirka;
import java.util.List;
import org.junit.jupiter.api.Test;

class InMemoryDirkaDaoTest {

    private final InMemoryDirkaDao dao = new InMemoryDirkaDao();

    @Test
    void dirkeSoUrejenePoKrogu() {
        assertEquals(List.of(7, 14, 20, 23), krogi(100, 0));
    }

    @Test
    void limitInOffsetVrnetaDelKoledarja() {
        assertEquals(List.of(14, 20), krogi(2, 1));
        assertEquals(List.of(), krogi(2, 4));
    }

    @Test
    void sezonaBrezDirkJePrazna() {
        assertEquals(List.of(), dao.najdiPoSezoni(2030, 100, 0));
        assertEquals(0, dao.prestejPoSezoni(2030));
    }

    @Test
    void najdeDirkoPoId() {
        assertEquals(20, dao.najdi("interlagos-2026").orElseThrow().krog());
        assertTrue(dao.najdi("interlagos-2030").isEmpty());
    }

    private List<Integer> krogi(int limit, int offset) {
        return dao.najdiPoSezoni(2026, limit, offset).stream().map(Dirka::krog).toList();
    }
}
