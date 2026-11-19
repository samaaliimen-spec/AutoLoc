package tn.esprit.autoloc.service.tarification;

import org.springframework.stereotype.Component;

@Component("entreprise")
public class TarificationEntreprise implements StrategieTarification{
    private static final double REDUCTION_ENTREPRISE = 0.85;

    @Override
    public double calculer(double tarifJournalier, int jours) {
        if (jours <= 0) {
            throw new IllegalArgumentException("Le nombre de jours doit être strictement positif");
        }
        return tarifJournalier * jours * REDUCTION_ENTREPRISE;
    }}
