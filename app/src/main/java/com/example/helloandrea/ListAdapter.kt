package com.example.helloandrea

import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import com.example.helloandrea.databinding.ListItemBinding

class ListAdapter(context: Context, dataArrayList: MutableList<ListData>) :
    ArrayAdapter<ListData?>(context, R.layout.list_item, dataArrayList.toList()) {
        private lateinit var binding:ListItemBinding

    override fun getView(position: Int, view: View?, parent: ViewGroup): View {
        Log.e("ListAdapter","item position: $position")
        var view = view
        val listData: ListData? = getItem(position)

        if (view == null) {
            view = LayoutInflater.from(context).inflate(R.layout.list_item, parent, false)

        }
        binding = ListItemBinding.bind(view!!)

        val listImage = binding.listImage
        val listName = binding.listName

        val listPosition: Int = position + 1
        binding.listNumber.text = "Problem Set $listPosition"

        listImage.setImageResource(listData!!.image)
        listName.setText(listData.name)

        return view
    }
}