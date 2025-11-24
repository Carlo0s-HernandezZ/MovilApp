package com.carloscode.gestorcam.activities;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
//import com.bumptech.glide.Glide;
import com.carloscode.gestorcam.R;
import com.carloscode.gestorcam.models.IncidentPhoto;

import java.util.List;

public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.ViewHolder> {

    private List<IncidentPhoto> photoList;
    private Context context;

    // Constructor (se mantiene para que el código compile, aunque se omitió la documentación)
    public HistoryAdapter(Context context, List<IncidentPhoto> photoList) {
        this.context = context;
        this.photoList = photoList;
    }

    /**
     * @brief Crea un nuevo ViewHolder.
     *
     * Se llama cuando el RecyclerView necesita un nuevo objeto ViewHolder para representar un elemento.
     * Infla el layout XML (`item_history_photo`) y lo retorna envuelto en un ViewHolder.
     *
     * @param parent El ViewGroup al que se adjuntará la nueva View (el RecyclerView).
     * @param viewType Tipo de vista del nuevo View.
     * @return Una nueva instancia de ViewHolder.
     */
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_history_photo, parent, false);
        return new ViewHolder(view);
    }

    /**
     * @brief Vincula los datos con el ViewHolder en la posición especificada.
     *
     * Rellena los componentes de la vista (ImageView y TextView) con los datos del
     * objeto IncidentPhoto correspondiente a la posición actual.
     * 1. Establece la fecha.
     * 2. Usa Glide para cargar la imagen asíncronamente.
     * 3. Configura un OnClickListener para abrir la imagen en pantalla completa.
     *
     * @param holder El ViewHolder que se debe actualizar con los datos.
     * @param position La posición del elemento dentro del conjunto de datos del adaptador.
     */
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        IncidentPhoto photo = photoList.get(position);

        // 1. Ponemos la fecha REAL que viene del modelo
        holder.tvDate.setText(photo.getDate());

        // 2. Cargamos la imagen con Glide
        Glide.with(context)
                .load(photo.getUri())
                .centerCrop()
                .placeholder(R.drawable.ic_launcher_background)
                .into(holder.ivThumb);

        // 3. Click para abrir pantalla completa
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, ImageViewerActivity.class);
            intent.putExtra("image_uri", photo.getUri().toString());
            context.startActivity(intent);
        });
    }

    /**
     * @brief Devuelve el número total de elementos en el conjunto de datos.
     *
     * Este valor es crucial para que el RecyclerView sepa cuántos elementos debe mostrar.
     *
     * @return El tamaño de la lista de fotos de incidentes.
     */
    @Override
    public int getItemCount() {
        return photoList.size();
    }

    /**
     * @class ViewHolder
     * @brief Clase interna estática que mantiene las referencias a las vistas de un solo elemento de la lista.
     */
    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivThumb;
        TextView tvDate;

        /**
         * @brief Constructor del ViewHolder.
         *
         * Se encarga de buscar y almacenar las referencias a los componentes de la interfaz de usuario.
         *
         * @param itemView La vista del elemento individual.
         */
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivThumb = itemView.findViewById(R.id.iv_history_thumb);
            tvDate = itemView.findViewById(R.id.tv_history_date);
        }
    }
}