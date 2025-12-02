package com.atifkhan.astrology.horoscope


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment

class TarotFragment : Fragment() {

    private lateinit var btnDraw: Button
    private lateinit var layoutCards: LinearLayout

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_tarot, container, false)
        btnDraw = view.findViewById(R.id.btnDraw)
        layoutCards = view.findViewById(R.id.layoutCards)

        btnDraw.setOnClickListener {
            layoutCards.removeAllViews()
            val cards = TarotGenerator.drawThreeCards()
            cards.forEachIndexed { index, card ->
                val tv = TextView(requireContext())
                tv.text = "${listOf("Past","Present","Future")[index]}: ${card.name} - ${card.meaning}"
                tv.setTextColor(resources.getColor(R.color.black))
                tv.textSize = 16f
                tv.setPadding(0,16,0,16)
                layoutCards.addView(tv)
            }
        }

        return view
    }
}
