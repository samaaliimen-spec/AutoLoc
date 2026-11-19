package tn.esprit.autoloc.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/** Responsabilité unique : centraliser la journalisation (remplace System.out.println). */
@Service
public class JournalisationService {

    private static final Logger LOG = LoggerFactory.getLogger(JournalisationService.class);

    public void info(String message, Object... args) {
        LOG.info(message, args);
    }

    public void erreur(String message, Object... args) {
        LOG.error(message, args);
    }
}
