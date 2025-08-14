package project.android.pikobarapp.ui.activity

import android.os.Bundle

import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import project.android.pikobarapp.R
import project.android.pikobarapp.databinding.ActivityMainBinding
import project.android.pikobarapp.ui.fragment.MenuBottomSheetFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment_activity_main) as NavHostFragment
        navController = navHostFragment.navController

        binding.navView.setupWithNavController(navController)

        binding.fabMenu.setOnClickListener {
            val menuBottomSheet = MenuBottomSheetFragment()
            menuBottomSheet.show(supportFragmentManager, menuBottomSheet.tag)
        }

        setupNotificationBadge()
    }

    private fun setupNotificationBadge() {
        val badge = binding.navView.getOrCreateBadge(R.id.navigation_pesan)
        badge.isVisible = true
    }
}

//Nama: Rucita
//NIM: 10122199
//Kelas: PA3