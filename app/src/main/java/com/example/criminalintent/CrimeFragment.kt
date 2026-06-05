package com.example.criminalintent

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.snackbar.Snackbar
import java.text.DateFormat

class CrimeFragment : Fragment() {

    private lateinit var crime: Crime
    private lateinit var titleField: EditText
    private lateinit var dateButton: FloatingActionButton
    private lateinit var dateTextView: TextView
    private lateinit var solvedCheckBox: CheckBox
    private lateinit var clickButton: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        crime = Crime()
    }
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val view = inflater.inflate(
            R.layout.fragment_crime,
            container,
            false
        )
        titleField = view.findViewById(R.id.crime_title)
        dateButton = view.findViewById(R.id.crime_date)
        dateTextView = view.findViewById(R.id.crime_date_text)
        solvedCheckBox = view.findViewById(R.id.crime_solved)
        clickButton = view.findViewById(R.id.button_click)
        dateTextView.text = DateFormat.getDateInstance(DateFormat.FULL).format(crime.date)
        dateButton.setOnClickListener {
            Snackbar.make(
                view,
                getString(R.string.data, DateFormat.getDateInstance(DateFormat.FULL).format(crime.date)),
                Snackbar.LENGTH_LONG
            ).show()
        }
clickButton.setOnClickListener {
    Snackbar.make(view,getString(R.string.button_click_message),Snackbar.LENGTH_SHORT).show()
}
        solvedCheckBox.setOnCheckedChangeListener { _, isChecked ->
            if (titleField.text.isNullOrBlank() && isChecked) {
                Toast.makeText(
                    requireContext(),
                    getString(R.string.fill_title_first),
                    Toast.LENGTH_SHORT
                ).show()
                solvedCheckBox.isChecked = false
                crime.isSolved = false
                return@setOnCheckedChangeListener
            }
            if (isChecked) {
                Snackbar.make(
                    view,
                    getString(R.string.enabled),
                    Snackbar.LENGTH_LONG
                ).show()
            } else {
                Snackbar.make(
                    view,
                    getString(R.string.disabled),
                    Snackbar.LENGTH_LONG
                ).show()
            }
            crime.isSolved = isChecked
            updateClickButtonState()
        }
        return view
    }
    override fun onStart() {
        super.onStart()
        val titleWatcher = object : TextWatcher {

            override fun beforeTextChanged(
                s: CharSequence?,
                start: Int,
                count: Int,
                after: Int
            ) {
            }
            override fun onTextChanged(
                s: CharSequence?,
                start: Int,
                before: Int,
                count: Int
            ) {

                crime.title = s.toString()
                updateClickButtonState()

            }
            override fun afterTextChanged(s: Editable?) {

                if (titleField.text.isNullOrBlank()) {

                    Toast.makeText(
                        requireContext(),
                        getString(R.string.empty_title),
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }

        titleField.addTextChangedListener(titleWatcher)
    }

    private fun updateClickButtonState(){
        clickButton.isEnabled = crime.title.isNotBlank() && crime.isSolved
    }
}
