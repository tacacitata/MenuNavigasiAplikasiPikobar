package project.android.pikobarapp.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import project.android.pikobarapp.R
import project.android.pikobarapp.data.model.FaqItem
import project.android.pikobarapp.databinding.ItemFaqBinding

class FaqAdapter(private val faqList: List<FaqItem>) :
    RecyclerView.Adapter<FaqAdapter.FaqViewHolder>() {

    inner class FaqViewHolder(private val binding: ItemFaqBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(faqItem: FaqItem) {
            binding.tvQuestion.text = faqItem.question
            binding.tvAnswer.text = faqItem.answer

            binding.tvAnswer.visibility = if (faqItem.isExpanded) View.VISIBLE else View.GONE
            val arrowIcon = if (faqItem.isExpanded) R.drawable.ic_arrow_up else R.drawable.ic_arrow_down
            binding.ivArrow.setImageResource(arrowIcon)

            binding.headerLayout.setOnClickListener {
                faqItem.isExpanded = !faqItem.isExpanded
                notifyItemChanged(adapterPosition)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FaqViewHolder {
        val binding = ItemFaqBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return FaqViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FaqViewHolder, position: Int) {
        holder.bind(faqList[position])
    }

    override fun getItemCount(): Int = faqList.size
}

//Nama: Rucita
//NIM: 10122199
//Kelas: PA3