package com.example.rania_p3

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.rania_p3.databinding.ActivityTutorialGrowBinding

// MATERI MINGGU INI 4: Tutorial 3 (Grow)
// Mengikuti praktikum: satu Activity, satu XML, ViewBinding, Intent dan setOnClickListener.
class TutorialGrowActivity : AppCompatActivity() {
    private lateinit var binding: ActivityTutorialGrowBinding
    private var fromMain = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTutorialGrowBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Menghindari isi tutorial tertutup status bar atau tombol navigasi sistem.
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        fromMain = intent.getBooleanExtra("fromMain", false)
        binding.tutorialSkip.setOnClickListener { selesaiTutorial() }
        binding.tutorialBack.setOnClickListener {
            val kembali = Intent(this, TutorialMoveActivity::class.java)
            kembali.putExtra("fromMain", fromMain)
            startActivity(kembali)
            finish()
        }
        binding.tutorialNext.setOnClickListener { selesaiTutorial() }
    }

    // SharedPreferences: pengguna sudah menyelesaikan atau melewati tutorial.
    private fun selesaiTutorial() {
        val prefs = getSharedPreferences("wellnest_pref", MODE_PRIVATE)
        prefs.edit().putBoolean("tutorialSeen", true).apply()

        val tujuan = if (fromMain) MainActivity::class.java else LoginActivity::class.java
        val pindah = Intent(this, tujuan)
        // Bersihkan layar Tutorial lama dari riwayat agar tombol Back tidak kembali ke tutorial.
        pindah.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
        startActivity(pindah)
        finish()
    }
}
