package com.shikhungreek

import android.app.Activity
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.view.Gravity
import android.widget.*
import android.graphics.Typeface
import java.util.Locale

class MainActivity : Activity(), TextToSpeech.OnInitListener {
    private lateinit var page: LinearLayout
    private var tts: TextToSpeech? = null
    private var qi=0
    private var score=0
    private data class Word(val gr:String,val en:String,val bnSound:String,val meaning:String)
    private data class Quiz(val q:String,val opts:List<String>,val answer:Int,val note:String)
    private val quiz=listOf(
        Quiz("“ধন্যবাদ” গ্রিক ভাষায় কোনটি?",listOf("Γεια σου","Ευχαριστώ","Όχι"),1,"Ευχαριστώ = ধন্যবাদ"),
        Quiz("“হ্যাঁ” গ্রিক ভাষায় কোনটি?",listOf("Ναι","Όχι","Παρακαλώ"),0,"Ναι = হ্যাঁ"),
        Quiz("“দামি” গ্রিক ভাষায় কোনটি?",listOf("Φθηνό","Ακριβό","Νερό"),1,"Ακριβό = দামি"),
        Quiz("“সস্তা” গ্রিক ভাষায় কোনটি?",listOf("Ακριβό","Φθηνό","Καλημέρα"),1,"Φθηνό = সস্তা"),
        Quiz("“পানি” গ্রিক ভাষায় কোনটি?",listOf("Νερό","Ψωμί","Σπίτι"),0,"Νερό = পানি")
    )
    private val groups=linkedMapOf(
      "দৈনন্দিন কথা" to listOf(Word("Γεια σου","Yia sou","ইয়া সু","হ্যালো"),Word("Καλημέρα","Kaliméra","কালিমেরা","সুপ্রভাত"),Word("Ευχαριστώ","Efharistó","এফহারিস্তো","ধন্যবাদ"),Word("Παρακαλώ","Parakaló","পারাকালো","দয়া করে / স্বাগতম"),Word("Ναι","Ne","নে","হ্যাঁ"),Word("Όχι","Ohi","ওহি","না"),Word("Πόσο κάνει;","Póso káni?","পোসো কানি","দাম কত?"),Word("Ακριβό","Akrivó","আক্রিভো","দামি"),Word("Φθηνό","Fthinó","ফথিনো","সস্তা"),Word("Με","Me","মে","সাথে"),Word("Χωρίς","Horís","হোরিস","ছাড়া")),
      "Painting / রংয়ের কাজ" to listOf(Word("Χρώμα","Hróma","খ্রোমা","রং"),Word("Πινέλο","Pinélo","পিনেলো","তুলি"),Word("Ρολό","Roló","রোলো","রোলার"),Word("Τοίχος","Tíhos","তিখোস","দেয়াল"),Word("Ταβάνι","Taváni","তাভানি","ছাদ"),Word("Βάφω","Váfo","ভাফো","আমি রং করি"),Word("Αστάρι","Astári","আস্তারি","প্রাইমার"),Word("Στόκος","Stókos","স্তোকোস","পুটি")),
      "Building / Construction" to listOf(Word("Τσιμέντο","Tsimentο","ৎসিমেন্তো","সিমেন্ট"),Word("Τούβλο","Túvlo","তুভলো","ইট"),Word("Άμμος","Ámmos","আমোস","বালি"),Word("Σκάλα","Skála","স্কালা","সিঁড়ি"),Word("Σφυρί","Sfyrí","স্ফিরি","হাতুড়ি")),
      "Restaurant / Kitchen" to listOf(Word("Νερό","Neró","নেরো","পানি"),Word("Ψωμί","Psomí","প্সোমি","রুটি"),Word("Φαγητό","Fagitó","ফাগিতো","খাবার"),Word("Λογαριασμός","Logariasmós","লোগারিয়াসমোস","বিল")),
      "Olive / Agriculture" to listOf(Word("Ελιά","Eliá","এলিয়া","জলপাই"),Word("Ελαιόλαδο","Eleólado","এলেঅলাদো","অলিভ অয়েল"),Word("Χωράφι","Horáfi","হোরাফি","খেত"),Word("Μάζεμα","Má zema","মাজেমা","ফসল তোলা")),
      "Cleaning / Hotel" to listOf(Word("Καθαρίζω","Katharízo","কাথারিজো","আমি পরিষ্কার করি"),Word("Δωμάτιο","Domátio","দোমাতিও","রুম"),Word("Πετσέτα","Petséta","পেৎসেতা","তোয়ালে"),Word("Κλειδί","Kleidí","ক্লিদি","চাবি")),
      "Factory / Shop" to listOf(Word("Εργοστάσιο","Er gostásio","এরগোস্তাসিও","কারখানা"),Word("Κατάστημα","Katástima","কাতাস্তিমা","দোকান"),Word("Τιμή","Timí","তিমি","দাম"),Word("Ταμείο","Tamío","তামিও","ক্যাশ কাউন্টার")),
      "Driving / Delivery" to listOf(Word("Αυτοκίνητο","Aftokínito","আফতোকিনিতো","গাড়ি"),Word("Δρόμος","Drómos","দ্রোমোস","রাস্তা"),Word("Διεύθυνση","Diéfthynsi","দিয়েফথিনসি","ঠিকানা"),Word("Παράδοση","Parádosi","পারাদোসি","ডেলিভারি")),
      "Business / Accounting" to listOf(Word("Έσοδα","Ésoda","এসোদা","আয়"),Word("Έξοδα","Éxoda","এক্সোদা","খরচ"),Word("Κέρδος","Kérdos","কেরদোস","লাভ"),Word("Ζημιά","Zimiá","জিমিয়া","ক্ষতি"),Word("Απόδειξη","Apódixi","আপোদিক্সি","রসিদ"))
    )
    private val cities=listOf("Αθήνα — Athens — এথেন্স","Θεσσαλονίκη — Thessaloniki — থেসালোনিকি","Πάτρα — Patra — পাত্রা","Καλαμάτα — Kalamata — কালামাতা","Ηράκλειο — Heraklion — ইরাক্লিও","Λάρισα — Larissa — লারিসা","Βόλος — Volos — ভোলোস","Ιωάννινα — Ioannina — ইয়ানিনা","Χανιά — Chania — খানিয়া","Ρόδος — Rhodes — রোদোস","Κέρκυρα — Corfu — কেরকিরা","Καβάλα — Kavala — কাভালা","Τρίπολη — Tripoli — ত্রিপোলি","Σπάρτη — Sparta — স্পার্টি","Κόρινθος — Corinth — কোরিন্থোস","Πύργος — Pyrgos — পিরগোস","Ναύπλιο — Nafplio — নাফপ্লিও","Κατερίνη — Katerini — কাতেরিনি","Ξάνθη — Xanthi — জান্থি","Σέρρες — Serres — সেরেস")
    override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);tts=TextToSpeech(this,this);home()}
    override fun onInit(status:Int){if(status==TextToSpeech.SUCCESS)tts?.language=Locale("el","GR")}
    override fun onDestroy(){tts?.stop();tts?.shutdown();super.onDestroy()}
    private fun shell(title:String){
      page=LinearLayout(this).apply{orientation=LinearLayout.VERTICAL;setPadding(22,20,22,24);setBackgroundColor(0xFFF4F7FB.toInt())}
      val sc=ScrollView(this);sc.addView(page);setContentView(sc)
      label("আসসালামু আলাইকুম\n"+title,25,true);button("⌂  হোমে ফিরে যান"){home()}
    }
    private fun label(s:String,size:Int=17,bold:Boolean=false){page.addView(TextView(this).apply{text=s;textSize=size.toFloat();setTextColor(0xFF24364B.toInt());if(bold)setTypeface(null,Typeface.BOLD);setPadding(0,8,0,8)})}
    private fun button(s:String,act:()->Unit){page.addView(Button(this).apply{text=s;isAllCaps=false;setOnClickListener{act()}})}
    private fun home(){
      shell("Shikhun Greek");label("বাংলায় গ্রিক ভাষা শিখুন • Greek + English + বাংলা উচ্চারণ + অর্থ",16)
      label("এই সংস্করণে পাঠ, শব্দভান্ডার, কুইজ ও শহর তালিকা অফলাইনে চলে।",14)
      button("📘 পাঠ ও শব্দভান্ডার"){categories()}
      button("🧠 কুইজ / XP"){qi=0;score=0;question()}
      button("🇬🇷 My Greece — শহর খুঁজুন"){cityPage()}
      button("❔ Help Center"){help()}
      label("গোপনীয়তা: এই প্রাথমিক সংস্করণে অ্যাকাউন্ট বা ব্যক্তিগত তথ্য সংগ্রহ হয় না।",13)
      label("লাইভ বাস/ট্রেন সময়, বুকিং, পূর্ণ মানচিত্র, বিজ্ঞাপন ও পেমেন্ট এখনো যুক্ত হয়নি।",13)
    }
    private fun categories(){shell("পাঠ ও শব্দভান্ডার");groups.keys.forEach{n->button(n){words(n)}}}
    private fun words(n:String){
      shell(n);label("শব্দে চাপ দিলে গ্রিক উচ্চারণ শোনার চেষ্টা করবে।",14)
      groups[n].orEmpty().forEach{w->
        val box=LinearLayout(this).apply{orientation=LinearLayout.VERTICAL;setPadding(14,10,14,10);setBackgroundColor(-1)}
        box.addView(TextView(this).apply{text=w.gr;textSize=23f;setTextColor(0xFF173B67.toInt());setTypeface(null,Typeface.BOLD)})
        box.addView(TextView(this).apply{text="উচ্চারণ: "+w.bnSound+"\nEnglish: "+w.en+"\nবাংলা: "+w.meaning;textSize=16f;setTextColor(0xFF334155.toInt())})
        box.setOnClickListener{tts?.speak(w.gr,TextToSpeech.QUEUE_FLUSH,null,"word")}
        page.addView(box,LinearLayout.LayoutParams(-1,-2).apply{bottomMargin=10})
      }
    }
    private fun question(){
      shell("কুইজ • স্কোর "+score+" / "+quiz.size)
      if(qi>=quiz.size){label("কুইজ শেষ! স্কোর: "+score+" / "+quiz.size,22,true);button("আবার কুইজ দাও"){qi=0;score=0;question()};return}
      val q=quiz[qi];label("প্রশ্ন "+(qi+1)+": "+q.q,20,true)
      q.opts.forEachIndexed{i,opt->button(opt){if(i==q.answer)score++;shell("কুইজের ফল");label(if(i==q.answer)"সঠিক উত্তর! ✓" else "এবার সঠিক হয়নি।",21,true);label(q.note);button("পরের প্রশ্ন"){qi++;question()}}}
    }
    private fun cityPage(){
      shell("My Greece — শহর");val search=EditText(this).apply{hint="শহরের নাম লিখুন"};page.addView(search)
      val results=LinearLayout(this).apply{orientation=LinearLayout.VERTICAL};page.addView(results)
      fun render(q:String){results.removeAllViews();cities.filter{it.contains(q,true)}.forEach{v->results.addView(TextView(this).apply{text=v;textSize=17f;setTextColor(0xFF24364B.toInt());setPadding(4,12,4,12)})}}
      render("");search.addTextChangedListener(object:android.text.TextWatcher{override fun beforeTextChanged(s:CharSequence?,st:Int,c:Int,a:Int){};override fun onTextChanged(s:CharSequence?,st:Int,b:Int,c:Int){render(s?.toString().orEmpty())};override fun afterTextChanged(e:android.text.Editable?){}})
      label("প্রাথমিক শহর তালিকা। পূর্ণ গ্রিস শহর ডেটাবেস, GPS ও মানচিত্র এখনো বাকি।",13)
    }
    private fun help(){
      shell("Help Center");label("দৈনন্দিন গ্রিস জীবনের দরকারি বিভাগ",16)
      listOf("বাস / ট্রেন / ফেরি","বাসা / হোটেল","কাজ / নিয়োগকর্তা","দোকান / কেনাকাটা","স্বাস্থ্যসেবা","দিকনির্দেশ").forEach{topic->button(topic){shell(topic);label("Μπορείτε να με βοηθήσετε;",21,true);label("উচ্চারণ: বোরিতে না মে ভোইথিসেতে?");label("অর্থ: আপনি কি আমাকে সাহায্য করতে পারেন?")}}
      label("লাইভ সময়সূচি, ভাড়া, ঠিকানা ও বুকিং যাচাইয়ের সংযোগ এখনো তৈরি হয়নি।",13)
    }
}