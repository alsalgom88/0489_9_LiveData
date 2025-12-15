package com.example.livedata

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.bumptech.glide.Glide
import com.example.livedata.databinding.FragmentEntrenadorBinding

/**
 * EntrenadorFragment
 *
 * Aquest Fragment actua com a VISTA dins de l'arquitectura MVVM.
 *
 * Responsabilitats de la Vista:
 * - Observar els LiveData exposats pel ViewModel
 * - Actualitzar la interfície gràfica (UI)
 * - NO conté lògica de negoci
 * - NO modifica directament les dades
 */
class EntrenadorFragment : Fragment() {

    /**
     * ViewBinding del Fragment.
     *
     * _binding és nullable perquè només és vàlid entre
     * onCreateView() i onDestroyView().
     *
     * binding és una propietat segura (!!) que només s'utilitza
     * quan la vista està creada.
     */
    private var _binding: FragmentEntrenadorBinding? = null
    private val binding get() = _binding!!

    /**
     * onCreateView()
     *
     * S'encarrega d'inflar el layout del Fragment utilitzant ViewBinding.
     * Aquí es crea la jerarquia de vistes.
     */
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Inicialitzem el ViewBinding a partir del layout fragment_entrenador.xml
        _binding = FragmentEntrenadorBinding.inflate(inflater, container, false)

        // Retornem l'arrel del layout perquè Android pugui mostrar-lo
        return binding.root
    }

    /**
     * onViewCreated()
     *
     * Es crida quan la vista ja està creada.
     * És el lloc adequat per:
     * - Inicialitzar el ViewModel
     * - Observar LiveData
     * - Preparar la lògica de presentació
     */
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Obtenim el ViewModel associat a aquest Fragment
        // El ViewModel sobreviu als canvis de configuració (rotació, etc.)
        val viewModel = ViewModelProvider(this)
            .get(EntrenadorViewModel::class.java)

        /**
         * Observació del LiveData de l'exercici
         *
         * Quan canvia la imatge de l'exercici, la Vista:
         * - rep el nou valor
         * - carrega la imatge utilitzant Glide
         *
         * viewLifecycleOwner assegura que només s'observa
         * mentre la vista del Fragment està activa.
         */
        viewModel.exerciciLiveData.observe(viewLifecycleOwner) { imatge ->
            Glide.with(this)
                .load(imatge)
                .into(binding.ivExercici)
        }

        /**
         * Observació del LiveData de la repetició
         *
         * Aquest LiveData emet:
         * - un número de repeticions
         * - o el text "CANVI"
         *
         * La Vista actualitza:
         * - el TextView de la repetició
         * - la visibilitat del missatge de canvi
         */
        viewModel.repeticioLiveData.observe(viewLifecycleOwner) { text ->
            // Mostrem el número de repeticions o el text rebut
            binding.tvRepeticio.text = text

            // Si el text és "CANVI", mostrem el missatge destacat
            binding.tvCanvi.visibility =
                if (text == "CANVI") View.VISIBLE else View.GONE
        }
    }

    /**
     * onDestroyView()
     *
     * Es crida quan la vista del Fragment es destrueix.
     * Aquí és OBLIGATORI posar el binding a null per:
     * - evitar memory leaks
     * - respectar el cicle de vida del Fragment
     */
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
