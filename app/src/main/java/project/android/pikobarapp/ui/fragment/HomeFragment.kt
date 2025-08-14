package project.android.pikobarapp.ui.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import project.android.pikobarapp.R
import project.android.pikobarapp.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val colorStateList = ContextCompat.getColorStateList(requireContext(), R.color.button_selector_tint)

        binding.btnJabarHariIni.backgroundTintList = colorStateList
        binding.btnInfoCovid.backgroundTintList = colorStateList
        if (savedInstanceState == null) {
            childFragmentManager.beginTransaction()
                .replace(R.id.home_fragment_container, HomeInfoFragment())
                .commit()
            binding.btnJabarHariIni.isSelected = true
            binding.btnInfoCovid.isSelected = false
        }

        binding.btnJabarHariIni.setOnClickListener {
            binding.btnJabarHariIni.isSelected = true
            binding.btnInfoCovid.isSelected = false

            childFragmentManager.beginTransaction()
                .replace(R.id.home_fragment_container, HomeInfoFragment())
                .setTransition(androidx.fragment.app.FragmentTransaction.TRANSIT_FRAGMENT_FADE)
                .commit()
        }

        binding.btnInfoCovid.setOnClickListener {
            binding.btnJabarHariIni.isSelected = false
            binding.btnInfoCovid.isSelected = true

            childFragmentManager.beginTransaction()
                .replace(R.id.home_fragment_container, HomeMainFragment())
                .setTransition(androidx.fragment.app.FragmentTransaction.TRANSIT_FRAGMENT_FADE)
                .commit()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

