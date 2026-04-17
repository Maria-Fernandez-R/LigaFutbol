package com.maria.ligaapp.ui.teams

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.android.volley.Request
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.maria.ligaapp.R
import com.maria.ligaapp.adapter.TeamsAdapter
import com.maria.ligaapp.databinding.FragmentTeamsBinding
import com.maria.ligaapp.model.Team
import com.maria.ligaapp.utils.FavoritesManager
class TeamsFragment : Fragment(R.layout.fragment_teams) {

    private var _binding: FragmentTeamsBinding? = null
    private val binding get() = _binding!!

    private val teamsList = mutableListOf<Team>()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentTeamsBinding.bind(view)
        binding.rvTeams.layoutManager = LinearLayoutManager(requireContext())

        val leagueId = arguments?.getString("leagueId")

        if (leagueId.isNullOrEmpty()) {
            Toast.makeText(requireContext(), "No se recibió la liga", Toast.LENGTH_SHORT).show()
            return
        }

        loadTeams(leagueId)
    }

    private fun loadTeams(leagueId: String) {
        val url = "https://www.thesportsdb.com/api/v1/json/123/search_all_teams.php?id=$leagueId"
        val queue = Volley.newRequestQueue(requireContext())

        val request = JsonObjectRequest(
            Request.Method.GET,
            url,
            null,
            { response ->
                teamsList.clear()

                val teamsArray = response.optJSONArray("teams")
                if (teamsArray == null || teamsArray.length() == 0) {
                    Toast.makeText(requireContext(), "No hay equipos para esta liga", Toast.LENGTH_SHORT).show()
                    binding.rvTeams.adapter = TeamsAdapter(emptyList()) { }
                    return@JsonObjectRequest
                }

                for (i in 0 until teamsArray.length()) {
                    val obj = teamsArray.getJSONObject(i)

                    val idTeam = obj.optString("idTeam", "")
                    val strTeam = obj.optString("strTeam", "")
                    val strTeamBadge = obj.optString("strBadge", "")

                    if (idTeam.isNotEmpty() && strTeam.isNotEmpty()) {
                        val team = Team(
                            idTeam = idTeam,
                            strTeam = strTeam,
                            strTeamBadge = strTeamBadge
                        )
                        teamsList.add(team)
                    }
                }

                binding.rvTeams.adapter = TeamsAdapter(
                    teams = teamsList,
                    showFavoriteButton = true,
                    buttonText = "Añadir a favoritos"
                ) { team ->
                    val added = FavoritesManager.addFavorite(team)

                    val mensaje = if (added) {
                        "${team.strTeam} añadido a favoritos"
                    } else {
                        "${team.strTeam} ya está en favoritos"
                    }

                    Toast.makeText(
                        requireContext(),
                        mensaje,
                        Toast.LENGTH_SHORT
                    ).show()
                }
            },
            { error ->
                error.printStackTrace()
                Toast.makeText(
                    requireContext(),
                    "Error cargando equipos",
                    Toast.LENGTH_SHORT
                ).show()
            }
        )

        queue.add(request)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}