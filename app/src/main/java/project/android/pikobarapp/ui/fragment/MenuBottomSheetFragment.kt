package project.android.pikobarapp.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.GridLayoutManager
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import project.android.pikobarapp.R
import project.android.pikobarapp.data.model.MenuGridItem
import project.android.pikobarapp.databinding.BottomSheetMenuBinding
import project.android.pikobarapp.ui.adapter.MenuGridAdapter

class MenuBottomSheetFragment : BottomSheetDialogFragment() {

    private var _binding: BottomSheetMenuBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = BottomSheetMenuBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupGrids()
        setupToggle()
    }

    private fun setupGrids() {
        val pusatLayananItems = listOf(
            MenuGridItem(R.drawable.ic_data_covid, "Data\nCOVID-19"),
            MenuGridItem(R.drawable.ic_informasi_vaksinasi, "Informasi\nVaksinasi"),
            MenuGridItem(R.drawable.ic_ketersediaan_bed, "Ketersiaan\nBed RS"),
            MenuGridItem(R.drawable.ic_hotline, "Hotline\nPikobar"),
            MenuGridItem(R.drawable.ic_nomor_darurat, "Nomor\nDarurat"),
            MenuGridItem(R.drawable.ic_bantuan_sosial, "Bantuan\nSosial"),
            MenuGridItem(R.drawable.ic_isolasi_mandiri, "Isolasi\nMandiri"),
            MenuGridItem(R.drawable.ic_cari_oksigen, "Cari\nOksigen")
        )

        val menuLainnyaItems = listOf(
            MenuGridItem(R.drawable.ic_daftar_tes, "Daftar\nTes Masif"),
            MenuGridItem(R.drawable.ic_periksa_mandiri, "Periksa\nMandiri"),
            MenuGridItem(R.drawable.ic_tanya_jawab, "Tanya\nJawab"),
            MenuGridItem(R.drawable.ic_permohonan_logistik, "Permohonan\nLogistik"),
            MenuGridItem(R.drawable.ic_survei, "Survei\nPikobar"),
            MenuGridItem(R.drawable.ic_donasi, "Donasi\nCovid-19"),
            MenuGridItem(R.drawable.ic_saber_hoax, "Saber\nHoax"),
            MenuGridItem(R.drawable.ic_daftar_relawan, "Daftar\nRelawan")
        )

        binding.rvPusatLayanan.layoutManager = GridLayoutManager(context, 4)
        binding.rvPusatLayanan.adapter = MenuGridAdapter(pusatLayananItems)

        binding.rvMenuLainnya.layoutManager = GridLayoutManager(context, 4)
        binding.rvMenuLainnya.adapter = MenuGridAdapter(menuLainnyaItems)
    }

    private fun setupToggle() {
        binding.headerMenuLainnya.setOnClickListener {
            if (binding.rvMenuLainnya.visibility == View.VISIBLE) {
                // Ciutkan (collapse)
                binding.rvMenuLainnya.visibility = View.GONE
                binding.ivToggleMenuLainnya.setImageResource(R.drawable.ic_arrow_down)
            } else {
                // Ekspansi (expand)
                binding.rvMenuLainnya.visibility = View.VISIBLE
                binding.ivToggleMenuLainnya.setImageResource(R.drawable.ic_arrow_up)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        const val TAG = "MenuBottomSheetFragment"
    }
}
