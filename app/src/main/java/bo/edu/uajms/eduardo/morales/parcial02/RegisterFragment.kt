package bo.edu.uajms.eduardo.morales.parcial02

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.navigation.fragment.findNavController

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"
private const val PREFS_NAME = "users_prefs"
private const val KEY_USER = "registered_user"
private const val KEY_PASS = "registered_pass"

class RegisterFragment : Fragment() {
    private var param1: String? = null
    private var param2: String? = null

    private lateinit var ETXUser: EditText
    private lateinit var ETXPassword: EditText
    private lateinit var BTNAccept: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_register, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        ETXUser = view.findViewById(R.id.ETXUser)
        ETXPassword = view.findViewById(R.id.ETXPassword)
        BTNAccept = view.findViewById(R.id.BTNAceptar)

        BTNAccept.setOnClickListener {
            validateAndProceed()
        }
    }

    private fun validateAndProceed() {
        val username = ETXUser.text.toString().trim()
        val password = ETXPassword.text.toString()

        ETXUser.error = null
        ETXPassword.error = null

        var valid = true

        if (username.isEmpty()) {
            ETXUser.error = "No puede estar vacío"
            valid = false
        }

        if (password.isEmpty()) {
            ETXPassword.error = "No puede estar vacío"
            valid = false
        }

        val usernameRegex = Regex("^[A-Za-z0-9_]+$")
        if (!username.matches(usernameRegex)) {
            ETXUser.error = "Solo letras, números y guion bajo. Sin espacios"
            valid = false
        }

        if (!valid) {
            Toast.makeText(requireContext(), "Corrige los campos marcados", Toast.LENGTH_SHORT).show()
            return
        }


        val prefs = requireActivity().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit()
            .putString(KEY_USER, username)
            .putString(KEY_PASS, password)
            .apply()

        Toast.makeText(requireContext(), "Registro guardado. Ahora puedes iniciar sesión.", Toast.LENGTH_SHORT).show()


        findNavController().popBackStack()
    }

    companion object {
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            RegisterFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}
