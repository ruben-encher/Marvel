package edu.iesam.marvelapp.features.superheroes.presentation.adapter

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.navigationevent.findViewTreeNavigationEventDispatcherOwner
import androidx.recyclerview.widget.RecyclerView
import coil.load
import edu.iesam.marvelapp.R
import edu.iesam.marvelapp.core.extension.loadUrl
import edu.iesam.marvelapp.features.superheroes.domain.SuperHero

class SuperHeroListViewHolder (private val view: View) : RecyclerView.ViewHolder(view){

    fun bind(superHero : SuperHero){
        view.findViewById<TextView>(R.id.superhero_name).text = superHero.name
        view.findViewById<TextView>(R.id.superhero_slug).text = superHero.slug
        view.findViewById<ImageView>(R.id.superhero_image).loadUrl(superHero.urlImage)
    }

}