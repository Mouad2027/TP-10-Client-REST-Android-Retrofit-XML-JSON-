package ma.projet.restclient.entities;

import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.Root;
import java.util.List;

/**
 * Classe wrapper pour encapsuler une liste de comptes lors de la désérialisation XML.
 * Cette classe est nécessaire car SimpleXML nécessite un élément racine unique
 * pour désérialiser une collection d'objets à partir d'un document XML.
 * 
 * Format XML attendu :
 * <pre>
 * {@code
 * <List>
 *   <item>...</item>
 *   <item>...</item>
 * </List>
 * }
 * </pre>
 * 
 * @author Goaichi Mouad
 * @version 1.0
 * @since 2025
 * @see Compte
 */
@Root(name = "List", strict = false)
public class CompteList {
    /** Liste des comptes désérialisés depuis XML */
    @ElementList(inline = true, entry = "item")
    private List<Compte> comptes;
    
    /**
     * Retourne la liste des comptes.
     * 
     * @return List contenant tous les objets Compte désérialisés
     */
    public List<Compte> getComptes() {
        return comptes;
    }
    
    /**
     * Définit la liste des comptes.
     * 
     * @param comptes La nouvelle liste de comptes à assigner
     */
    public void setComptes(List<Compte> comptes) {
        this.comptes = comptes;
    }
}