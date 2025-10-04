package com.example.viajando;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.VideoView;
import android.widget.MediaController;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import java.util.List;

public class SliderCiudadAdapter extends RecyclerView.Adapter<SliderCiudadAdapter.SliderViewHolder> {

    private List<Object> elementos;
    private Context context;

    public SliderCiudadAdapter(Context context, List<Object> elementos) {
        this.context = context;
        this.elementos = elementos;
    }

    @NonNull
    @Override
    public SliderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_slider_ciudad, parent, false);
        return new SliderViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SliderViewHolder holder, int position) {
        Object actual = elementos.get(position);

        holder.imgSlider.setVisibility(View.GONE);
        holder.videoSlider.setVisibility(View.GONE);

        if (actual instanceof String) {
            String valor = (String) actual;
            // Es video desde raw (android.resource)
            if (valor.startsWith("android.resource://") || valor.endsWith(".mp4")) {
                holder.videoSlider.setVisibility(View.VISIBLE);
                holder.videoSlider.setVideoURI(Uri.parse(valor));
                MediaController mediaController = new MediaController(context);
                holder.videoSlider.setMediaController(mediaController);
                mediaController.setAnchorView(holder.videoSlider);
                holder.videoSlider.seekTo(100);
            } else {
                // Es imagen URL
                holder.imgSlider.setVisibility(View.VISIBLE);
                Glide.with(context).load(valor).into(holder.imgSlider);
            }
        } else if (actual instanceof Integer) {
            // Es imagen drawable local
            holder.imgSlider.setVisibility(View.VISIBLE);
            Glide.with(context).load((Integer) actual).into(holder.imgSlider);
        }
    }

    @Override
    public int getItemCount() {
        return elementos.size();
    }

    public static class SliderViewHolder extends RecyclerView.ViewHolder {
        ImageView imgSlider;
        VideoView videoSlider;

        public SliderViewHolder(@NonNull View itemView) {
            super(itemView);
            imgSlider = itemView.findViewById(R.id.imgSlider);
            videoSlider = itemView.findViewById(R.id.videoSlider);
        }
    }
}
