package tn.esprit.autoloc.service.tarification;

import org.springframework.stereotype.Component;
@Component("longueDuree")
public class TarificationLongueDuree implements StrategieTarification{



        private static final double REDUCTION_LONGUE_DUREE = 0.80;

        @Override
        public double calculer(double tarifJournalier, int jours) {
            if (jours <= 0) {
                throw new IllegalArgumentException("Le nombre de jours doit être strictement positif");
            }
            return tarifJournalier * jours * REDUCTION_LONGUE_DUREE;
} }
