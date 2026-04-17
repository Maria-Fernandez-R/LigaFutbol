package com.maria.ligaapp

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import com.maria.ligaapp.databinding.ActivityMainBinding
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private var currentDestinationId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController

        navController.addOnDestinationChangedListener { _, destination, _ ->

            currentDestinationId = destination.id
            invalidateOptionsMenu()

            when (destination.id) {
                R.id.authFragment -> binding.toolbar.title = "Iniciar sesión"
                R.id.registerFragment -> binding.toolbar.title = "Registro"
                R.id.homeFragment -> binding.toolbar.title = "Ligas de fútbol"
                R.id.teamsFragment -> binding.toolbar.title = "Equipos"
                R.id.favoritesFragment -> binding.toolbar.title = "Favoritos"
            }
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_home, menu)

        when (currentDestinationId) {

            R.id.homeFragment -> {
                menu?.findItem(R.id.menu_home)?.isVisible = false
            }

            R.id.favoritesFragment -> {
                menu?.findItem(R.id.menu_favorites)?.isVisible = false
            }

            R.id.authFragment -> {
                menu?.findItem(R.id.menu_home)?.isVisible = false
                menu?.findItem(R.id.menu_favorites)?.isVisible = false
                menu?.findItem(R.id.menu_exit)?.isVisible = false
            }
        }

        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController

        when (item.itemId) {
            R.id.menu_home -> {
                navController.navigate(R.id.homeFragment)
                return true
            }

            R.id.menu_favorites -> {
                navController.navigate(R.id.favoritesFragment)
                return true
            }

            R.id.menu_exit -> {
                FirebaseAuth.getInstance().signOut()
                navController.navigate(R.id.authFragment)
                return true
            }
        }

        return super.onOptionsItemSelected(item)
    }

    override fun onSupportNavigateUp(): Boolean {
        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController
        return navController.navigateUp() || super.onSupportNavigateUp()
    }
}