package com.example.navigationaappproject

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.navigationaappproject.databinding.FragmentListViewBinding

class listViewFragment : Fragment() {

    private lateinit var binding: FragmentListViewBinding
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        // Inflate the layout for this fragment
        binding= FragmentListViewBinding.inflate(inflater,container,false)

        return binding.root
    }


}