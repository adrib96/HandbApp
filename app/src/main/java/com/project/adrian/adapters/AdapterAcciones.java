package com.project.adrian.adapters;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.project.adrian.entities.Accion;
import com.project.adrian.handbapp.R;

import java.util.List;

public class AdapterAcciones extends ArrayAdapter<Accion> {

    private String nombreRival = "Rival";

    public AdapterAcciones(@NonNull Context context, int resource, @NonNull Accion[] objects) {
        super(context, resource, objects);
    }

    public AdapterAcciones(@NonNull Context context, int resource, @NonNull List<Accion> objects) {
        super(context, resource, objects);
    }

    public void setNombreRival(String nombreRival) {
        this.nombreRival = nombreRival;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        Accion a = getItem(position);
        View v = LayoutInflater.from(getContext()).inflate(R.layout.list_accion, parent, false);

        TextView tvSeparador = v.findViewById(R.id.tv_separador);
        LinearLayout layoutLocal = v.findViewById(R.id.layout_local);
        LinearLayout layoutVisitante = v.findViewById(R.id.layout_visitante);
        TextView tvMinuto = v.findViewById(R.id.tv_minuto);

        TextView tvLocalNombre = v.findViewById(R.id.tv_local_nombre);
        ImageView ivLocalIcono = v.findViewById(R.id.iv_local_icono);

        ImageView ivVisitanteIcono = v.findViewById(R.id.iv_visitante_icono);
        TextView tvVisitanteNombre = v.findViewById(R.id.tv_visitante_nombre);

        String min = a.getMinuto();
        if (min == null || min.isEmpty()) {
            min = "00:00";
        }
        tvMinuto.setText(min);

        // Separadores de Parte
        tvSeparador.setVisibility(View.GONE);
        if (position == 0) {
            tvSeparador.setVisibility(View.VISIBLE);
            tvSeparador.setText("1ª Parte");
        } else {
            Accion anterior = getItem(position - 1);
            if (!isSegundaParte(anterior.getMinuto()) && isSegundaParte(a.getMinuto())) {
                tvSeparador.setVisibility(View.VISIBLE);
                tvSeparador.setText("2ª Parte");
            }
        }

        // Default: hide both
        layoutLocal.setVisibility(View.GONE);
        layoutVisitante.setVisibility(View.GONE);

        // Determine which side to show
        boolean showOnLocalSide = a.isLocal();
        if (a.getCodigo() == 6) {
            showOnLocalSide = !a.isLocal();
        }

        if (showOnLocalSide) {
            layoutLocal.setVisibility(View.VISIBLE);
            setupAction(a, tvLocalNombre, ivLocalIcono);
        } else {
            layoutVisitante.setVisibility(View.VISIBLE);
            setupAction(a, tvVisitanteNombre, ivVisitanteIcono);
        }

        return v;
    }

    private boolean isSegundaParte(String minuto) {
        if (minuto == null || minuto.isEmpty()) return false;
        try {
            String[] parts = minuto.split(":");
            int mins = Integer.parseInt(parts[0]);
            int secs = parts.length > 1 ? Integer.parseInt(parts[1]) : 0;
            
            // Segunda parte es estrictamente DESPUÉS de 30:00
            // 30:00 sigue siendo primera parte (fin del periodo)
            if (mins > 30) return true;
            if (mins == 30 && secs > 0) return true;
            
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    private void setupAction(Accion a, TextView tvNombre, ImageView ivIcono) {
        String nombre = (a.getCodigo() == 6) ? nombreRival : (a.getJugador() != null ? a.getJugador().getNombre() : "");
        tvNombre.setText(nombre);

        switch (a.getCodigo()) {
            case 1:
                ivIcono.setImageResource(a.isLocal() ? R.drawable.gol_local : R.drawable.gol_visitante);
                break;
            case 2:
                ivIcono.setImageResource(R.drawable.amarilla);
                break;
            case 3:
                ivIcono.setImageResource(R.drawable.dosmin);
                break;
            case 4:
                ivIcono.setImageResource(R.drawable.roja);
                break;
            case 6:
                ivIcono.setImageResource(a.isLocal() ? R.drawable.gol_visitante : R.drawable.gol_local);
                break;
        }
    }

    @Override
    public int getViewTypeCount() {
        return 1;
    }

    @Override
    public int getItemViewType(int position) {
        return 0;
    }
}
