package com.example.tp3.ui.gallery;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tp3.ProductoAdapter;
import com.example.tp3.databinding.FragmentListarBinding;


public class ListarFragment extends Fragment {

    private FragmentListarBinding binding;
    private ListarViewModel mv;
    private ProductoAdapter adapter;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        binding = FragmentListarBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        mv = new ViewModelProvider(this).get(ListarViewModel.class);

        // Configuración del RecyclerView
        GridLayoutManager glm = new GridLayoutManager(getContext(), 2, RecyclerView.VERTICAL, false);
        binding.rvLista.setLayoutManager(glm);

        // Observar la lista
        mv.getLista().observe(getViewLifecycleOwner(), productos -> {
            if (adapter == null) {
                adapter = new ProductoAdapter(productos, getContext(), getLayoutInflater());
                binding.rvLista.setAdapter(adapter);
            }
        });

        mv.cargarLista();

        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
