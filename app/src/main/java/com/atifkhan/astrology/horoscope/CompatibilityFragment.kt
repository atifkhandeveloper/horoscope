package com.atifkhan.astrology.horoscope


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment

class CompatibilityFragment : Fragment() {

    private lateinit var spinnerSign1: Spinner
    private lateinit var spinnerSign2: Spinner
    private lateinit var btnCheck: Button
    private lateinit var tvResult: TextView
    private lateinit var tvTip: TextView

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_compatibility, container, false)
        spinnerSign1 = view.findViewById(R.id.spinnerSign1)
        spinnerSign2 = view.findViewById(R.id.spinnerSign2)
        btnCheck = view.findViewById(R.id.btnCheck)
        tvResult = view.findViewById(R.id.tvResult)
        tvTip = view.findViewById(R.id.tvTip)

        val zodiacSigns = listOf(
            "Aries","Taurus","Gemini","Cancer","Leo","Virgo",
            "Libra","Scorpio","Sagittarius","Capricorn","Aquarius","Pisces"
        )

        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, zodiacSigns)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerSign1.adapter = adapter
        spinnerSign2.adapter = adapter

        btnCheck.setOnClickListener {
            val sign1 = spinnerSign1.selectedItem.toString()
            val sign2 = spinnerSign2.selectedItem.toString()
            val result = CompatibilityChecker.checkCompatibility(sign1, sign2)
            tvResult.text = "Compatibility Score: ${result["score"]}"
            tvTip.text = "Tip: ${result["tip"]}"
        }

        return view
    }
}
