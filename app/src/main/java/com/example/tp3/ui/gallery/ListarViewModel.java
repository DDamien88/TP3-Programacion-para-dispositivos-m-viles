package com.example.tp3.ui.gallery;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.tp3.MainActivity;
import com.example.tp3.modelo.Producto;

import java.util.Comparator;
import java.util.List;

public class ListarViewModel extends AndroidViewModel {

    private MutableLiveData<List<Producto>> mListaMutable;


    public ListarViewModel(@NonNull Application application) {
        super(application);
    }


    public LiveData<List<Producto>> getLista() {
        if (mListaMutable == null) {
            mListaMutable = new MutableLiveData<>();
        }
        return mListaMutable;
    }


    public void cargarLista() {
        MainActivity.productos.sort(new Comparator<Producto>() {
            @Override
            public int compare(Producto o1, Producto o2) {
                return o1.getDescripcion().compareToIgnoreCase(o2.getDescripcion());
            }
        });
        mListaMutable.setValue(MainActivity.productos);
    }
}