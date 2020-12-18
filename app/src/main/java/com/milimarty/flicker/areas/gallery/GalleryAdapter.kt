package com.milimarty.flicker.areas.gallery

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.paging.PagingDataAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.milimarty.flicker.R
import com.milimarty.flicker.areas.gallery.model.GalleryItemModels
import com.milimarty.flicker.databinding.PhotoItemCardViewBinding

class GalleryAdapter :
    PagingDataAdapter<GalleryItemModels.Photo, GalleryAdapter.PhotoItemViewHolder>(diffUtils) {

    companion object {
        private val diffUtils = object : DiffUtil.ItemCallback<GalleryItemModels.Photo>() {
            override fun areItemsTheSame(
                oldItem: GalleryItemModels.Photo,
                newItem: GalleryItemModels.Photo
            ): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(
                oldItem: GalleryItemModels.Photo,
                newItem: GalleryItemModels.Photo
            ): Boolean {
                return oldItem == newItem
            }

        }
    }

    override fun onBindViewHolder(holder: PhotoItemViewHolder, position: Int) {
        val item = getItem(position)
        item?.let {
            holder.bind(it)
        }

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PhotoItemViewHolder {
        val binding =
            PhotoItemCardViewBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PhotoItemViewHolder(binding)

    }

    class PhotoItemViewHolder(private val binding: PhotoItemCardViewBinding) :
        RecyclerView.ViewHolder(binding.root) {
        @SuppressLint("CheckResult")
        fun bind(photoItem: GalleryItemModels.Photo) {
            binding.photoItem = photoItem
            Glide
                .with(binding.photoItemImageView)
                .load(photoItem.photoUrl)
                .centerCrop()
                .transition(DrawableTransitionOptions.withCrossFade())
                .error(R.drawable.flickr_icon)
                .into(binding.photoItemImageView)
        }

    }


}