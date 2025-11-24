package com.carloscode.gestorcam.activities;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.carloscode.gestorcam.R;
import com.carloscode.gestorcam.models.IncidentPhoto;

import java.util.List;

public class IncidentHistoryAdapter extends RecyclerView.Adapter<IncidentHistoryAdapter.ViewHolder> {

    private List<IncidentPhoto> photoList;
    private Context context;

    // Constructor (se mantiene para que el código compile, aunque se omitió la documentación)
    public IncidentHistoryAdapter(Context context, List<IncidentPhoto> photoList) {
        this.context = context;
        this.photoList = photoList;
    }

    /**
     * @brief Crea un nuevo ViewHolder.
     *
     * Infla el layout XML de un elemento de lista (`item_incident_list`) y crea una instancia de ViewHolder,
     * la cual contiene las referencias a las vistas de un ítem.
     *
     * @param parent El ViewGroup al que se adjuntará la nueva View (el RecyclerView).
     * @param viewType Tipo de vista del nuevo View.
     * @return Una nueva instancia de ViewHolder.
     */
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_incident_list, parent, false);
        return new ViewHolder(view);
    }

    /**
     * @brief Vincula los datos con el ViewHolder en la posición especificada.
     *
     * Asigna el título secuencial, la fecha, carga la miniatura de la imagen con Glide
     * y configura un OnClickListener que llama a `showDetailDialog()` al hacer clic.
     *
     * @param holder El ViewHolder que se debe actualizar.
     * @param position La posición del elemento dentro del conjunto de datos.
     */
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        IncidentPhoto photo = photoList.get(position);

        holder.tvTitle.setText("Incidencia " + (position + 1));
        holder.tvDate.setText(photo.getDate());

        // Carga la miniatura de la imagen
        Glide.with(context)
                .load(photo.getUri())
                .centerCrop()
                .placeholder(R.drawable.ic_launcher_background)
                .into(holder.ivThumb);

        // Al clic, mostramos el diálogo con los datos REALES
        holder.itemView.setOnClickListener(v -> showDetailDialog(photo, position));
    }

    /**
     * @brief Muestra un diálogo emergente (`Dialog`) con los detalles completos del incidente.
     *
     * Configura el diálogo para ser transparente, carga la imagen completa y muestra la
     * descripción detallada del incidente, permitiendo al usuario cerrarlo.
     *
     * @param photo Objeto IncidentPhoto con los datos a mostrar.
     * @param position Posición del incidente en la lista (usada para generar el número de reporte).
     */
    private void showDetailDialog(IncidentPhoto photo, int position) {
        final Dialog dialog = new Dialog(context);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_incident_detail);

        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        }

        ImageView ivPhoto = dialog.findViewById(R.id.iv_dialog_photo);
        TextView tvDesc = dialog.findViewById(R.id.tv_dialog_description);
        Button btnClose = dialog.findViewById(R.id.btn_close_dialog);

        // Foto Grande: Carga la imagen en el diálogo
        Glide.with(context).load(photo.getUri()).into(ivPhoto);

        // Descripción con los datos
        String detalleCompleto = "Reporte #" + (position + 1) + "\n" +
                "Fecha: " + photo.getDate() + "\n\n" +
                "Detalles:\n" + photo.getDescription();

        tvDesc.setText(detalleCompleto);

        // Listener para cerrar el diálogo
        btnClose.setOnClickListener(v -> dialog.dismiss());
        dialog.show();
    }

    /**
     * @brief Devuelve el número total de elementos en el conjunto de datos.
     *
     * Este valor es utilizado por el RecyclerView para saber cuántos ítems debe dibujar.
     *
     * @return El tamaño de la lista de fotos de incidentes.
     */
    @Override
    public int getItemCount() {
        return photoList.size();
    }

    /**
     * @class ViewHolder
     * @brief Clase interna estática que mantiene las referencias a los componentes de la UI de un elemento de lista.
     */
    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivThumb;
        TextView tvTitle, tvDate;

        /**
         * @brief Constructor del ViewHolder.
         *
         * Se encarga de buscar y almacenar las referencias a los componentes de la interfaz de usuario
         * del layout `item_incident_list`.
         *
         * @param itemView La vista del elemento individual.
         */
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivThumb = itemView.findViewById(R.id.iv_incident_thumb);
            tvTitle = itemView.findViewById(R.id.tv_incident_title);
            tvDate = itemView.findViewById(R.id.tv_incident_date);
        }
    }
}