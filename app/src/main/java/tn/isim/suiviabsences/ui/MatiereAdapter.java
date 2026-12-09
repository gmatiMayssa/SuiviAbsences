package tn.isim.suiviabsences.ui;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import java.util.Locale;

import tn.isim.suiviabsences.R;
import tn.isim.suiviabsences.data.entity.MatiereAvecNb;
import tn.isim.suiviabsences.databinding.ItemMatiereBinding;

public class MatiereAdapter extends ListAdapter<MatiereAvecNb, MatiereAdapter.VH> {

    public interface OnClick { void onClick(MatiereAvecNb item); }

    private final OnClick listener;

    public MatiereAdapter(OnClick listener) {
        super(DIFF);
        this.listener = listener;
    }

    private static final DiffUtil.ItemCallback<MatiereAvecNb> DIFF =
            new DiffUtil.ItemCallback<MatiereAvecNb>() {
                @Override
                public boolean areItemsTheSame(@NonNull MatiereAvecNb a, @NonNull MatiereAvecNb b) {
                    return a.matiere.id == b.matiere.id;
                }

                @Override
                public boolean areContentsTheSame(@NonNull MatiereAvecNb a, @NonNull MatiereAvecNb b) {
                    return a.nbAbsences == b.nbAbsences
                            && a.matiere.nom.equals(b.matiere.nom)
                            && a.matiere.nombreSeances == b.matiere.nombreSeances
                            && a.matiere.seuil == b.matiere.seuil;
                }
            };

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(ItemMatiereBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        MatiereAvecNb item = getItem(position);
        h.binding.textNom.setText(item.matiere.nom);

        double taux = item.matiere.nombreSeances > 0
                ? item.nbAbsences * 100.0 / item.matiere.nombreSeances : 0;
        String t = String.format(Locale.getDefault(), "%.0f", taux);
        h.binding.textTaux.setText(h.binding.getRoot().getContext()
                .getString(R.string.taux_absence, t));

        int couleur = taux >= item.matiere.seuil ? R.color.alerte : R.color.ok;
        h.binding.textTaux.setTextColor(
                h.binding.getRoot().getContext().getColor(couleur));

        h.binding.getRoot().setOnClickListener(v -> listener.onClick(item));
    }

    static class VH extends RecyclerView.ViewHolder {
        final ItemMatiereBinding binding;
        VH(ItemMatiereBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}