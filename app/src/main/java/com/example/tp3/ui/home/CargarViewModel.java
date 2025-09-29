package com.example.tp3.ui.home;

import static com.example.tp3.MainActivity.productos;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.tp3.modelo.Producto;

public class CargarViewModel extends ViewModel {

    private MutableLiveData<String> mMensaje;

    public CargarViewModel() {

    }

    public LiveData<String> getmMensaje() {
        if (mMensaje == null) {
            mMensaje = new MutableLiveData<>();

        }
        return mMensaje;

    }

    public void guardarProducto(String codigo, String descripcion, String precio) {
        if (codigo.isEmpty() || descripcion.isEmpty() || precio.isEmpty()) {
            mMensaje.setValue("Error: campos vacíos");
            return;
        }

        for (Producto p : productos) {
            if (p.getCodigo().equalsIgnoreCase(codigo)) {
                mMensaje.setValue("Error: código repetido");
                return;
            }
        }

        try {
            float precioFloat = Float.parseFloat(precio);
            Producto producto = new Producto(codigo, descripcion, precioFloat);
            productos.add(producto);
            mMensaje.setValue("Producto agregado correctamente");
        } catch (NumberFormatException e) {
            mMensaje.setValue("Error: precio inválido");
        }
    }


}