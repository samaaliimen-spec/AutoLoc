package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.web.dto.VehiculeResumeDTO;

import java.math.BigDecimal;
import java.util.List;

public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    // ===== Atelier Keywords =====
    List<Vehicule> findByMarque(String marque);
    List<Vehicule> findByCategorie(CategorieVehicule categorie);
    List<Vehicule> findByStatut(StatutVehicule statut);

    List<Vehicule> findByMarqueContainingIgnoreCase(String texte);
    List<Vehicule> findByModeleStartingWithIgnoreCase(String prefixe);

    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal seuil);
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal seuil);
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal seuil);

    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);
    List<Vehicule> findByCategorieOrCategorie(CategorieVehicule c1, CategorieVehicule c2);
    List<Vehicule> findByMarqueAndTarifJournalierLessThan(String marque, BigDecimal seuil);

    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);
    List<Vehicule> findAllByOrderByTarifJournalierDesc();

    // ===== Chapitre DTO : projection JPQL =====
    @Query("SELECT new tn.esprit.autoloc.web.dto.VehiculeResumeDTO(" +
            "v.immatriculation, v.marque, v.modele, v.tarifJournalier, a.nom) " +
            "FROM Vehicule v JOIN v.agence a WHERE a.ville = :ville")
    List<VehiculeResumeDTO> findResumeByVille(@Param("ville") String ville);

    @Query("SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence")
    List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);
}