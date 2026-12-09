package tn.isim.suiviabsences.ui;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import tn.isim.suiviabsences.data.entity.Absence;
import tn.isim.suiviabsences.databinding.ItemAbsenceBinding;

public class AbsenceAdapter extends ListAdapter<Absence, AbsenceAdapter.VH> {

    public interface OnLongClick { void onLongClick(Absence a); }

    private final OnLongClick listener;
    private final SimpleDateFormat format =
            new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());

    public AbsenceAdapter(OnLongClick listener) {
        super(DIFF);
        this.listener = listener;
    }

    private static final DiffUtil.ItemCallback<Absence> DIFF =
            new DiffUtil.ItemCallback<Absence>() {
                @Override
                public boolean areItemsTheSame(@NonNull Absence a, @NonNull Absence b) {
                    return a.id == b.id;
                }

                @Override
                public boolean areContentsTheSame(@NonNull Absence a, @NonNull Absence b) {
                    return a.date == b.date && a.justifiee == b.justifiee
                            && a.typeSeance.equals(b.typeSeance);
                }
            };

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(ItemAbsenceBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        Absence a = getItem(position);
        h.binding.textDate.setText(format.format(new Date(a.date)));
        h.binding.textType.setText(a.typeSeance);
        h.binding.getRoot().setOnLongClickListener(v -> {
            listener.onLongClick(a);
            return true;
        });
    }

    static class VH extends RecyclerView.ViewHolder {
        final ItemAbsenceBinding binding;
        VH(ItemAbsenceBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}