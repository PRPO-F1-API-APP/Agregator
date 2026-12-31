package com.F1.app.agregator.api;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import org.junit.jupiter.api.Test;

/** Preveri, da moduli uporabljajo samo tisto, kar smejo. */
class ZgradbaTest {

    private static final JavaClasses RAZREDI = new ClassFileImporter()
            .withImportOption(ImportOption.Predefined.DO_NOT_INCLUDE_TESTS)
            .importPackages("com.F1.app.agregator");

    @Test
    void servicesNePoznaBazeInHttp() {
        noClasses().that().resideInAPackage("com.F1.app.agregator.services..")
                .should().dependOnClassesThat().resideInAnyPackage(
                        "jakarta.persistence..",
                        "jakarta.ws.rs..",
                        "si.unilj.fri.prpo.agregator.api..",
                        "com.F1.app.agregator.persistance..",
                        "com.F1.app.agregator.api..")
                .because("mora poslovna logika delati brez baze in HTTP-ja")
                .check(RAZREDI);
    }

    @Test
    void apiNeUporabljaPersistance() {
        noClasses().that().resideInAPackage("com.F1.app.agregator.api..")
                .should().dependOnClassesThat().resideInAPackage("com.F1.app.agregator.persistance..")
                .because("gre api do podatkov samo prek services")
                .check(RAZREDI);
    }
}
