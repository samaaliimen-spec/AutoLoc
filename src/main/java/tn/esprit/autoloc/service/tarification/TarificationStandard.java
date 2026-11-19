package tn.esprit.autoloc.service.tarification;

import org.springframework.stereotype.Component;

@Component("standard")
public class TarificationStandard implements StrategieTarification {
    @Override
    public double calculer(double tarifJournalier, int jours) {
        if (jours <= 0) {
            throw new IllegalArgumentException("Le nombre de jours doit être strictement positif");
        }
        return tarifJournalier * jours;
    }
}
