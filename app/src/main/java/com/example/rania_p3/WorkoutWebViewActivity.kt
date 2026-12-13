package com.example.rania_p3

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.rania_p3.databinding.ActivityWorkoutWebViewBinding

class WorkoutWebViewActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWorkoutWebViewBinding

    private var currentUrl = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityWorkoutWebViewBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(
            binding.root
        ) { view, insets ->

            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )

            view.setPadding(
                bars.left,
                bars.top,
                bars.right,
                bars.bottom
            )

            insets
        }

        val workoutTitle = intent
            .getStringExtra("workoutTitle")
            .orEmpty()
            .ifBlank { "Workout" }

        binding.tvTutorialTitle.text =
            "Tutorial $workoutTitle"

        binding.webViewTutorial.settings.apply {
            javaScriptEnabled = true
            domStorageEnabled = true
        }

        binding.webViewTutorial.webViewClient =
            object : WebViewClient() {

                override fun onPageStarted(
                    view: WebView?,
                    url: String?,
                    favicon: android.graphics.Bitmap?
                ) {
                    binding.progressTutorial.visibility =
                        View.VISIBLE
                }

                override fun onPageFinished(
                    view: WebView?,
                    url: String?
                ) {
                    binding.progressTutorial.visibility =
                        View.GONE
                }

                override fun onReceivedError(
                    view: WebView?,
                    request: WebResourceRequest?,
                    error: WebResourceError?
                ) {
                    if (request?.isForMainFrame == true) {
                        binding.progressTutorial.visibility =
                            View.GONE

                        Toast.makeText(
                            this@WorkoutWebViewActivity,
                            "Halaman gagal dimuat. Coba buka di browser.",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }

                override fun shouldOverrideUrlLoading(
                    view: WebView?,
                    request: WebResourceRequest?
                ): Boolean {
                    val uri = request?.url ?: return false

                    if (uri.scheme == "https") {
                        return false
                    }

                    return true
                }
            }

        binding.btnTutorialArticle.setOnClickListener {
            openTutorial(getArticleUrl(workoutTitle))
        }

        binding.btnTutorialYoutube.setOnClickListener {

            val query = Uri.encode(
                "$workoutTitle exercise tutorial for beginners"
            )

            val youtubeUrl =
                "https://www.youtube.com/results?search_query=$query"

            openTutorial(youtubeUrl)
        }

        binding.btnOpenBrowser.setOnClickListener {
            openExternalBrowser()
        }

        binding.btnBackTutorial.setOnClickListener {
            finish()
        }

        onBackPressedDispatcher.addCallback(
            this,
            object : OnBackPressedCallback(true) {
                override fun handleOnBackPressed() {
                    if (binding.webViewTutorial.canGoBack()) {
                        binding.webViewTutorial.goBack()
                    } else {
                        finish()
                    }
                }
            }
        )

        openTutorial(getArticleUrl(workoutTitle))
    }

    private fun getArticleUrl(workoutTitle: String): String {
        return when (workoutTitle) {

            "Morning Stretch",
            "Yoga for Relaxation",
            "Evening Cooldown" ->
                "https://www.nhs.uk/live-well/exercise/flexibility-exercises/"

            "Home Workout",
            "Full Body Workout" ->
                "https://www.nhs.uk/live-well/exercise/strength-exercises/"

            "Walking Time",
            "Dance Cardio" ->
                "https://www.nhs.uk/better-health/get-active/how-to-be-more-active/"

            else ->
                "https://www.nhs.uk/live-well/exercise/how-to-improve-strength-flexibility/"
        }
    }

    private fun openTutorial(url: String) {
        currentUrl = url
        binding.webViewTutorial.loadUrl(url)
    }

    private fun openExternalBrowser() {
        if (currentUrl.isBlank()) return

        try {
            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse(currentUrl)
            )
            startActivity(intent)

        } catch (e: ActivityNotFoundException) {
            Toast.makeText(
                this,
                "Tidak ditemukan aplikasi browser",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    override fun onDestroy() {
        binding.webViewTutorial.apply {
            stopLoading()
            destroy()
        }
        super.onDestroy()
    }
}
