package com.maria.ligaapp.ui.favorites

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.maria.ligaapp.R
import com.maria.ligaapp.adapter.TeamsAdapter
import com.maria.ligaapp.databinding.FragmentFavoritesBinding
import com.maria.ligaapp.utils.FavoritesManager

class FavoritesFragment : Fragment(R.layout.fragment_favorites) {

    private var _binding: FragmentFavoritesBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentFavoritesBinding.bind(view)

        binding.rvFavorites.layoutManager = LinearLayoutManager(requireContext())

        val favorites = FavoritesManager.getFavorites()

        binding.rvFavorites.adapter = TeamsAdapter(
            teams = favorites,
            showFavoriteButton = false
        ) { }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}