package com.F1.app.agregator.services;

public class DirkaNeObstajaIzjema extends RuntimeException {

    public DirkaNeObstajaIzjema(String dirkaId) {
        super("Dirka " + dirkaId + " ni v koledarju.");
    }
}
