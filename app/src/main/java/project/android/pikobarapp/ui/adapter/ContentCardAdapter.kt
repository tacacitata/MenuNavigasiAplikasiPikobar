package project.android.pikobarapp.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import project.android.pikobarapp.R
import project.android.pikobarapp.databinding.ItemContentCardBinding

enum class ContentType {
    INFO, BERITA, VIDEO, DOKUMEN
}

data class ContentData(
    val title: String,
    val date: String,
    val tag: String? = null,
    val imageUrl: String,
    val type: ContentType
)

class ContentCardAdapter(private val items: List<ContentData>) :
    RecyclerView.Adapter<ContentCardAdapter.ContentViewHolder>() {

    inner class ContentViewHolder(private val binding: ItemContentCardBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: ContentData) {
            binding.tvTitle.text = item.title
            binding.tvDate.text = item.date

            if (item.tag != null) {
                binding.tvTag.text = item.tag
                binding.tvTag.visibility = View.VISIBLE
            } else {
                binding.tvTag.visibility = View.GONE
            }

            when (item.type) {
                ContentType.VIDEO -> {
                    binding.ivOverlayIcon.setImageResource(R.drawable.ic_play_circle)
                    binding.ivOverlayIcon.visibility = View.VISIBLE
                }
                ContentType.DOKUMEN -> {
                    binding.ivOverlayIcon.setImageResource(R.drawable.ic_pdf_icon)
                    binding.ivOverlayIcon.visibility = View.VISIBLE
                }
                else -> {
                    binding.ivOverlayIcon.visibility = View.GONE
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContentViewHolder {
        val binding = ItemContentCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ContentViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ContentViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size
}

//Nama: Rucita
//NIM: 10122199
//Kelas: PA3