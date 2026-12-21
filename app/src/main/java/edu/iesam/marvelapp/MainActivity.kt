package edu.iesam.marvelapp

import android.os.Bundle
import android.util.Log
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import edu.iesam.marvelapp.core.cache.AppCacheTTL
import edu.iesam.marvelapp.core.domain.ErrorApp
import edu.iesam.marvelapp.core.serialization.KotlinJsonSerializer
import edu.iesam.marvelapp.core.time.LocalAppTime
import edu.iesam.marvelapp.features.superheroes.data.SuperHeroDataRepository
import edu.iesam.marvelapp.features.superheroes.data.local.xml.SuperHeroXmlLocalDataSource
import edu.iesam.marvelapp.features.superheroes.data.remote.SuperHeroApiRemoteDataSource
import edu.iesam.marvelapp.features.superheroes.domain.GetSuperHeroesUseCase
import edu.iesam.marvelapp.features.superheroes.domain.SuperHero
import edu.iesam.marvelapp.features.superheroes.presentation.SuperHeroListViewModel
import edu.iesam.marvelapp.features.superheroes.presentation.adapter.SuperHeroAdapter

class MainActivity : AppCompatActivity() {

    lateinit var useCase: GetSuperHeroesUseCase
    private lateinit var rvSuperHeroes: RecyclerView
    private var adapterSuperHero = SuperHeroAdapter()

    private val viewModel: SuperHeroListViewModel by viewModels {
        SuperHeroListViewModel.factory(useCase)
    }

    /**
     * Ciclo de vida: Paso 1 OnCreate
     */

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        Log.d("MainActivity", "OnCreate")

        useCase =  GetSuperHeroesUseCase(
            SuperHeroDataRepository(
                SuperHeroXmlLocalDataSource(
                    this,
                    AppCacheTTL(this, LocalAppTime()),
                    KotlinJsonSerializer.create()),
                SuperHeroApiRemoteDataSource()
            )
        )

        initView()
        initObserver()
        viewModel.loadSuperHeroes()

        val errorApp: ErrorApp = ErrorApp.LocalData

    }

    private fun initView() {
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        // RecyclerView
        rvSuperHeroes = findViewById(R.id.superhero_list)
        rvSuperHeroes.layoutManager = LinearLayoutManager(this)
        rvSuperHeroes.adapter = adapterSuperHero
    }
    private fun initObserver() {
        viewModel.uiState.observe(this) { uiState ->
            Log.d("MainActivity", uiState.isLoading.toString())
            bind(uiState)
        }
    }


    // Se recoge la información del ViewModel.

    private fun bind (uiState: SuperHeroListViewModel.UiState){
        renderLoading(uiState.isLoading)
        renderError(uiState.error)
        uiState.superHeroes?.let { superHeroes ->
            if (superHeroes.isEmpty()){
                renderEmptySuperHeroList()
            }else{
                renderSuperHeroList(superHeroes)
            }
        }


    }

    private fun renderLoading(isLoading: Boolean) {

        //Crear un fichero SharedPreferences para verlo
//        val xml = SuperHeroXmlLocalDataSource(this)
//        xml.save(mutableListOf(
//            SuperHero("1", "Superman", "super-man", "https://man"),
//            SuperHero("2", "Batman", "bat-man", "https://woman"),
//            SuperHero("3", "SuperDog", "super-dog", "https://dog")))
//
//        val superHero = xml.findById("2")
//        Log.d(MainActivity::class.java.simpleName, superHero.toString())
    }
    private fun renderError(errorApp: ErrorApp?) {
        errorApp?.let {
            when(it) {
                ErrorApp.Internet -> TODO()
                ErrorApp.LocalData -> TODO()
                ErrorApp.RemoteData -> TODO()
                ErrorApp.Unknown -> TODO()
            }
        }
    }

    private fun renderEmptySuperHeroList() {

    }
    private fun renderSuperHeroList(superHero: List<SuperHero>) {
        this.adapterSuperHero.submitList(superHero)
    }
}