package project.android.pikobarapp.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import project.android.pikobarapp.R
import project.android.pikobarapp.data.model.IconType
import project.android.pikobarapp.data.model.Pesan
import project.android.pikobarapp.databinding.ItemPesanBinding

class PesanAdapter(private val pesanList: List<Pesan>) :
    RecyclerView.Adapter<PesanAdapter.PesanViewHolder>() {

    inner class PesanViewHolder(private val binding: ItemPesanBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(pesan: Pesan) {
            binding.tvPesanTitle.text = pesan.title
            binding.tvPesanDate.text = pesan.date
            binding.tvPesanContent.text = pesan.content

            binding.ivUnreadIndicator.visibility = if (pesan.isUnread) View.VISIBLE else View.GONE

            when (pesan.iconType) {
                IconType.DEFAULT -> binding.ivIcon.setImageResource(R.drawable.ic_chat_bubble)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PesanViewHolder {
        val binding = ItemPesanBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PesanViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PesanViewHolder, position: Int) {
        holder.bind(pesanList[position])
    }

    override fun getItemCount(): Int = pesanList.size
}

//Nama: Rucita
//NIM: 10122199
//Kelas: PA3