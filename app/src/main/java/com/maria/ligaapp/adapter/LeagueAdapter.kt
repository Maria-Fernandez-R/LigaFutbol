package com.maria.ligaapp.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.maria.ligaapp.databinding.ItemLeagueBinding
import com.maria.ligaapp.model.League

class LeagueAdapter(
    private var leagues: List<League>,
    private val onLeagueClick: (League) -> Unit
) : RecyclerView.Adapter<LeagueAdapter.LeagueViewHolder>() {

    inner class LeagueViewHolder(val binding: ItemLeagueBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LeagueViewHolder {
        val binding = ItemLeagueBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return LeagueViewHolder(binding)
    }

    override fun onBindViewHolder(holder: LeagueViewHolder, position: Int) {
        val league = leagues[position]
        holder.binding.tvLeagueName.text = league.strLeague

        holder.itemView.setOnClickListener {
            onLeagueClick(league)
        }
    }

    override fun getItemCount(): Int = leagues.size
}