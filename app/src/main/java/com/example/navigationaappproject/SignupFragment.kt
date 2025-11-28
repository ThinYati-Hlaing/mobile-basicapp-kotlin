package com.example.navigationaappproject

import android.app.AlertDialog
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.text.HtmlCompat
import androidx.navigation.fragment.findNavController
import com.android.volley.Response
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.example.navigationaappproject.databinding.FragmentSignupBinding
import org.json.JSONObject
import kotlin.math.log

class SignupFragment : Fragment() {

    private  lateinit var binding: FragmentSignupBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
       binding= FragmentSignupBinding.inflate(inflater,container,false)

        binding.txtGotoLogin.setText(
            HtmlCompat.fromHtml("<u>Click Here Go to Login... </u>",
            HtmlCompat.FROM_HTML_MODE_LEGACY)
        )

        binding.txtGotoLogin.setOnClickListener{
            val action= SignupFragmentDirections.actionSignupFragmentToHomeFragment()
            findNavController().navigate(action)
        }

        binding.btnClearInSignUp.setOnClickListener{
            binding.apply{
                editFirstName.setText("")
                editLastName.setText("")
                editEmail.setText("")
                editSignUpUserName.setText("")
                editSignUpPassword.setText("")
            }
        }

        binding.btnSingUpInSignUp.setOnClickListener{
            SignUpAction()
        }

        return binding.root
    }

    private fun SignUpAction() {
        val firstName=binding.editFirstName.text.toString()
        val lastName=binding.editLastName.text.toString()
        val email=binding.editEmail.text.toString()
        val userName=binding.editSignUpUserName.text.toString()
        val password=binding.editSignUpPassword.text.toString()

        if(firstName.isEmpty()){
            binding.editFirstName.error="Enter your First Name..."
        }
        else if (lastName.isEmpty()){
            binding.editLastName.error="Enter your Last Name..."
        }
        else if (email.isEmpty()){
            binding.editEmail.error="Enter your Email..."
        }
        else if (userName.isEmpty()){
            binding.editSignUpUserName.error="Enter your User Name..."
        }
        else if (password.isEmpty()){
            binding.editSignUpPassword.error="Enter your Password..."
        }
        else {
//            Toast.makeText(context,"Register Successful",Toast.LENGTH_LONG).show()
//            val action= SignupFragmentDirections.actionSignupFragmentToHomeFragment()
//            findNavController().navigate(action)

            registerUser(firstName,lastName,email,userName,password)
            
        }
    }

    private fun registerUser(firstName: String,lastName: String,email: String,userName: String,password: String
    ) {
        val url="http://10.0.2.2/mobileTest/registerUser.php"
        val request=object:StringRequest(Method.POST,url,
            Response.Listener{
                response->
                Log.d("SingUp","***Response:$response")

                val obj= JSONObject(response)
                if(obj.get("status")=="success") {
                Toast.makeText(context,obj.get("message").toString(),Toast.LENGTH_LONG).show()
                    val action= SignupFragmentDirections.actionSignupFragmentToHomeFragment()
                    findNavController().navigate(action)
                }
                else if(obj.get("status")=="existed"){
                    showAlert(obj.get("message").toString())
                }
            },
            Response.ErrorListener{
                error->
                Log.d("SingUp","***Error:$error")
            }
        ){
            override fun getParams(): Map<String, String>? {

                return mapOf("fname" to firstName,
                    "lname" to lastName,
                    "email" to email,
                    "username" to userName,
                    "password" to password,
                    "remark" to "User")
            }//get param
        }//string request
        Volley.newRequestQueue(context).add(request)
        Log.d("Sign Up Request","***Register User***")
    }

    private fun showAlert(msg: String) {
        val alert=AlertDialog.Builder(requireContext())
        alert.setTitle("Warning")
            .setMessage(msg)
            .setCancelable(false)
            .setPositiveButton("OK")
            {
                dialog,_ ->dialog.dismiss()
            }
        val alertDialog=alert.create()
        alertDialog.show()
    }

}//Fragment

