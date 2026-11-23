package com.example.rania_p3

import android.content.Intent
import android.os.Bundle
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.rania_p3.databinding.ActivitySplashBinding

// Mengikuti praktikum: Activity + Intent + SharedPreferences.
// Dua detik Splash menggunakan lifecycleScope + delay seperti ZIP Rania3TIA.
class SplashScreenActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySplashBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }
        binding.btnGetStarted.setOnClickListener { openNextPage() }
        lifecycleScope.launch {
            delay(2000)
            // Jika belum menekan Get Started, halaman akan berpindah otomatis.
            if (!isFinishing) openNextPage()
        }
    }

    private fun openNextPage() {
        if (isFinishing) return
        val prefs = getSharedPreferences("wellnest_pref", MODE_PRIVATE)
        // MATERI MINGGU INI 4: pertama kali lihat Tutorial; setelah itu Login.
        // Bila sudah login tetap langsung MainActivity seperti praktikum sebelumnya.
        val destination = if (prefs.getBoolean("isLogin", false)) {
            MainActivity::class.java
        } else if (!prefs.getBoolean("tutorialSeen", false)) {
            TutorialNourishActivity::class.java
        } else {
            LoginActivity::class.java
        }
        startActivity(Intent(this, destination))
        finish()
    }
}
