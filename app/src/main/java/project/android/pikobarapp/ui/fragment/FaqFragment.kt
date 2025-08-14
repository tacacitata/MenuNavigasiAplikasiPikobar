package project.android.pikobarapp.ui.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import project.android.pikobarapp.data.model.FaqItem
import project.android.pikobarapp.databinding.FragmentFaqBinding
import project.android.pikobarapp.ui.adapter.FaqAdapter

class FaqFragment : Fragment() {

    private var _binding: FragmentFaqBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFaqBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        val faqList = mutableListOf(
            FaqItem(
                question = "Apa itu Novel Coronavirus (2019-nCoV)?",
                answer = "Novel coronavirus (2019-nCoV) adalah jenis baru coronavirus yang belum pernah diidentifikasi sebelumnya pada manusia. Coronavirus merupakan keluarga besar virus yang menyebabkan penyakit pada manusia dan hewan. Pada manusia menyebabkan penyakit mulai flu biasa hingga penyakit yang serius seperti Middle East Respiratory Syndrome (MERS) dan Sindrom Pernapasan Akut Berat/ Severe Acute Respiratory Syndrome (SARS).\n\nPada 11 Februari 2020, World Health Organization (WHO) mengumumkan nama penyakit yang disebabkan 2019-nCoV, yaitu Coronavirus Disease (COVID-19).",
                isExpanded = true
            ),
            FaqItem(
                question = "Bagaimana cara mencegah penularan COVID-19?",
                answer = "Cara paling efektif untuk mencegah penularan adalah dengan menghindari kontak langsung dengan virus. Biasakan mencuci tangan dengan sabun dan air mengalir secara rutin, hindari menyentuh area wajah seperti mata, hidung, dan mulut, serta jaga jarak fisik dengan orang lain."
            ),
            FaqItem(
                question = "Apa saja gejala COVID-19?",
                answer = "Gejala yang sering muncul meliputi demam ≥38°C, batuk kering, dan kesulitan bernapas. Jika seseorang mengalami gejala tersebut dan dalam 14 hari sebelumnya bepergian ke wilayah terdampak atau melakukan kontak erat dengan pasien COVID-19, maka perlu dilakukan pemeriksaan lebih lanjut."
            ),
            FaqItem(
                question = "Seberapa bahaya COVID-19 ini?",
                answer = "COVID-19 dapat menimbulkan gejala ringan seperti flu biasa—pilek, sakit tenggorokan, batuk, dan demam. Sekitar 80% penderita bisa sembuh tanpa memerlukan perawatan khusus. Namun, sekitar 1 dari 6 orang bisa mengalami kondisi serius, seperti pneumonia atau gangguan pernapasan berat."
            )
        )

        val adapter = FaqAdapter(faqList)
        binding.rvFaq.layoutManager = LinearLayoutManager(context)
        binding.rvFaq.adapter = adapter
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

