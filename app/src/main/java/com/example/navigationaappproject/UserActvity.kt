package com.example.navigationaappproject

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.example.navigationaappproject.databinding.ActivityUserActvityBinding

class UserActvity : AppCompatActivity() {
    private lateinit var binding: ActivityUserActvityBinding
    private lateinit var navController: NavController



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding= ActivityUserActvityBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val bundle= intent.extras
        val id=bundle?.getInt("id")
        val firstname=bundle?.getString("firstname")
        val lastname=bundle?.getString("lastname")
        val username=bundle?.getString("username")

        Log.d("User","*** $id *** $username")
        Toast.makeText(this,"$id , $firstname, $lastname, $username", Toast.LENGTH_LONG).show()


        val navHostFragment=supportFragmentManager.findFragmentById(R.id.userfragmentContainer) as NavHostFragment
        navController=navHostFragment.navController

        binding.bottomNavView.setupWithNavController(navController)

        binding.bottomNavView.setOnItemSelectedListener {
            item ->
            when(item.itemId){
                R.id.itemWelcome->{
                    navController.navigate(R.id.welcomeUserFragment,bundle  )
                    true
                }
                R.id.itemEntry->{
                    navController.navigate(R.id.entryFragment,bundle)
                    true
                }
                R.id.itemList->{
                    navController.navigate(R.id.listViewFragment,bundle)
                    true
                }
                else->false
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        return navController.navigateUp() || super.onSupportNavigateUp()
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.user_menu,menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        val result=when(item.itemId){
            R.id.itemLogout->{
                intent= Intent(this, MainActivity::class.java)
                startActivity(intent)
                finish()
                true
            }
            else->false
        }
        return result
    }

}