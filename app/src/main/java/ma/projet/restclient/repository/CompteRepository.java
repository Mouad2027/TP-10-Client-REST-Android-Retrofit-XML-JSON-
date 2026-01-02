package ma.projet.restclient.repository;

import ma.projet.restclient.api.CompteService;
import ma.projet.restclient.entities.Compte;
import ma.projet.restclient.entities.CompteList;
import ma.projet.restclient.config.RetrofitClient;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Classe Repository implémentant le pattern Repository pour abstraire l'accès aux données.
 * Gère toutes les opérations CRUD sur les comptes via l'API REST.
 * 
 * Cette couche d'abstraction permet de :
 * - Séparer la logique métier de l'accès aux données
 * - Centraliser les appels API en un seul endroit
 * - Faciliter les tests unitaires avec des mocks
 * - Gérer les formats JSON et XML de manière transparente
 * 
 * @author Goaichi Mouad
 * @version 1.0
 * @since 2025
 * @see CompteService
 * @see RetrofitClient
 */
public class CompteRepository {
    /** Service Retrofit pour effectuer les appels API */
    private CompteService compteService;
    
    /** Format des données utilisé pour les requêtes (JSON ou XML) */
    private String format;
    
    /**
     * Constructeur qui initialise le repository avec le type de convertisseur spécifié.
     * Crée une instance du service API via RetrofitClient.
     * 
     * @param converterType Le type de format à utiliser ("JSON" ou "XML")
     */
    public CompteRepository(String converterType) {
        compteService = RetrofitClient.getClient(converterType).create(CompteService.class);
        this.format = converterType;
    }
    
    /**
     * Récupère tous les comptes depuis l'API REST.
     * Gère automatiquement la conversion JSON ou XML selon le format configuré.
     * 
     * Pour le format XML, effectue une conversion de CompteList vers List<Compte>
     * de manière transparente pour l'appelant.
     * 
     * @param callback Callback Retrofit contenant la réponse avec la liste des comptes
     *                 Le callback sera exécuté de manière asynchrone sur le thread principal
     */
    public void getAllCompte(Callback<List<Compte>> callback) {
        if ("JSON".equals(format)) {
            // Appel direct pour JSON - la désérialisation retourne directement une List<Compte>
            Call<List<Compte>> call = compteService.getAllCompteJson();
            call.enqueue(callback);
        } else {
            // Pour XML, nécessite une conversion car l'API retourne un CompteList
            Call<CompteList> call = compteService.getAllCompteXml();
            call.enqueue(new Callback<CompteList>() {
                @Override
                public void onResponse(Call<CompteList> call, Response<CompteList> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        // Extraction de la liste de comptes depuis le wrapper CompteList
                        List<Compte> comptes = response.body().getComptes();
                        // Transmission de la liste au callback original
                        callback.onResponse(null, Response.success(comptes));
                    }
                }
                
                @Override
                public void onFailure(Call<CompteList> call, Throwable t) {
                    // Propagation de l'erreur au callback original
                    callback.onFailure(null, t);
                }
            });
        }
    }
    
    /**
     * Récupère un compte spécifique par son identifiant.
     * 
     * @param id L'identifiant unique du compte à récupérer
     * @param callback Callback Retrofit contenant la réponse avec le compte trouvé
     */
    public void getCompteById(Long id, Callback<Compte> callback) {
        Call<Compte> call = compteService.getCompteById(id);
        call.enqueue(callback);
    }
    
    /**
     * Ajoute un nouveau compte via l'API REST.
     * L'ID du compte sera généré automatiquement par le serveur.
     * 
     * @param compte L'objet Compte à créer (avec id = null)
     * @param callback Callback Retrofit contenant la réponse avec le compte créé et son ID
     */
    public void addCompte(Compte compte, Callback<Compte> callback) {
        Call<Compte> call = compteService.addCompte(compte);
        call.enqueue(callback);
    }
    
    /**
     * Met à jour un compte existant dans la base de données.
     * 
     * @param id L'identifiant du compte à mettre à jour
     * @param compte L'objet Compte contenant les nouvelles valeurs
     * @param callback Callback Retrofit contenant la réponse avec le compte mis à jour
     */
    public void updateCompte(Long id, Compte compte, Callback<Compte> callback) {
        Call<Compte> call = compteService.updateCompte(id, compte);
        call.enqueue(callback);
    }
    
    /**
     * Supprime un compte de la base de données.
     * 
     * @param id L'identifiant du compte à supprimer
     * @param callback Callback Retrofit de type Void indiquant le succès ou l'échec
     */
    public void deleteCompte(Long id, Callback<Void> callback) {
        Call<Void> call = compteService.deleteCompte(id);
        call.enqueue(callback);
    }
}