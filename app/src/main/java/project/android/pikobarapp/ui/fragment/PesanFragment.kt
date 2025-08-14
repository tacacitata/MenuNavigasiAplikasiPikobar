package project.android.pikobarapp.ui.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import project.android.pikobarapp.data.model.IconType
import project.android.pikobarapp.data.model.Pesan
import project.android.pikobarapp.databinding.FragmentPesanBinding
import project.android.pikobarapp.ui.adapter.PesanAdapter

class PesanFragment : Fragment() {

    private var _binding: FragmentPesanBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPesanBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        val pesanList = listOf(
            Pesan(
                1,
                "Ini Ketentuan Takbiran dan Shalat Idul Fitri Kala Pandemi COVID-19",
                "Berikut terlampir infografis panduan pelaksanaan Takbir dan Shalat Idul Fitri 1441 H...",
                "Hari ini",
                isUnread = true
            ),
            Pesan(
                2,
                "Pagelaran Wayang Golek dengan dalang Dadan Sunandar S. - Putra Giriharja",
                "Bingung menghabiskan waktu #dirumahaja? Pemdaprov Jabar mengundang warga Jabar...",
                "Hari ini",
                isUnread = true
            ),
            Pesan(
                3,
                "🚀 Update Aplikasi PIKOBAR",
                "Telah tersedia versi terbaru aplikasi PIKOBAR. Segera unduh versi terbaru melalui Play Store.",
                "Kemarin",
                isUnread = false,
                iconType = IconType.DEFAULT
            ),
            Pesan(
                4,
                "Ikuti Survei Bantuan Sosial Provinsi Jawa Barat",
                "Telah tersedia versi terbaru aplikasi PIKOBAR. Segera unduh versi terbaru melalui Play Store.",
                "17 Nov 2020",
                isUnread = false
            )
        )

        val pesanAdapter = PesanAdapter(pesanList)
        binding.rvPesan.layoutManager = LinearLayoutManager(context)
        binding.rvPesan.adapter = pesanAdapter
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

