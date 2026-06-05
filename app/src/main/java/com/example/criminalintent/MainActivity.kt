package com.example.criminalintent

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar
import java.text.DateFormat
import java.util.Date

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val view: View =
            findViewById(android.R.id.content)
        Snackbar.make(
            view,
            getString(R.string.checkbox_click),
            Snackbar.LENGTH_LONG
        ).setAction(getString(R.string.next)) {
        }.show()
        val formatedate =
            DateFormat.getDateInstance().format(Date())
        Snackbar.make(
            view,
            getString(R.string.data, formatedate),
            Snackbar.LENGTH_LONG
        ).setAction(getString(R.string.ok)) {
        }.show()
        Snackbar.make(
            view,
            getString(R.string.click),
            Snackbar.LENGTH_LONG
        ).setAction(getString(R.string.next)) {
        }.show()
        val currentFragment =
            supportFragmentManager.findFragmentById(
                R.id.fragment_container
            )
        if (currentFragment == null) {

            val fragment = CrimeFragment()

            supportFragmentManager
                .beginTransaction()
                .add(R.id.fragment_container, fragment)
                .commit()
        }
    }

    }

