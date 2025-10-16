package com.example.multimedia;

import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.fragment.app.Fragment;

public class AnimacionFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_animacion, container, false);

        ImageView imageMover = view.findViewById(R.id.imageMover);

        // Mover la imagen horizontalmente (x) de 0 a 500 píxeles y repetir infinitamente
        ObjectAnimator animator = ObjectAnimator.ofFloat(imageMover, "translationX", 0f, 500f);
        animator.setDuration(2000); // 2 segundos para ir de izquierda a derecha
        animator.setRepeatCount(ObjectAnimator.INFINITE); // repetir siempre
        animator.setRepeatMode(ObjectAnimator.REVERSE); // regresa al inicio
        animator.start();

        return view;
    }
}
