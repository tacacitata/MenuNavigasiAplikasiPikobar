package project.android.pikobarapp.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import project.android.pikobarapp.databinding.ItemBannerBinding

data class BannerData(val title: String, val buttonText: String, val backgroundColor: Int, val imageRes: Int)

class BannerAdapter(private val bannerList: List<BannerData>) :
    RecyclerView.Adapter<BannerAdapter.BannerViewHolder>() {

    inner class BannerViewHolder(private val binding: ItemBannerBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(bannerData: BannerData) {
            binding.tvBannerTitle.text = bannerData.title
            binding.btnBannerAction.text = bannerData.buttonText
            binding.bannerContainer.setBackgroundColor(itemView.context.getColor(bannerData.backgroundColor))
            binding.ivBannerImage.setImageResource(bannerData.imageRes)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BannerViewHolder {
        val binding = ItemBannerBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return BannerViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BannerViewHolder, position: Int) {
        holder.bind(bannerList[position])
    }

    override fun getItemCount(): Int = bannerList.size
}

//Nama: Rucita
//NIM: 10122199
//Kelas: PA3