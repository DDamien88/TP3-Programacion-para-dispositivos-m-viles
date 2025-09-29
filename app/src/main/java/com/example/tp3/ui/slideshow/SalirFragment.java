package com.example.tp3.ui.slideshow;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.tp3.R;

public class SalirFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View root = inflater.inflate(R.layout.fragment_salir, container, false);

        new AlertDialog.Builder(getContext())
                .setTitle("Salir")
                .setMessage("¿Seguro que querés cerrar la aplicación?")
                .setPositiveButton("Sí", (dialog, which) -> {
                    requireActivity().finishAffinity(); // cierra la app
                })
                .setNegativeButton("Cancelar", null)
                .show();

        return root;
    }
}
