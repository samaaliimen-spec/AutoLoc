package tn.esprit.autoloc.service.tarification;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Vehicule;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class TarificationService {
    private final Map<String, StrategieTarification> strategies;
    public double calculerTarif(Vehicule vehicule, int jours, String typeStrategie) {
        StrategieTarification strategie = strategies.get(typeStrategie);

        if (strategie == null) {
            throw new IllegalArgumentException(
                    "Type de tarification inconnu : '" + typeStrategie
                            + "'. Types disponibles : " + strategies.keySet()
            );
        }

        return strategie.calculer(vehicule.getTarifJournalier().doubleValue(), jours);
    }
}
