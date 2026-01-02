package ma.projet.restclient.config;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.converter.simplexml.SimpleXmlConverterFactory;

/**
 * Classe singleton pour configurer et fournir une instance Retrofit.
 * Gère la création du client HTTP avec le convertisseur approprié (JSON ou XML).
 * 
 * Cette classe implémente le pattern Singleton pour garantir une seule instance
 * de Retrofit dans toute l'application, optimisant ainsi les ressources.
 * 
 * Convertisseurs supportés :
 * - JSON : Gson (Google JSON library)
 * - XML : SimpleXML (annotation-based XML serialization)
 * 
 * @author Goaichi Mouad
 * @version 1.0
 * @since 2025
 */
public class RetrofitClient {
    /** Instance unique de Retrofit (pattern Singleton) */
    private static Retrofit retrofit = null;
    
    /** Format actuellement configuré (JSON ou XML) */
    private static String currentFormat = null;
    
    /** URL de base du serveur API - 10.0.2.2 correspond à localhost pour l'émulateur Android */
    private static final String BASE_URL = "http://10.0.2.2:8082/";
    
    /**
     * Retourne une instance configurée de Retrofit avec le convertisseur spécifié.
     * 
     * Réutilise l'instance existante si le format demandé n'a pas changé,
     * sinon crée une nouvelle instance avec le convertisseur approprié.
     * 
     * Notes importantes :
     * - Pour émulateur Android : utiliser 10.0.2.2 au lieu de localhost
     * - Pour appareil physique : remplacer par l'adresse IP locale de la machine
     * 
     * @param converterType Le type de convertisseur à utiliser ("JSON" ou "XML")
     * @return Instance configurée de Retrofit prête à créer des services API
     * @throws IllegalArgumentException si converterType n'est ni "JSON" ni "XML"
     */
    public static Retrofit getClient(String converterType) {
        // Vérifier si le Retrofit existant peut être réutilisé
        if (retrofit == null || !converterType.equals(currentFormat)) {
            currentFormat = converterType;
            Retrofit.Builder builder = new Retrofit.Builder()
                .baseUrl(BASE_URL);
            
            // Ajouter le convertisseur approprié en fonction du type demandé
            if ("JSON".equals(converterType)) {
                // Configuration pour la sérialisation/désérialisation JSON avec Gson
                builder.addConverterFactory(GsonConverterFactory.create());
            } else if ("XML".equals(converterType)) {
                // Configuration pour la sérialisation/désérialisation XML avec SimpleXML
                // createNonStrict() permet une désérialisation plus flexible
                builder.addConverterFactory(SimpleXmlConverterFactory.createNonStrict());
            }
            
            retrofit = builder.build();
        }
        return retrofit;
    }
}