package com.rrsoftware.xrm.seed;

import com.rrsoftware.xrm.model.entities.Activity;
import com.rrsoftware.xrm.model.entities.Partner;
import com.rrsoftware.xrm.model.enums.PartnerStatus;
import com.rrsoftware.xrm.model.enums.Qualification;
import com.rrsoftware.xrm.repositories.ActivityRepository;
import com.rrsoftware.xrm.repositories.PartnerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final PartnerRepository partnerRepository;
    private final ActivityRepository activityRepository;

    @Override
    public void run(String... args) throws Exception {
        if (partnerRepository.count() == 0) {

            Partner p1 = Partner.builder()
                .name("Tech Solutions Kft.")
                .taxNumber("12345678-2-41")
                .headquarters("Budapest")
                .status(PartnerStatus.ACTIVE)
                .qualifications(Set.of(Qualification.AKTIV, Qualification.TOP))
                .build();

            Partner p2 = Partner.builder()
                .name("Global Trade Zrt.")
                .taxNumber("87654321-2-42")
                .headquarters("Győr")
                .status(PartnerStatus.INACTIVE)
                .qualifications(Set.of(Qualification.EXPORT, Qualification.KULFOLDI))
                .build();

            Partner p3 = Partner.builder()
                .name("Kovács és Társa Bt.")
                .taxNumber("11223344-1-43")
                .headquarters("Szeged")
                .status(PartnerStatus.ACTIVE)
                .qualifications(Set.of(Qualification.AKTIV))
                .build();

            partnerRepository.saveAll(List.of(p1, p2, p3));

            Activity a1 = Activity.builder()
                .subject("Éves szerződés tárgyalás")
                .type("Tárgyalás")
                .description("Megbeszéltük a jövő évi árakat és feltételeket.")
                .durationInMinutes(120)
                .assigneeName("Kiss Péter")
                .partner(p1)
                .build();

            Activity a2 = Activity.builder()
                .subject("Rendszer bemutató")
                .type("Prezentáció")
                .description("Új CRM modul demója.")
                .durationInMinutes(60)
                .assigneeName("Nagy Anna")
                .partner(p1)
                .build();

            Activity a3 = Activity.builder()
                .subject("Hibajegy egyeztetés")
                .type("Support hívás")
                .description("Kritikus hiba elhárításának megbeszélése.")
                .durationInMinutes(30)
                .assigneeName("Kiss Péter")
                .partner(p3)
                .build();

            activityRepository.saveAll(List.of(a1, a2, a3));

            System.out.println("Seed adatok sikeresen betöltve!");
        } else {
            System.out.println("Az adatbázis már tartalmaz adatokat.");
        }
    }
}
