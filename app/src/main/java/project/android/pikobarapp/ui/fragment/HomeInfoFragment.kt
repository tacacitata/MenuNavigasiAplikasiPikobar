package project.android.pikobarapp.ui.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.google.android.material.tabs.TabLayoutMediator
import project.android.pikobarapp.R
import project.android.pikobarapp.databinding.FragmentHomeInfoBinding
import project.android.pikobarapp.ui.adapter.BannerAdapter
import project.android.pikobarapp.ui.adapter.BannerData

class HomeInfoFragment : Fragment() {

    private var _binding: FragmentHomeInfoBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeInfoBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupViewPager()
    }

    private fun setupViewPager() {
        val bannerItems = listOf(
            BannerData("Level kewaspadaan Jabar kini mengikuti zonasi.", "Lihat Peta", R.color.banner_yellow, R.drawable.ic_woman_placeholder),
                BannerData("Vaksinasi dan Perannya dalam Menahan Penyebaran Penyakit.", "Info Vaksin", R.color.banner_blue, R.drawable.ic_vaccine_placeholder),
            BannerData("Ingat untuk Selalu Melaksanakan 3M di Setiap Tempat.", "Lihat Panduan", R.color.banner_green, R.drawable.ic_mask_placeholder)
        )

        val bannerAdapter = BannerAdapter(bannerItems)

        binding.viewPagerBanner.adapter = bannerAdapter

        TabLayoutMediator(binding.tabLayoutDots, binding.viewPagerBanner) { tab, position ->
        }.attach()
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

