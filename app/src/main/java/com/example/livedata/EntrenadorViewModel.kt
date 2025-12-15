package com.example.livedata

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.map
import androidx.lifecycle.switchMap

/**
 * EntrenadorViewModel
 *
 * Aquesta classe actua com a VIEWMODEL dins de l'arquitectura MVVM.
 *
 * Responsabilitats del ViewModel:
 * - Conté la lògica de presentació
 * - Transforma les dades del Model (Entrenador)
 * - Exposa dades llestes per ser mostrades per la Vista
 * - NO coneix ni modifica la UI directament
 */
class EntrenadorViewModel(application: Application) :
    AndroidViewModel(application) {

    /**
     * Model de l'aplicació.
     *
     * Entrenador és una subclasse de LiveData<String>,
     * per tant ja emet dades de forma reactiva.
     */
    private val entrenador = Entrenador()

    /**
     * LiveData que conté l'identificador de la imatge de l'exercici.
     * Aquest valor serà observat directament pel Fragment.
     */
    val exerciciLiveData: LiveData<Int>

    /**
     * LiveData que conté el text de la repetició o el missatge "CANVI".
     * També és observat pel Fragment.
     */
    val repeticioLiveData: LiveData<String>

    /**
     * Bloc d'inicialització del ViewModel.
     *
     * Aquí és on es fan les transformacions dels LiveData
     * utilitzant map() i switchMap().
     */
    init {

        /**
         * Transformació de l'ordre en imatge d'exercici.
         *
         * - Observem el LiveData del Model (Entrenador)
         * - Rebem un String del tipus: "EJERCICI2:3"
         * - Extraiem la part de l'exercici
         * - La convertim en un identificador de drawable
         *
         * switchMap s'utilitza perquè retornem un altre LiveData.
         */
        exerciciLiveData = entrenador.switchMap { ordre ->

            // Extraiem el nom de l'exercici (abans dels dos punts)
            val exercici = ordre.split(":")[0]

            // Convertim el nom de l'exercici en un recurs drawable
            val imatge = when (exercici) {
                "EJERCICI1" -> R.drawable.e1
                "EJERCICI2" -> R.drawable.e2
                "EJERCICI3" -> R.drawable.e3
                else -> R.drawable.e4
            }

            // Retornem un nou LiveData amb la imatge corresponent
            MutableLiveData(imatge)
        }

        /**
         * Transformació de l'ordre en repetició.
         *
         * - Observem el mateix LiveData del Model
         * - Ens quedem amb la part després dels dos punts
         * - Retornem directament el valor transformat
         *
         * map() és suficient perquè no cal retornar un LiveData nou,
         * només transformar el valor.
         */
        repeticioLiveData = entrenador.map { ordre ->
            ordre.split(":")[1]
        }
    }
}
