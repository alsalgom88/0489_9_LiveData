package com.example.livedata

import androidx.lifecycle.LiveData
import java.util.Random
import java.util.concurrent.Executors
import java.util.concurrent.ScheduledFuture
import java.util.concurrent.TimeUnit

/**
 * Classe Entrenador
 *
 * Aquesta classe actua com a MODEL dins de l'arquitectura MVVM.
 * Extén LiveData<String>, de manera que és ella mateixa qui emet les dades
 * i controla quan s'inicia i s'atura el flux d'informació.
 *
 * El valor emès és un String amb el format:
 *   "EJERCICI<número>:<repetició | CANVI>"
 *
 * Exemple:
 *   EJERCICI2:3
 *   EJERCICI2:2
 *   EJERCICI2:1
 *   EJERCICI2:CANVI
 */
class Entrenador : LiveData<String>() {

    // Generador de nombres aleatoris per escollir exercicis i repeticions
    private val random = Random()

    // Executor que permet executar tasques en segon pla de forma periòdica
    // En aquest cas, una sola tasca que s'executa cada segon
    private val scheduler = Executors.newSingleThreadScheduledExecutor()

    // Referència a la tasca programada
    // Es guarda per poder-la cancel·lar quan no hi hagi observadors actius
    private var tasca: ScheduledFuture<*>? = null

    /**
     * onActive()
     *
     * Aquest mètode es crida automàticament quan el LiveData
     * passa a tenir almenys un observador actiu.
     *
     * En el nostre cas:
     * - Quan el Fragment entra en estat STARTED/RESUMED
     * - Iniciem l'entrenament
     */
    override fun onActive() {
        super.onActive()
        iniciarEntrenament()
    }

    /**
     * onInactive()
     *
     * Aquest mètode es crida quan el LiveData
     * ja no té cap observador actiu.
     *
     * En el nostre cas:
     * - Quan el Fragment es tanca o passa a STOPPED
     * - Aturem l'entrenament per no consumir recursos
     */
    override fun onInactive() {
        super.onInactive()
        pararEntrenament()
    }

    /**
     * iniciarEntrenament()
     *
     * Programa una tasca que s'executa cada segon.
     * Aquesta tasca genera les ordres d'entrenament i les emet
     * mitjançant LiveData.
     */
    private fun iniciarEntrenament() {

        // Nombre de repeticions restants de l'exercici actual
        // Comença a -1 per forçar la inicialització al primer tick
        var repeticions = -1

        // Exercici actual (1, 2, 3 o 4)
        var exercici = 0

        // Programem una tasca que s'executa cada 1 segon
        tasca = scheduler.scheduleAtFixedRate({

            // Si no queden repeticions, inicialitzem un nou exercici
            if (repeticions < 0) {
                // Nombre de repeticions aleatori entre 3 i 5
                repeticions = random.nextInt(3) + 3

                // Exercici aleatori entre 1 i 4
                exercici = random.nextInt(4) + 1
            }

            // Construïm l'ordre en format String
            // Si les repeticions són 0, indiquem "CANVI"
            val ordre = "EJERCICI$exercici:" +
                    if (repeticions == 0) "CANVI" else repeticions

            /**
             * postValue()
             *
             * Com que aquest codi s'executa en un thread en segon pla,
             * utilitzem postValue() per enviar el valor de forma segura
             * al fil principal (UI thread).
             *
             * En ser una subclasse de LiveData, aquest accés és legal.
             */
            postValue(ordre)

            // Decrementem el comptador de repeticions
            repeticions--

        }, 0, 1, TimeUnit.SECONDS)
    }

    /**
     * pararEntrenament()
     *
     * Cancela la tasca programada si existeix.
     * Això evita que l'app continuï executant codi en segon pla
     * quan la vista ja no està activa.
     */
    private fun pararEntrenament() {
        tasca?.cancel(true)
    }
}
