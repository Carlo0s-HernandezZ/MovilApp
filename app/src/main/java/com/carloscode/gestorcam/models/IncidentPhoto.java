/*
 * Este modelo sirve para almacenar las fotos de los incidentes.
 * */
package com.carloscode.gestorcam.models;

import android.net.Uri;

public class IncidentPhoto {
    //Atributos
    private final Uri uri;
    private final String date;
    private final String description;

    //Constructor
    public IncidentPhoto(Uri uri, String date, String description) {
        this.uri = uri;
        this.date = date;
        this.description = description;
    }
    //metodos get para obtener los datos de la foto de incidente
    public Uri getUri() { return uri; }
    public String getDate() { return date; }
    public String getDescription() { return description; }
}