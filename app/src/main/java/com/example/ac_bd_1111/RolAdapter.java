package com.example.ac_bd_1111;

import android.view.LayoutInflater;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ac_bd_1111.R;
import com.example.ac_bd_1111.Rol;

import java.util.ArrayList;

public class RolAdapter extends RecyclerView.Adapter<RolAdapter.RolVH> {

    public interface RolActionListener {
        void onEditar(Rol rol);
        void onEliminar(Rol rol);
    }

    private final ArrayList<Rol> data;
    private final RolActionListener listener;

    public RolAdapter(ArrayList<Rol> data, RolActionListener listener) {
        this.data = data;
        this.listener = listener;
    }

    public void setItems(ArrayList<Rol> nuevos) {
        data.clear();
        data.addAll(nuevos);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public RolVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_rol, parent, false);
        return new RolVH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull RolVH h, int pos) {
        Rol r = data.get(pos);
        h.tvTitulo.setText(r.getNombre());
        h.tvSub.setText(r.getDescripcion() == null ? "" : r.getDescripcion());
        h.btnMore.setOnClickListener(v -> {
            PopupMenu m = new PopupMenu(v.getContext(), h.btnMore);
            MenuInflater inflater = m.getMenuInflater();
            inflater.inflate(R.menu.menu_item_rol, m.getMenu());
            m.setOnMenuItemClickListener(item -> {
                int id = item.getItemId();
                if (id == R.id.action_edit) { listener.onEditar(r); return true; }
                if (id == R.id.action_delete) { listener.onEliminar(r); return true; }
                return false;
            });
            m.show();
        });
        h.itemView.setOnClickListener(v -> listener.onEditar(r));
        h.itemView.setOnLongClickListener(v -> { listener.onEliminar(r); return true; });
    }

    @Override
    public int getItemCount() {
        return data.size();
    }

    static class RolVH extends RecyclerView.ViewHolder {
        TextView tvTitulo, tvSub;
        ImageButton btnMore;
        RolVH(@NonNull View itemView) {
            super(itemView);
            tvTitulo = itemView.findViewById(R.id.tvTituloRol);
            tvSub = itemView.findViewById(R.id.tvDescRol);
            btnMore = itemView.findViewById(R.id.btnMore);
        }
    }
}
