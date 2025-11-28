package com.example.navigationaappproject

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.navigationaappproject.databinding.FragmentWelcomeUserBinding

class welcomeUserFragment : Fragment() {

    private lateinit var binding: FragmentWelcomeUserBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding= FragmentWelcomeUserBinding.inflate(inflater,container,false)

        val id= arguments?.getString("id")
        val firstname=arguments?.getString("firstname")
        val lastname=arguments?.getString("lastname")
        val username=arguments?.getString("username")

        Log.d("Welcome User Fragment", "***** $id, $username")
        binding.txtWelcome.text="Welcome\n id:$id \n FirstName:$firstname \n LastName:$lastname \n UserName:$username"

        return binding.root
    } //on create View


}//Fragment