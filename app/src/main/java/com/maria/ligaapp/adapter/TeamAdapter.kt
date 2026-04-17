package com.maria.ligaapp.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.maria.ligaapp.R
import com.maria.ligaapp.databinding.ItemTeamsBinding
import com.maria.ligaapp.model.Team

class TeamsAdapter(
    private var teams: List<Team>,
    private val showFavoriteButton: Boolean = true,
    private val buttonText: String = "Añadir a favoritos",
    private val onFavoriteClick: (Team) -> Unit
) : RecyclerView.Adapter<TeamsAdapter.TeamViewHolder>() {

    inner class TeamViewHolder(val binding: ItemTeamsBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TeamViewHolder {
        val binding = ItemTeamsBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return TeamViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TeamViewHolder, position: Int) {
        val team = teams[position]

        holder.binding.tvTeamName.text = team.strTeam

        Glide.with(holder.itemView.context)
            .load(team.strTeamBadge)
            .placeholder(R.drawable.ic_launcher_foreground)
            .error(R.drawable.ic_launcher_foreground)
            .into(holder.binding.imageViewTeam)

        if (showFavoriteButton) {
            holder.binding.buttonFavoritos.visibility = View.VISIBLE
            holder.binding.buttonFavoritos.text = buttonText
            holder.binding.buttonFavoritos.setOnClickListener {
                onFavoriteClick(team)
            }
        } else {
            holder.binding.buttonFavoritos.visibility = View.GONE
        }
    }

    override fun getItemCount(): Int = teams.size
}