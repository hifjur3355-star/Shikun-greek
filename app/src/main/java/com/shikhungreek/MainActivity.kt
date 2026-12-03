package com.shikhungreek

import android.app.Activity
import android.os.Bundle
import android.graphics.Typeface
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {
    private val words = listOf(
        Word("Γεια σου", "Yia sou", "ইয়া সু", "হ্যালো"),
        Word("Ευχαριστώ", "Efharistó", "এফহারিস্তো", "ধন্যবাদ"),
        Word("Παρακαλώ", "Parakaló", "পারাকালো", "দয়া করে / স্বাগতম"),
        Word("Ναι", "Ne", "নে", "হ্যাঁ"),
        Word("Όχι", "Ohi", "ওহি", "না"),
        Word("Ακριβό", "Akrivó", "আক্রিভো", "দামি"),
        Word("Φθηνό", "Fthinó", "ফথিনো", "সস্তা")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 28, 24, 24)
            setBackgroundColor(0xFFF7F8FC.toInt())
        }
        val scroll = ScrollView(this).apply { addView(page) }
        page.addView(label("আসসালামু আলাইকুম", 26, true, 0xFF173B67.toInt()))
        page.addView(label("Shikhun Greek", 30, true, 0xFF173B67.toInt()))
        page.addView(label("বাংলায় গ্রিক ভাষা শিখুন", 18, false, 0xFF425466.toInt()))
        page.addView(label("প্রথম পাঠ • দৈনন্দিন প্রয়োজনীয় শব্দ", 19, true, 0xFF173B67.toInt()))

        words.forEachIndexed { index, word ->
            val card = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(18, 14, 18, 14)
                setBackgroundColor(0xFFFFFFFF.toInt())
            }
            card.addView(label("${index + 1}. ${word.greek}", 23, true, 0xFF172B4D.toInt()))
            card.addView(label("উচ্চারণ: ${word.banglaSound}", 17, false, 0xFF334155.toInt()))
            card.addView(label("English: ${word.latin}", 15, false, 0xFF64748B.toInt()))
            val meaning = label("অর্থ দেখতে চাপ দিন", 16, true, 0xFF0B6B50.toInt())
            card.addView(meaning)
            card.setOnClickListener { meaning.text = "বাংলা অর্থ: ${word.meaning}" }
            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply { bottomMargin = 12 }
            page.addView(card, params)
        }
        page.addView(label(
            "এটি প্রাথমিক সংস্করণ। পরের ধাপে অডিও, কুইজ, কাজের শব্দভান্ডার ও My Greece যোগ হবে।",
            15, false, 0xFF64748B.toInt()
        ))
        setContentView(scroll)
    }

    private fun label(value: String, size: Int, bold: Boolean, color: Int) =
        TextView(this).apply {
            text = value
            textSize = size.toFloat()
            setTextColor(color)
            if (bold) setTypeface(typeface, Typeface.BOLD)
            gravity = Gravity.START
            setPadding(0, 5, 0, 5)
        }

    private data class Word(
        val greek: String,
        val latin: String,
        val banglaSound: String,
        val meaning: String
    )
}
