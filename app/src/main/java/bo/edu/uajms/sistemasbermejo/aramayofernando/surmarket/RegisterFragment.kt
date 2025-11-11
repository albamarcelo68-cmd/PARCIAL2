package bo.edu.uajms.sistemasbermejo.aramayofernando.surmarket

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.navigation.findNavController

class RegisterFragment : Fragment() {
    //Variables de los controles
    private lateinit var ETXUser: EditText
    private lateinit var ETXEmail: EditText
    private lateinit var ETXPassword : EditText
    private lateinit var ETXName : EditText
    private lateinit var ETXPhone : EditText
    private lateinit var BTNRegister : Button

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_register, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initializeViews(view)
        configureEvents()
    }

    private fun initializeViews(view: View) {
        ETXUser = view.findViewById(R.id.etUsername)
        ETXEmail = view.findViewById(R.id.etEmail)
        ETXPassword = view.findViewById(R.id.etPassword)
        ETXName = view.findViewById(R.id.etFullName)
        ETXPhone = view.findViewById(R.id.etPhone)
        BTNRegister = view.findViewById(R.id.btnRegister)
    }

    private fun configureEvents() {
        BTNRegister.setOnClickListener() {
            var us = ETXUser.text.toString()
            var em = ETXEmail.text.toString()
            var pw = ETXPassword.text.toString()
            var na = ETXName.text.toString()
            var ph = ETXPhone.text.toString()
            if (!validate(us,em,pw,na,ph))
            {
                Toast.makeText(context,R.string.validationError, Toast.LENGTH_SHORT).show()
            }
            else
            {
                Toast.makeText(context,R.string.welcome, Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun validate(us: String, em: String, pw: String, na: String, ph: String): Boolean {
        var isCorrect = true

        if (us.isEmpty()) {
            ETXUser.error = getString(R.string.user_empty)
            isCorrect = false
        } else if (us.length < 5) {
            ETXUser.error = getString(R.string.user_too_short)
            isCorrect = false
        }else if (us.contains(" ")) {
            ETXUser.error = getString(R.string.user_no_spaces)
            isCorrect = false
        }else if (!us.matches(Regex("^[a-zA-Z0-9_]+$"))) {
            ETXUser.error = getString(R.string.user_invalid_chars)
            isCorrect = false
        }else {
            ETXUser.error = null
        }

        if (em.isEmpty()) {
            ETXEmail.error = getString(R.string.email_empty)
            isCorrect = false
        } else if (!em.matches(Regex("^[\\w.-]+@[a-zA-Z\\d.-]+\\.[a-zA-Z]{2,}$"))) {
            ETXEmail.error = getString(R.string.email_invalid_format)
            isCorrect = false
        } else {
            ETXEmail.error = null
        }

        if (pw.isEmpty()) {
            ETXPassword.error = getString(R.string.pw_empty)
            isCorrect = false
        } else if (pw.length < 8) {
            ETXPassword.error = getString(R.string.pw_too_short)
            isCorrect = false
        } else if (!pw.any { it.isUpperCase() }) {
            ETXPassword.error = getString(R.string.pw_no_uppercase)
            isCorrect = false
        } else if (!pw.any { it.isDigit() }) {
            ETXPassword.error = getString(R.string.pw_no_digit)
            isCorrect = false
        }else if (!pw.any { it in "!@#\$%^&*()_+-=[]{};':\"\\|,.<>/?" }) {
            ETXPassword.error = getString(R.string.pw_no_special)
            isCorrect = false
        } else {
            ETXPassword.error = null
        }

        if (na.isEmpty()) {
            ETXName.error = getString(R.string.name_empty)
            isCorrect = false
        } else if (na.length < 5) {
            ETXName.error = getString(R.string.name_too_short)
            isCorrect = false
        } else if (na.split(Regex("\\s+")).size < 2) {
            ETXName.error = getString(R.string.name_needs_surname)
            isCorrect = false
        } else if (!na.matches(Regex("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$"))) {
            ETXName.error = getString(R.string.name_invalid_chars)
            isCorrect = false
        } else {
            ETXName.error = null
        }

        if (ph.isEmpty()) {
            ETXPhone.error = getString(R.string.phone_empty)
            isCorrect = false
        } else if (ph.length < 8 || ph.length > 8) {
            ETXPhone.error = getString(R.string.phone_too_short)
            isCorrect = false
        } else if (!ph.all { it.isDigit() }) {
            ETXPhone.error = getString(R.string.phone_only_numbers)
            isCorrect = false
        } else {
            ETXPhone.error = null
        }

        return isCorrect
    }
}