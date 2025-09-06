package com.example.wallet

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.google.android.material.tabs.TabLayout
import com.google.android.material.bottomnavigation.BottomNavigationView

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // Inicializar el TabLayout
        val tabLayout = findViewById<TabLayout>(R.id.tab_layout)
        tabLayout.addTab(tabLayout.newTab().setText(getString(R.string.daily)))
        tabLayout.addTab(tabLayout.newTab().setText(getString(R.string.calendar)))
        tabLayout.addTab(tabLayout.newTab().setText(getString(R.string.monthly)))
        tabLayout.addTab(tabLayout.newTab().setText(getString(R.string.total)))
        tabLayout.addTab(tabLayout.newTab().setText(getString(R.string.note)))

        tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab?) {
                tab?.let {
                    Toast.makeText(this@HomeActivity, "Pestaña seleccionada: ${it.text}", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onTabUnselected(tab: TabLayout.Tab?) {
            }

            override fun onTabReselected(tab: TabLayout.Tab?) {

            }
        })

        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottom_navigation)

        // Listener para la BottomNavigationView
        bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_transactions -> {
                    Toast.makeText(this, "Navegación: Transacciones", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.navigation_statistics -> {
                    Toast.makeText(this, "Navegación: Estadísticas", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.navigation_accounts -> {
                    Toast.makeText(this, "Navegación: Cuentas", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.navigation_more -> {
                    Toast.makeText(this, "Navegación: Más", Toast.LENGTH_SHORT).show()
                    true
                }
                else -> false
            }
        }

        // Listener para el Floating Action Button
        val fabAdd = findViewById<com.google.android.material.floatingactionbutton.FloatingActionButton>(R.id.fab_add)
        fabAdd.setOnClickListener {
            Toast.makeText(this, "¡Agregar nuevo elemento!", Toast.LENGTH_SHORT).show()
        }
    }
}
