package com.maria.ligaapp.ui.home

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.android.volley.Request
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.maria.ligaapp.R
import com.maria.ligaapp.adapter.LeagueAdapter
import com.maria.ligaapp.databinding.FragmentHomeBinding
import com.maria.ligaapp.model.League

class HomeFragment : Fragment(R.layout.fragment_home) {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val leaguesList = mutableListOf<League>()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentHomeBinding.bind(view)

        binding.rvLeagues.layoutManager = LinearLayoutManager(requireContext())

        loadLeagues()
    }

    private fun loadLeagues() {
        val url = "https://www.thesportsdb.com/api/v1/json/123/all_leagues.php"
        val queue = Volley.newRequestQueue(requireContext())

        val request = JsonObjectRequest(
            Request.Method.GET,
            url,
            null,
            { response ->
                val leaguesArray = response.getJSONArray("leagues")
                leaguesList.clear()

                for (i in 0 until leaguesArray.length()) {
                    val obj = leaguesArray.getJSONObject(i)

                    val league = League(
                        idLeague = obj.getString("idLeague"),
                        strLeague = obj.getString("strLeague"),
                        strSport = obj.getString("strSport")
                    )

                    if (league.strSport == "Soccer") {
                        leaguesList.add(league)
                    }
                }

                binding.rvLeagues.adapter = LeagueAdapter(leaguesList) { league ->

                    val bundle = Bundle().apply {
                        putString("leagueId", league.idLeague)
                        putString("leagueName", league.strLeague)
                    }

                    findNavController().navigate(R.id.teamsFragment, bundle)
                }
            },
            { error ->
                error.printStackTrace()
            }
        )

        queue.add(request)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}