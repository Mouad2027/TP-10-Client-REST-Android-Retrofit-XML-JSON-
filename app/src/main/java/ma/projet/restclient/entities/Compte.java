package ma.projet.restclient.entities;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;
import javax.xml.bind.annotation.XmlElement;

/**
 * Classe entité représentant un compte bancaire.
 * Cette classe est utilisée pour la sérialisation/désérialisation des données
 * au format JSON et XML lors des échanges avec l'API REST.
 * 
 * Annotations utilisées :
 * - @Root : Définit cette classe comme élément racine XML
 * - @Element : Mappe les attributs aux éléments XML
 * - @XmlElement : Support JAXB pour la compatibilité XML
 * 
 * @author Goaichi Mouad
 * @version 1.0
 * @since 2025
 */
@Root(name = "item", strict = false)
public class Compte {
    /** Identifiant unique du compte */
    @Element(name = "id")
    private Long id;
    
    /** Solde actuel du compte en devise locale */
    @Element(name = "solde")
    private double solde;
    
    /** Type de compte (COURANT ou EPARGNE) */
    @Element(name = "type")
    private String type;
    
    /** Date de création du compte au format yyyy-MM-dd */
    @Element(name = "dateCreation")
    private String dateCreation;
    
    /**
     * Constructeur par défaut sans paramètres.
     * Requis pour la désérialisation XML/JSON.
     */
    public Compte() {}
    
    /**
     * Constructeur avec tous les paramètres pour initialiser un compte.
     * 
     * @param id Identifiant unique du compte
     * @param solde Solde initial du compte
     * @param type Type de compte (COURANT ou EPARGNE)
     * @param dateCreation Date de création au format yyyy-MM-dd
     */
    public Compte(Long id, double solde, String type, String dateCreation) {
        this.id = id;
        this.solde = solde;
        this.type = type;
        this.dateCreation = dateCreation;
    }
    
    // ==================== SETTERS ====================
    
    /**
     * Définit l'identifiant du compte.
     * @param id Le nouvel identifiant
     */
    public void setId(Long id) {
        this.id = id;
    }
    
    /**
     * Définit le solde du compte.
     * @param solde Le nouveau solde
     */
    public void setSolde(double solde) {
        this.solde = solde;
    }
    
    /**
     * Définit le type du compte.
     * @param type Le nouveau type (COURANT ou EPARGNE)
     */
    public void setType(String type) {
        this.type = type;
    }
    
    /**
     * Définit la date de création du compte.
     * @param dateCreation La nouvelle date de création
     */
    public void setDateCreation(String dateCreation) {
        this.dateCreation = dateCreation;
    }
    
    
    // ==================== GETTERS ====================
    
    /**
     * Retourne l'identifiant du compte.
     * @return L'identifiant unique du compte
     */
    @XmlElement(name = "id")
    public Long getId() { return id; }
    
    /**
     * Retourne le solde du compte.
     * @return Le solde actuel du compte
     */
    @XmlElement(name = "solde")
    public double getSolde() { return solde; }
    
    /**
     * Retourne le type du compte.
     * @return Le type de compte (COURANT ou EPARGNE)
     */
    @XmlElement(name = "type")
    public String getType() { return type; }
    
    /**
     * Retourne la date de création du compte.
     * @return La date de création au format yyyy-MM-dd
     */
    @XmlElement(name = "dateCreation")
    public String getDateCreation() { return dateCreation; }
    
    /**
     * Retourne une représentation textuelle du compte pour le débogage.
     * Format: Compte{id=1, solde=5000.0, type='COURANT', dateCreation='2025-11-26'}
     * 
     * @return Chaîne de caractères représentant l'objet Compte
     */
    @Override
    public String toString() {
        return "Compte{" +
            "id=" + id +
            ", solde=" + solde +
            ", type='" + type + "'" +
            ", dateCreation='" + dateCreation + "'" +
            '}';
    }
}
