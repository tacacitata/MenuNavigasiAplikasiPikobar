package project.android.pikobarapp.ui.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import project.android.pikobarapp.databinding.FragmentHomeMainBinding
import project.android.pikobarapp.ui.adapter.ContentData
import project.android.pikobarapp.ui.adapter.ContentType
import project.android.pikobarapp.ui.adapter.ContentCardAdapter
import androidx.recyclerview.widget.LinearLayoutManager

class HomeMainFragment : Fragment() {

    private var _binding: FragmentHomeMainBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeMainBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerViews()
    }

    private fun setupRecyclerViews() {
        val infoList = listOf(
            ContentData("Cuci Masker Kain Dengan Benar", "Hari Ini", "Baru", "", ContentType.INFO),
            ContentData("Ventilasi Udara Baik, Cegah Covid19", "Kemarin", null, "", ContentType.INFO),
            ContentData("Mandi Membuat Badan Saya Sehat", "Kemarin", null, "", ContentType.INFO),
            ContentData("Mandi Membuat Badan Saya Sehat", "Kemarin", null, "", ContentType.INFO),
            ContentData("Mandi Membuat Badan Saya Sehat", "Kemarin", null, "", ContentType.INFO)
            // ...
        )
        val beritaList = listOf(
            ContentData("Ridwan Kamil Tinjau Vaksinasi Massal Depok", "Hari Ini", "Baru", "", ContentType.BERITA),
            ContentData("Inovasi Jabar Tingkatkan Pelacakan Kontak", "Kemarin", null, "", ContentType.BERITA)
            // ...
        )
        val videoList = listOf(
            ContentData("Laporan Mingguan Penanganan COVID-19", "Hari Ini", "Baru", "", ContentType.VIDEO)
            //...
        )
        val dokumenList = listOf(
            ContentData("Keputusan Gubernur Jawa Barat Nomor 443...", "5 Okt 2020", null, "", ContentType.DOKUMEN)
            // ...
        )

        // Setup Info Praktikal
        binding.rvInfoPraktikal.layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
        binding.rvInfoPraktikal.adapter = ContentCardAdapter(infoList)

        // Setup Berita
        binding.rvBerita.layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
        binding.rvBerita.adapter = ContentCardAdapter(beritaList)

        // Setup Video
        binding.rvVideo.layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
        binding.rvVideo.adapter = ContentCardAdapter(videoList)

        // Setup Dokumen
        binding.rvDokumen.layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
        binding.rvDokumen.adapter = ContentCardAdapter(dokumenList)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

