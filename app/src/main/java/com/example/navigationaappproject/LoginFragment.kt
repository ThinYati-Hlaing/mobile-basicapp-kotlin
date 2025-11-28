package com.example.navigationaappproject

import android.content.Intent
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
import com.example.navigationaappproject.databinding.FragmentLoginBinding
import org.json.JSONObject

class LoginFragment : Fragment() {

    private lateinit var binding: FragmentLoginBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding= FragmentLoginBinding.inflate(inflater,container,false)

        binding.txtGotoSingUp.setText(
            HtmlCompat.fromHtml("<u>Click Here Go to Sign Up</u>",
            HtmlCompat.FROM_HTML_MODE_LEGACY)
        )

        binding.txtGotoSingUp.setOnClickListener {
            val action = LoginFragmentDirections.actionLoginFragmentToSignupFragment()
            findNavController().navigate(action)
        }

        binding.btnLoginClear.setOnClickListener {
            binding.editLoginUserName.setText("")
            binding.editLoginPassword.setText("")
        }

        binding.btnLogInLogin.setOnClickListener{
            loginAction()
        }

        return binding.root
    }
    private fun loginAction() {
        val username=binding.editLoginUserName.text.toString()
        val password=binding.editLoginPassword.text.toString()
        if(username.isEmpty()){
            binding.editLoginUserName.error="Enter your username here..."
        }
        else if(password.isEmpty()){
            binding.editLoginPassword.error="Enter your password here..."
        }
        else {
            loginUser(username,password)
//            if(username=="su su" && password=="12345")
//            {
//                Toast.makeText(context,"Login Successful",Toast.LENGTH_LONG).show()
//            }
//            else{
//                Toast.makeText(context,"Login Fail",Toast.LENGTH_LONG).show()
//            }
        }
    }

    private fun loginUser(username: String, password: String) {
        val url="http://10.0.2.2/mobileTest/loginUser.php"
        val request=object:StringRequest(Method.POST,url,
            Response.Listener{
                    response->
                Log.d("LogIn","***Response:$response")
                val obj= JSONObject(response)
                Toast.makeText(context,obj.getString("message"),Toast.LENGTH_LONG).show()
                if(obj.getString("message")=="Login Successful"){
                    val user=obj.getJSONObject("user")
                    val st="Hello,"+user.getString("firstname")+
                            " "+user.getString("lastname")+
                            " "+user.getString("email")
                    Toast.makeText(context,st,Toast.LENGTH_LONG).show()

                    val intent= Intent(context, UserActvity::class.java)
                    intent.putExtra("id",user.getInt("id"))
                    intent.putExtra("firstname", user.getString("firstname"))
                    intent.putExtra("lastname",user.getString("lastname"))
                    intent.putExtra("username",user.getString("username"))
                    startActivity(intent)
                    activity?.finish()
                }

            },
            Response.ErrorListener{
                    error->
                Log.d("LogIn","***Error:$error")
            }
        ){
            override fun getParams(): Map<String, String>? {

                return mapOf("username" to username,
                    "password" to password)
            }//get param
        }//string request
        Volley.newRequestQueue(context).add(request)
        Log.d("LogIn Request","***LogIn User***")
    }
}