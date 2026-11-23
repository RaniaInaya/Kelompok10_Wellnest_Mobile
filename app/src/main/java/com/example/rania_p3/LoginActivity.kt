package com.example.rania_p3

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.rania_p3.databinding.ActivityLoginBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }
        val prefs = getSharedPreferences("wellnest_pref", MODE_PRIVATE)
        if (prefs.getBoolean("isLogin", false)) {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
            return
        }
        binding.editUsername.setText(prefs.getString("rememberedUsername", ""))
        binding.checkRemember.isChecked = prefs.getBoolean("rememberMe", true)
        binding.btnSignIn.setOnClickListener { checkLogin() }
        // Karena praktikum belum memakai server/registrasi, tombol kedua mengisi akun demo.
        binding.btnCreateAccount.text = "Use Demo Account"
        binding.btnCreateAccount.setOnClickListener {
            binding.editUsername.setText("naya")
            binding.editPassword.setText("wellnest123")
            Toast.makeText(this, "Akun demo telah diisi", Toast.LENGTH_SHORT).show()
        }
        binding.textForgot.setOnClickListener {
            MaterialAlertDialogBuilder(this)
                .setTitle("Demo Login")
                .setMessage("Username: naya\nPassword: wellnest123\nBelum terhubung ke server.")
                .setPositiveButton("OK", null)
                .show()
        }
    }

    private fun checkLogin() {
        val username = binding.editUsername.text?.toString()?.trim().orEmpty()
        val password = binding.editPassword.text?.toString().orEmpty()
        binding.usernameLayout.error = null
        binding.passwordLayout.error = null
        when {
            username.isEmpty() -> binding.usernameLayout.error = "Username wajib diisi"
            password.isEmpty() -> binding.passwordLayout.error = "Password wajib diisi"
            !username.equals("naya", ignoreCase = true) || password != "wellnest123" -> {
                binding.passwordLayout.error = "Username atau password salah"
                Toast.makeText(this, "Login gagal", Toast.LENGTH_SHORT).show()
            }
            else -> {
                // isLogin baru disimpan setelah autentikasi BERHASIL.
                getSharedPreferences("wellnest_pref", MODE_PRIVATE).edit()
                    .putBoolean("isLogin", true)
                    .putString("username", username)
                    .putBoolean("rememberMe", binding.checkRemember.isChecked)
                    .putString("rememberedUsername", if (binding.checkRemember.isChecked) username else "")
                    .apply()
                Toast.makeText(this, "Welcome to Wellnest!", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            }
        }
    }
}
