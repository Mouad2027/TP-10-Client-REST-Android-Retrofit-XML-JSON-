package ma.projet.restclient.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import ma.projet.restclient.R;
import ma.projet.restclient.entities.Compte;

import java.util.ArrayList;
import java.util.List;

/**
 * Adaptateur RecyclerView pour afficher la liste des comptes bancaires.
 * Cette classe gère la création et la liaison des vues pour chaque compte
 * et implémente les callbacks pour les actions de suppression et modification.
 * 
 * Pattern utilisé : ViewHolder pattern pour optimiser les performances du RecyclerView.
 * 
 * @author Goaichi Mouad
 * @version 1.0
 * @since 2025
 * @see CompteViewHolder
 * @see Compte
 */
public class CompteAdapter extends RecyclerView.Adapter<CompteAdapter.CompteViewHolder> {
    
    /**
     * Interface de callback pour gérer les clics sur le bouton de suppression.
     */
    public interface OnDeleteClickListener {
        /**
         * Méthode appelée lors d'un clic sur le bouton supprimer.
         * @param compte Le compte à supprimer
         */
        void onDeleteClick(Compte compte);
    }
    
    /**
     * Interface de callback pour gérer les clics sur le bouton de modification.
     */
    public interface OnUpdateClickListener {
        /**
         * Méthode appelée lors d'un clic sur le bouton modifier.
         * @param compte Le compte à modifier
         */
        void onUpdateClick(Compte compte);
    }
    
    /** Liste des comptes à afficher */
    private List<Compte> comptes;
    
    /** Listener pour les suppressions */
    private OnDeleteClickListener onDeleteClickListener;
    
    /** Listener pour les modifications */
    private OnUpdateClickListener onUpdateClickListener;
    
    /**
     * Constructeur de l'adaptateur avec les listeners pour les actions.
     * 
     * @param onDeleteClickListener Listener pour gérer les suppressions
     * @param onUpdateClickListener Listener pour gérer les modifications
     */
    public CompteAdapter(OnDeleteClickListener onDeleteClickListener, OnUpdateClickListener onUpdateClickListener) {
        this.comptes = new ArrayList<>();
        this.onDeleteClickListener = onDeleteClickListener;
        this.onUpdateClickListener = onUpdateClickListener;
    }
    
    /**
     * Crée une nouvelle instance de ViewHolder lors de la création d'une vue.
     * Appelée par le RecyclerView quand il a besoin d'un nouveau ViewHolder.
     * 
     * @param parent Le ViewGroup parent dans lequel la nouvelle vue sera ajoutée
     * @param viewType Le type de vue (non utilisé ici car tous les items sont identiques)
     * @return Une nouvelle instance de CompteViewHolder contenant la vue créée
     */
    @NonNull @Override
    public CompteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
            .inflate(R.layout.item_compte, parent, false);
        return new CompteViewHolder(view);
    }
    
    /**
     * Lie les données d'un compte à un ViewHolder existant.
     * Appelée pour afficher les données à une position spécifiée.
     * 
     * @param holder Le ViewHolder qui doit être mis à jour avec les nouvelles données
     * @param position La position de l'item dans l'ensemble de données
     */
    @Override
    public void onBindViewHolder(@NonNull CompteViewHolder holder, int position) {
        Compte compte = comptes.get(position);
        holder.bind(compte);
    }
    
    /**
     * Retourne le nombre total d'items dans l'adaptateur.
     * 
     * @return Le nombre de comptes dans la liste
     */
    @Override
    public int getItemCount() {
        return comptes.size;
    }
    
    /**
     * Met à jour la liste complète des comptes et rafraîchit l'affichage.
     * Efface d'abord la liste existante puis ajoute les nouveaux comptes.
     * 
     * @param newComptes La nouvelle liste de comptes à afficher
     */
    public void updateData(List<Compte> newComptes) {
        this.comptes.clear();
        this.comptes.addAll(newComptes);
        notifyDataSetChanged();
    }
    
    /**
     * ViewHolder pour recycler les vues des items du RecyclerView.
     * Conserve les références aux vues pour éviter les appels répétés à findViewById.
     * 
     * @author Goaichi Mouad
     */
    /**
     * ViewHolder pour recycler les vues des items du RecyclerView.
     * Conserve les références aux vues pour éviter les appels répétés à findViewById.
     * 
     * @author Goaichi Mouad
     */
    class CompteViewHolder extends RecyclerView.ViewHolder {
        /** TextView pour afficher l'ID du compte */
        private TextView tvId, tvSolde, tvType, tvDate;
        
        /** Boutons pour les actions de suppression et modification */
        private View btnDelete, btnUpdate;
        
        /**
         * Constructeur du ViewHolder qui initialise les références aux vues.
         * 
         * @param itemView La vue racine de l'item
         */
        public CompteViewHolder(@NonNull View itemView) {
            super(itemView);
            tvId = itemView.findViewById(R.id.tvId);
            tvSolde = itemView.findViewById(R.id.tvSolde);
            tvType = itemView.findViewById(R.id.tvType);
            tvDate = itemView.findViewById(R.id.tvDate);
            btnDelete = itemView.findViewById(R.id.btnDelete);
            btnUpdate = itemView.findViewById(R.id.btnEdit);
        }
        
        /**
         * Lie les données d'un compte aux vues de l'item.
         * Configure également les listeners pour les boutons d'action.
         * 
         * @param compte L'objet Compte contenant les données à afficher
         */
        public void bind(Compte compte) {
            if (compte == null) return;

            tvId.setText("ID: " + (compte.getId() != null ? compte.getId() : "N/A"));
            tvSolde.setText(String.format("Solde: %.2f", compte.getSolde()));
            tvType.setText("Type: " + (compte.getType() != null ? compte.getType() : "N/A"));
            tvDate.setText("Date: " + (compte.getDateCreation() != null ? compte.getDateCreation() : "N/A"));

            // Configuration du listener pour le bouton de suppression
            btnDelete.setOnClickListener(v -> {
                if (onDeleteClickListener != null) {
                    onDeleteClickListener.onDeleteClick(compte);
                }
            });
            
            // Configuration du listener pour le bouton de modification
            btnUpdate.setOnClickListener(v -> {
                if (onUpdateClickListener != null) {
                    onUpdateClickListener.onUpdateClick(compte);
                }
            });
        }
    }
}