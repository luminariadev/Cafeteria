package lat.pam.myrecyclerviewdicoding

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SignUpActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign_up)

        val nameField = findViewById<EditText>(R.id.etName)
        val emailField = findViewById<EditText>(R.id.etEmail)
        val passwordField = findViewById<EditText>(R.id.etPassword)
        val confirmPasswordField = findViewById<EditText>(R.id.etConfirmPassword)
        val btnSignUp = findViewById<Button>(R.id.btnSignUp)
        val tvBackToSignIn = findViewById<TextView>(R.id.tvBackToSignIn)

        // Tombol daftar ditekan
        btnSignUp.setOnClickListener {
            val name = nameField.text.toString()
            val email = emailField.text.toString()
            val pass = passwordField.text.toString()
            val confirm = confirmPasswordField.text.toString()

            if (name.isEmpty() || email.isEmpty() || pass.isEmpty() || confirm.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            } else if (pass != confirm) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Sign Up successful!", Toast.LENGTH_SHORT).show()

                // Contoh: langsung pindah ke halaman Sign In
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
                finish()

            }
        }

        // Kembali ke halaman Sign In
        tvBackToSignIn.setOnClickListener {
            val intent = Intent(this, SignInActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
