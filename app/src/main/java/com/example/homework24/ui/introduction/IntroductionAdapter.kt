package com.example.homework24.ui.introduction

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.homework24.data.models.IntroductionModel
import com.example.homework24.R
import com.example.homework24.databinding.ItemIntroductionBinding

class IntroductionAdapter(
    val introList: List<IntroductionModel>,
    val onStart: () -> Unit,
    val onSkip: (Int) -> Unit
) :
    RecyclerView.Adapter<IntroductionAdapter.IntroductionViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): IntroductionViewHolder {
        return IntroductionViewHolder(
            ItemIntroductionBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(
        holder: IntroductionViewHolder,
        position: Int
    ) {
        holder.onBind(introList[position], position)
    }

    override fun getItemCount(): Int {
        return introList.size
    }

    inner class IntroductionViewHolder(private val binding: ItemIntroductionBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun onBind(introModel: IntroductionModel, position: Int) {
            binding.apply {
                introTvTitle.text = introModel.title
                introTvDescription.text = root.context.getString(introModel.description)

                introTvImage.setAnimation(introModel.image)
                introTvImage.playAnimation()

                introBtnStart.setOnClickListener { onStart() }
                introBtnSkip.setOnClickListener { onSkip(position) }

                if (position == introList.size - 1)
                    introBtnSkip.visibility = View.INVISIBLE
                else introBtnStart.visibility = View.INVISIBLE
            }
        }
    }
}