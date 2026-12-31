package com.F1.app.agregator.services;

import java.util.List;

/**
 * Del koledarja.
 *
 * @param dirke dirke na tej strani
 * @param skupaj število vseh dirk v sezoni, ne samo vrnjenih
 */
public record StranDirk(List<Dirka> dirke, int skupaj) {
}
