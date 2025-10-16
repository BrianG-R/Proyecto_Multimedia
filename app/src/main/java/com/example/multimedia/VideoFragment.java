package com.example.multimedia;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.net.Uri;
import android.widget.VideoView;
import android.widget.MediaController;

public class VideoFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_video, container, false);

        VideoView videoView = view.findViewById(R.id.videoView);
        Uri uri = Uri.parse("android.resource://" + requireContext().getPackageName() + "/" + R.raw.sample_video);
        videoView.setVideoURI(uri);
        MediaController mediaController = new MediaController(requireContext());
        mediaController.setAnchorView(videoView);     // anclar los controles al VideoView
        videoView.setMediaController(mediaController);
        videoView.start();

        return view;
    }
}