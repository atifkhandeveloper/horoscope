package com.atifkhan.astrology.horoscope


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment

class HoroscopeFragment : Fragment() {

    private lateinit var spinnerSigns: Spinner
    private lateinit var btnGenerate: Button
    private lateinit var tvHoroscope: TextView
    private lateinit var tvLuckyNumber: TextView
    private lateinit var tvLuckyColor: TextView

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_horoscope, container, false)
        spinnerSigns = view.findViewById(R.id.spinnerSigns)
        btnGenerate = view.findViewById(R.id.btnGenerate)
        tvHoroscope = view.findViewById(R.id.tvHoroscope)
        tvLuckyNumber = view.findViewById(R.id.tvLuckyNumber)
        tvLuckyColor = view.findViewById(R.id.tvLuckyColor)

        val zodiacSigns = listOf(
            "Aries","Taurus","Gemini","Cancer","Leo","Virgo",
            "Libra","Scorpio","Sagittarius","Capricorn","Aquarius","Pisces"
        )

        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, zodiacSigns)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerSigns.adapter = adapter

        btnGenerate.setOnClickListener {
            val selectedSign = spinnerSigns.selectedItem.toString()
            val result = HoroscopeGenerator.generateHoroscope(selectedSign)
            tvHoroscope.text = result["horoscope"]
            tvLuckyNumber.text = "Lucky Number: ${result["lucky_number"]}"
            tvLuckyColor.text = "Lucky Color: ${result["lucky_color"]}"
        }

        return view
    }
}
