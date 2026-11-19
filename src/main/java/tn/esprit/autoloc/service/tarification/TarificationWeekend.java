package tn.esprit.autoloc.service.tarification;

import org.springframework.stereotype.Component;

@Component("weekend")
public class TarificationWeekend implements StrategieTarification {
    private static final double REDUCTION_WEEKEND = 0.90;

    @Override
    public double calculer(double tarifJournalier, int jours) {
        if (jours <= 0) {
            throw new IllegalArgumentException("Le nombre de jours doit être strictement positif");
        }
        return tarifJournalier * jours * REDUCTION_WEEKEND;
    }
}