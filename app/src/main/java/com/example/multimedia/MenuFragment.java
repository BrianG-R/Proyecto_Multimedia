package com.example.multimedia;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

public class MenuFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_menu, container, false);

        Button btnImagen = view.findViewById(R.id.btnImagen);
        Button btnVideo = view.findViewById(R.id.btnVideo);
        Button btnAudio = view.findViewById(R.id.btnAudio);
        Button btnAnimacion = view.findViewById(R.id.btnAnimacion);

        btnImagen.setOnClickListener(v ->
                getParentFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, new ImagenFragment())
                        .addToBackStack(null)
                        .commit());

        btnVideo.setOnClickListener(v ->
                getParentFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, new VideoFragment())
                        .addToBackStack(null)
                        .commit());

        btnAudio.setOnClickListener(v ->
                getParentFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, new AudioFragment())
                        .addToBackStack(null)
                        .commit());

        btnAnimacion.setOnClickListener(v ->
                getParentFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, new AnimacionFragment())
                        .addToBackStack(null)
                        .commit());

        return view;
    }
}