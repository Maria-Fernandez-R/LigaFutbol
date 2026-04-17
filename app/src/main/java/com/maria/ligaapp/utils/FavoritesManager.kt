package com.maria.ligaapp.utils

import com.maria.ligaapp.model.Team

object FavoritesManager {

    private val favoriteTeams = mutableListOf<Team>()

    fun addFavorite(team: Team): Boolean {
        if (!favoriteTeams.any { it.idTeam == team.idTeam }) {
            favoriteTeams.add(team)
            return true
        }
        return false // ya existía
    }

    fun getFavorites(): List<Team> {
        return favoriteTeams
    }
}