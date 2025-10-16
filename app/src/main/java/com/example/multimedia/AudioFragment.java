package com.example.multimedia;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.media.MediaPlayer;
import android.widget.TextView;
import android.widget.Button;



public class AudioFragment extends Fragment {
    private MediaPlayer player;
    private TextView tvEstado;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_audio, container, false);

        tvEstado = view.findViewById(R.id.tvEstado);
        Button btnPlay = view.findViewById(R.id.btnPlay);
        Button btnPause = view.findViewById(R.id.btnPause);

        // Crear MediaPlayer con tu audio
        player = MediaPlayer.create(requireContext(), R.raw.sample_audio);

        // Botón Play
        btnPlay.setOnClickListener(v -> {
            if (!player.isPlaying()) {
                player.start();
                tvEstado.setText("Reproduciendo audio...");
            }
        });

        // Botón Pause
        btnPause.setOnClickListener(v -> {
            if (player.isPlaying()) {
                player.pause();
                tvEstado.setText("Audio pausado");
            }
        });

        return view;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (player != null) {
            player.release();
            player = null;
        }
    }
}