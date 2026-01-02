package ma.projet.restclient;

import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import ma.projet.restclient.adapter.CompteAdapter;
import ma.projet.restclient.entities.Compte;
import ma.projet.restclient.repository.CompteRepository;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Activité principale de l'application de gestion de comptes bancaires.
 * Cette classe gère l'interface utilisateur principale et coordonne les opérations CRUD
 * sur les comptes bancaires via des appels REST API.
 * 
 * @author Goaichi Mouad
 * @version 1.0
 * @since 2025
 * @see CompteAdapter
 * @see CompteRepository
 * @see Compte
 */
public class MainActivity extends AppCompatActivity implements CompteAdapter.OnDeleteClickListener, CompteAdapter.OnUpdateClickListener {
    /** RecyclerView pour afficher la liste des comptes */
    private RecyclerView recyclerView;
    
    /** Adaptateur pour gérer l'affichage des comptes dans le RecyclerView */
    private CompteAdapter adapter;
    
    /** RadioGroup pour sélectionner le format de données (JSON/XML) */
    private RadioGroup formatGroup;
    
    /** Bouton d'action flottant pour ajouter un nouveau compte */
    private FloatingActionButton addbtn;
    
    /**
     * Méthode appelée lors de la création de l'activité.
     * Initialise l'interface utilisateur et charge les données initiales au format JSON.
     * 
     * @param savedInstanceState Bundle contenant l'état sauvegardé de l'activité (peut être null)
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        initViews();
        setupRecyclerView();
        setupFormatSelection();
        setupAddButton();
        
        loadData("JSON");
    }
    
    /**
     * Initialise les références aux vues de l'interface utilisateur.
     * Cette méthode lie les composants XML aux variables Java.
     */
    private void initViews() {
        recyclerView = findViewById(R.id.recyclerView);
        formatGroup = findViewById(R.id.formatGroup);
        addbtn = findViewById(R.id.fabAdd);
    }
    
    /**
     * Configure le RecyclerView avec son LayoutManager et son adaptateur.
     * Utilise un LinearLayoutManager pour afficher les éléments en liste verticale.
     */
    private void setupRecyclerView() {
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new CompteAdapter(this, this);
        recyclerView.setAdapter(adapter);
    }
    
    /**
     * Configure le listener pour la sélection du format de données (JSON/XML).
     * Recharge automatiquement les données lorsque le format change.
     */
    private void setupFormatSelection() {
        formatGroup.setOnCheckedChangeListener((group, checkedId) -> {
            String format = checkedId == R.id.radioJson ? "JSON" : "XML";
            loadData(format);
        });
    }
    
    /**
     * Configure le bouton d'action flottant pour l'ajout d'un nouveau compte.
     * Affiche un dialogue lors du clic sur le bouton.
     */
    private void setupAddButton() {
        addbtn.setOnClickListener(v -> showAddCompteDialog());
    }
    
    /**
     * Affiche un dialogue pour ajouter un nouveau compte bancaire.
     * Permet à l'utilisateur de saisir le solde initial et de sélectionner le type de compte.
     */
    private void showAddCompteDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_add_compte, null);
        
        EditText etSolde = dialogView.findViewById(R.id.etSolde);
        RadioGroup typeGroup = dialogView.findViewById(R.id.typeGroup);
        
        builder.setView(dialogView)
            .setTitle("Ajouter un compte")
            .setPositiveButton("Ajouter", (dialog, which) -> {
                String solde = etSolde.getText().toString();
                String type = typeGroup.getCheckedRadioButtonId() == R.id.radioCourant
                    ? "COURANT" : "EPARGNE";
                
                String formattedDate = getCurrentDateFormatted();
                Compte compte = new Compte(null, Double.parseDouble(solde), type, formattedDate);
                addCompte(compte);
            })
            .setNegativeButton("Annuler", null);
        
        AlertDialog dialog = builder.create();
        dialog.show();
    }
    
    /**
     * Retourne la date actuelle formatée au format yyyy-MM-dd.
     * Utilisée pour définir la date de création d'un nouveau compte.
     * 
     * @return String représentant la date actuelle au format ISO 8601 (yyyy-MM-dd)
     */
    private String getCurrentDateFormatted() {
        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        return formatter.format(calendar.getTime());
    }
    
    /**
     * Ajoute un nouveau compte via l'API REST.
     * Effectue un appel POST asynchrone et recharge la liste en cas de succès.
     * 
     * @param compte L'objet Compte à ajouter avec ses propriétés (solde, type, date)
     */
    private void addCompte(Compte compte) {
        CompteRepository compteRepository = new CompteRepository("JSON");
        compteRepository.addCompte(compte, new Callback<Compte>() {
            @Override
            public void onResponse(Call<Compte> call, Response<Compte> response) {
                if (response.isSuccessful()) {
                    showToast("Compte ajouté");
                    loadData("JSON");
                }
            }
            
            @Override
            public void onFailure(Call<Compte> call, Throwable t) {
                showToast("Erreur lors de l'ajout");
            }
        });
    }
    
    /**
     * Charge la liste des comptes depuis l'API REST dans le format spécifié.
     * Effectue un appel GET asynchrone et met à jour l'affichage avec les données reçues.
     * 
     * @param format Le format des données à récupérer ("JSON" ou "XML")
     */
    private void loadData(String format) {
        CompteRepository compteRepository = new CompteRepository(format);
        compteRepository.getAllCompte(new Callback<List<Compte>>() {
            @Override
            public void onResponse(Call<List<Compte>> call, Response<List<Compte>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Compte> comptes = response.body();
                    runOnUiThread(() -> adapter.updateData(comptes));
                }
            }
            
            @Override
            public void onFailure(Call<List<Compte>> call, Throwable t) {
                showToast("Erreur: " + t.getMessage());
            }
        });
    }
    
    /**
     * Callback appelé lorsque l'utilisateur clique sur le bouton de modification d'un compte.
     * Interface implémentée depuis CompteAdapter.OnUpdateClickListener.
     * 
     * @param compte Le compte à modifier
     */
    @Override
    public void onUpdateClick(Compte compte) {
        showUpdateCompteDialog(compte);
    }
    
    /**
     * Affiche un dialogue pour modifier les informations d'un compte existant.
     * Pré-remplit le formulaire avec les données actuelles du compte.
     * 
     * @param compte Le compte dont les informations doivent être modifiées
     */
    private void showUpdateCompteDialog(Compte compte) {
        AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_add_compte, null);
        
        EditText etSolde = dialogView.findViewById(R.id.etSolde);
        RadioGroup typeGroup = dialogView.findViewById(R.id.typeGroup);
        etSolde.setText(String.valueOf(compte.getSolde()));
        if (compte.getType().equalsIgnoreCase("COURANT")) {
            typeGroup.check(R.id.radioCourant);
        } else if (compte.getType().equalsIgnoreCase("EPARGNE")) {
            typeGroup.check(R.id.radioEpargne);
        }
        
        builder.setView(dialogView)
            .setTitle("Modifier un compte")
            .setPositiveButton("Modifier", (dialog, which) -> {
                String solde = etSolde.getText().toString();
                String type = typeGroup.getCheckedRadioButtonId() == R.id.radioCourant
                    ? "COURANT" : "EPARGNE";
                compte.setSolde(Double.parseDouble(solde));
                compte.setType(type);
                updateCompte(compte);
            })
            .setNegativeButton("Annuler", null);
        
        AlertDialog dialog = builder.create();
        dialog.show();
    }
    
    /**
     * Met à jour un compte existant via l'API REST.
     * Effectue un appel PUT asynchrone et recharge la liste en cas de succès.
     * 
     * @param compte L'objet Compte avec les nouvelles informations à enregistrer
     */
    private void updateCompte(Compte compte) {
        CompteRepository compteRepository = new CompteRepository("JSON");
        compteRepository.updateCompte(compte.getId(), compte, new Callback<Compte>() {
            @Override
            public void onResponse(Call<Compte> call, Response<Compte> response) {
                if (response.isSuccessful()) {
                    showToast("Compte modifié");
                    loadData("JSON");
                }
            }
            
            @Override
            public void onFailure(Call<Compte> call, Throwable t) {
                showToast("Erreur lors de la modification");
            }
        });
    }
    
    /**
     * Callback appelé lorsque l'utilisateur clique sur le bouton de suppression d'un compte.
     * Interface implémentée depuis CompteAdapter.OnDeleteClickListener.
     * 
     * @param compte Le compte à supprimer
     */
    @Override
    public void onDeleteClick(Compte compte) {
        showDeleteConfirmationDialog(compte);
    }
    
    /**
     * Affiche un dialogue de confirmation avant de supprimer un compte.
     * Demande à l'utilisateur de confirmer son choix pour éviter les suppressions accidentelles.
     * 
     * @param compte Le compte à supprimer si l'utilisateur confirme
     */
    private void showDeleteConfirmationDialog(Compte compte) {
        new AlertDialog.Builder(this)
            .setTitle("Confirmation")
            .setMessage("Voulez-vous vraiment supprimer ce compte ?")
            .setPositiveButton("Oui", (dialog, which) -> deleteCompte(compte))
            .setNegativeButton("Non", null)
            .show();
    }
    
    /**
     * Supprime un compte via l'API REST.
     * Effectue un appel DELETE asynchrone et recharge la liste en cas de succès.
     * 
     * @param compte Le compte à supprimer de la base de données
     */
    private void deleteCompte(Compte compte) {
        CompteRepository compteRepository = new CompteRepository("JSON");
        compteRepository.deleteCompte(compte.getId(), new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    showToast("Compte supprimé");
                    loadData("JSON");
                }
            }
            
            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                showToast("Erreur lors de la suppression");
            }
        });
    }
    
    /**
     * Affiche un message Toast à l'utilisateur sur le thread UI.
     * Utilisée pour donner un feedback visuel suite aux opérations CRUD.
     * 
     * @param message Le message à afficher dans le Toast
     */
    private void showToast(String message) {
        runOnUiThread(() -> Toast.makeText(MainActivity.this, message, Toast.LENGTH_LONG).show());
    }
}