package com.example.mycontacts

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.util.Log
import kotlin.times

abstract class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val FirstName = "CJ"
        val LastName =" Muya"
        val Address = "Grove Street"
        val isMale = "true"
        val dayOfBirth = 9
        val monthOfBirth = 10
        val yearofbirth = 2005
        val currentyear = 2026
        val age = currentyear - yearofbirth
        val yearstolive = 100 - age
        val ageInMonths = age * 12
        val ageInDays = age * 365
        val remainder = yearstolive % 5

        Log.d(tag = "MainActivty" ,"Years until 100: $yearstolive")
        Log.d(tag = "MainActity" ,"Age in months: $ageInMonths")
        Log.d(tag = "MainActivty" ,"Age in days: $ageInDays")
        Log.d(tag = "MainActivty" ,"Remainder: $remainder")

        println("Hi $ {Jenovic}$ {Muya} and I live in $ {Grove Sreet}," +
                "it is $ {male} that i am male. I was born on $ {09} $ {10} $ {2005} .")


                setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }





    }

}
