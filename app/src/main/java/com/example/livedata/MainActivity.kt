package com.example.livedata

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

/**
 * MainActivity
 *
 * Aquesta Activity actua com a CONTENIDOR de l'aplicació.
 *
 * Responsabilitats:
 * - Carregar el layout principal (activity_main.xml)
 * - Allotjar el NavHostFragment
 *
 * IMPORTANT:
 * - No conté lògica de negoci
 * - No interactua directament amb LiveData
 * - No gestiona dades ni UI específica
 *
 * Seguint el patró MVVM, la lògica es reparteix així:
 * - Model: Entrenador
 * - ViewModel: EntrenadorViewModel
 * - Vista: EntrenadorFragment
 *
 * La MainActivity només fa de punt d'entrada a l'app.
 */
class MainActivity : AppCompatActivity() {

    /**
     * onCreate()
     *
     * Mètode del cicle de vida que es crida quan l'Activity es crea.
     * Aquí s'inicialitza la interfície gràfica principal.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Assignem el layout activity_main.xml a aquesta Activity
        // Aquest layout conté el NavHostFragment
        setContentView(R.layout.activity_main)
    }
}
