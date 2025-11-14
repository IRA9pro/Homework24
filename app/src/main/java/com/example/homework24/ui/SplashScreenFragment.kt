package com.example.homework24.ui

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.homework24.R
import com.example.homework24.data.local.Pref

class SplashScreenFragment : Fragment() {

    private lateinit var pref: Pref

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        pref = Pref(requireContext())
        return inflater.inflate(R.layout.fragment_splash_screen, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val navController = findNavController()

        Handler(Looper.getMainLooper()).postDelayed({
            if (pref.isIntroShown())
                navController.navigate(R.id.action_splashScreenFragment_to_mainFragment)
            else {
                pref.setIntroShown()
                navController.navigate(R.id.action_splashScreenFragment_to_introductionFragment)
            }
        }, 1500)
    }
}