package com.example.rania_p3.ui

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.rania_p3.MainActivity
import com.example.rania_p3.TutorialNourishActivity
import com.example.rania_p3.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {
    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, state: Bundle?): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val prefs = requireContext().getSharedPreferences("wellnest_pref", Context.MODE_PRIVATE)
        val name = prefs.getString("username", "Naya").orEmpty()
        binding.profileName.text = "Hi, ${name.replaceFirstChar { it.uppercase() }} ♡"
        binding.profileLoginStatus.text = "Login status: Active • $name"
        // MATERI MINGGU INI 4: ulang tutorial dari Profile.
        binding.profileTutorial.setOnClickListener {
            startActivity(Intent(requireContext(), TutorialNourishActivity::class.java)
                .putExtra("fromMain", true))
        }
        binding.profileLogout.setOnClickListener { (requireActivity() as MainActivity).confirmLogout() }
    }
    override fun onDestroyView() { _binding = null; super.onDestroyView() }
}
