package com.example.ejercicio5;

import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class ProjectAdapters extends RecyclerView.Adapter<ProjectAdapters.ProjectViewHolder> {

    private Project[] projects;

    public ProjectAdapters(Project[] projects) {
        this.projects = projects;
    }


    @NonNull
    @Override
    public ProjectViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {




        return null;
    }

    @Override
    public void onBindViewHolder(@NonNull ProjectViewHolder holder, int position) {

    }

    @Override
    public int getItemCount() {
        return projects.length;
    }

    static class ProjectViewHolder extends RecyclerView.ViewHolder{

        public ProjectViewHolder(@NonNull View itemView) {
            super(itemView);
        }
    }






}
