package project.android.pikobarapp.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import project.android.pikobarapp.data.model.MenuGridItem
import project.android.pikobarapp.databinding.ItemMenuGridBinding

class MenuGridAdapter(private val menuItems: List<MenuGridItem>) :
    RecyclerView.Adapter<MenuGridAdapter.MenuViewHolder>() {

    inner class MenuViewHolder(private val binding: ItemMenuGridBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(item: MenuGridItem) {
            binding.ivMenuIcon.setImageResource(item.iconResId)
            binding.tvMenuTitle.text = item.title
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MenuViewHolder {
        val binding = ItemMenuGridBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MenuViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MenuViewHolder, position: Int) {
        holder.bind(menuItems[position])
    }

    override fun getItemCount(): Int = menuItems.size
}

//Nama: Rucita
//NIM: 10122199
//Kelas: PA3