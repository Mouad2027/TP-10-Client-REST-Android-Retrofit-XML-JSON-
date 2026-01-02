package ma.projet.restclient.api;

import ma.projet.restclient.entities.Compte;
import ma.projet.restclient.entities.CompteList;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

/**
 * Interface définissant les endpoints de l'API REST pour la gestion des comptes bancaires.
 * Utilise Retrofit pour transformer les déclarations d'interface en appels HTTP type-safe.
 * 
 * Cette interface supporte les formats JSON et XML selon les headers Accept spécifiés.
 * 
 * Base URL configurée dans RetrofitClient : http://10.0.2.2:8082/
 * 
 * @author Goaichi Mouad
 * @version 1.0
 * @since 2025
 * @see Compte
 * @see CompteList
 */
public interface CompteService {
    
    /**
     * Récupère tous les comptes au format JSON.
     * 
     * Endpoint : GET /api/comptes
     * Content-Type : application/json
     * 
     * @return Call contenant une liste de comptes au format JSON
     */
    @GET("api/comptes")
    @Headers("Accept: application/json")
    Call<List<Compte>> getAllCompteJson();

    /**
     * Récupère tous les comptes au format XML.
     * Utilise CompteList comme wrapper pour la désérialisation XML.
     * 
     * Endpoint : GET /api/comptes
     * Content-Type : application/xml
     * 
     * @return Call contenant un objet CompteList wrappant la liste des comptes XML
     */
    @GET("api/comptes")
    @Headers("Accept: application/xml")
    Call<CompteList> getAllCompteXml();

    /**
     * Récupère un compte spécifique par son identifiant.
     * 
     * Endpoint : GET /api/comptes/{id}
     * 
     * @param id L'identifiant unique du compte à récupérer
     * @return Call contenant le compte correspondant à l'ID fourni
     */
    @GET("api/comptes/{id}")
    Call<Compte> getCompteById(@Path("id") Long id);

    /**
     * Ajoute un nouveau compte dans la base de données.
     * 
     * Endpoint : POST /api/comptes
     * 
     * @param compte L'objet Compte à créer (l'ID sera généré par le serveur)
     * @return Call contenant le compte créé avec son ID assigné
     */
    @POST("api/comptes")
    Call<Compte> addCompte(@Body Compte compte);

    /**
     * Met à jour un compte existant.
     * 
     * Endpoint : PUT /api/comptes/{id}
     * 
     * @param id L'identifiant du compte à mettre à jour
     * @param compte L'objet Compte avec les nouvelles valeurs
     * @return Call contenant le compte mis à jour
     */
    @PUT("api/comptes/{id}")
    Call<Compte> updateCompte(@Path("id") Long id, @Body Compte compte);

    /**
     * Supprime un compte de la base de données.
     * 
     * Endpoint : DELETE /api/comptes/{id}
     * 
     * @param id L'identifiant du compte à supprimer
     * @return Call de type Void indiquant le succès ou l'échec de la suppression
     */
    @DELETE("api/comptes/{id}")
    Call<Void> deleteCompte(@Path("id") Long id);
}