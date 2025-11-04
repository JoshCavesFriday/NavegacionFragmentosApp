package com.example.navegacionfragmentosapp

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.navigation.findNavController
import androidx.navigation.ui.setupWithNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val navController = findNavController(R.id.nav_host_fragment)
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_nav)
        bottomNav.setupWithNavController(navController)
    }
}

class ListaFragment : Fragment(R.layout.item_lista) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recycler = view.findViewById<RecyclerView>(R.id.recyclerView)
        recycler.layoutManager = LinearLayoutManager(context)
        recycler.adapter = CustomAdapter(getItems())
    }

    private fun getItems(): List<ItemData> = listOf(
        ItemData("Elemento 1", R.drawable.ic_home),
        ItemData("Elemento 2", R.drawable.ic_gallery),
        ItemData("Elemento 3", R.drawable.ic_list)
    )
}

class ImagenFragment : Fragment(R.layout.fragment_imagen)

class TextoFragment : Fragment(R.layout.fragment_texto)

