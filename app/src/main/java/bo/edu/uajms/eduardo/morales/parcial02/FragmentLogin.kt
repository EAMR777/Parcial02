package bo.edu.uajms.eduardo.morales.parcial02

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.navigation.fragment.findNavController

private const val PREFS_NAME = "users_prefs"
private const val KEY_USER = "registered_user"
private const val KEY_PASS = "registered_pass"

class FragmentLogin : Fragment() {

    private lateinit var ETXUser: EditText
    private lateinit var ETXPassword: EditText
    private lateinit var TXVPasswordRecover: TextView
    private lateinit var BTNLogin: Button
    private lateinit var BTNRegister: Button

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_login, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initializeViews(view)
        configureEvents()
    }

    private fun initializeViews(view: View) {
        ETXUser = view.findViewById(R.id.ETXUser)
        ETXPassword = view.findViewById(R.id.ETXPassword)
        TXVPasswordRecover = view.findViewById(R.id.TXVPasswordRecover)
        BTNLogin = view.findViewById(R.id.BTNLogin)
        BTNRegister = view.findViewById(R.id.BTNRegister)
    }

    private fun configureEvents() {
        TXVPasswordRecover.setOnClickListener {
            findNavController().navigate(R.id.fragmentRecoverPassword)
        }

        BTNLogin.setOnClickListener {
            initSession()
        }

        BTNRegister.setOnClickListener {
            findNavController().navigate(R.id.registerFragment)
        }
    }

    private fun initSession() {
        val us = ETXUser.text.toString()
        val pw = ETXPassword.text.toString()

        if (!validateCredentials(us, pw)) {
            Toast.makeText(context, R.string.validationError, Toast.LENGTH_SHORT).show()
            return
        }

        if (verifyCredentials(us, pw)) {
            findNavController().navigate(R.id.userProfileFragment)
        } else {
            Toast.makeText(context, R.string.wrongUserOrPassword, Toast.LENGTH_SHORT).show()
        }
    }

    private fun validateCredentials(us: String, pw: String): Boolean {
        var isCorrect = true
        if (us.isEmpty()) {
            ETXUser.error = getString(R.string.userError)
            isCorrect = false
        } else {
            ETXUser.error = null
        }
        if (pw.isEmpty()) {
            ETXPassword.error = getString(R.string.PasswordError)
            isCorrect = false
        } else {
            ETXPassword.error = null
        }
        return isCorrect
    }

    private fun verifyCredentials(us: String, pw: String): Boolean {
        val prefs = requireActivity().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val savedUser = prefs.getString(KEY_USER, null)
        val savedPass = prefs.getString(KEY_PASS, null)
        return us == savedUser && pw == savedPass
    }
}

