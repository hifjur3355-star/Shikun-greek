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
    private var totalXp=0
    private lateinit var prefs: android.content.SharedPreferences
    private data class Word(val gr:String,val en:String,val bnSound:String,val meaning:String)
    private data class Quiz(val q:String,val opts:List<String>,val answer:Int,val note:String)
    private val quiz=listOf(
        Quiz("Efharistó (এফহারিস্তো) এর অর্থ কী?",listOf("হ্যালো","ধন্যবাদ","না"),1,"Ευχαριστώ (Efharistó) = ধন্যবাদ"),
        Quiz("Ne (নে) এর অর্থ কী?",listOf("হ্যাঁ","না","পানি"),0,"Ναι (Ne) = হ্যাঁ"),
        Quiz("Akrivó (আক্রিভো) এর অর্থ কী?",listOf("সস্তা","দামি","নতুন"),1,"Ακριβό (Akrivó) = দামি"),
        Quiz("Fthinó (ফথিনো) এর অর্থ কী?",listOf("দামি","সস্তা","বড়"),1,"Φθηνό (Fthinó) = সস্তা"),
        Quiz("Neró (নেরো) এর অর্থ কী?",listOf("পানি","রুটি","বাড়ি"),0,"Νερό (Neró) = পানি"),
        Quiz("Psomí (প্সোমি) এর অর্থ কী?",listOf("দুধ","রুটি","মাছ"),1,"Ψωμί (Psomí) = রুটি"),
        Quiz("Spíti (স্পিতি) এর অর্থ কী?",listOf("বাড়ি","রাস্তা","দোকান"),0,"Σπίτι (Spíti) = বাড়ি"),
        Quiz("Drómos (দ্রোমোস) এর অর্থ কী?",listOf("রাস্তা","দরজা","গাড়ি"),0,"Δρόμος (Drómos) = রাস্তা"),
        Quiz("Hróma (খ্রোমা) এর অর্থ কী?",listOf("তুলি","রং","দেয়াল"),1,"Χρώμα (Hróma) = রং"),
        Quiz("Pinélo (পিনেলো) এর অর্থ কী?",listOf("রোলার","তুলি","পুটি"),1,"Πινέλο (Pinélo) = তুলি"),
        Quiz("Toíhos (তিখোস) এর অর্থ কী?",listOf("দেয়াল","ছাদ","মেঝে"),0,"Τοίχος (Toíhos) = দেয়াল"),
        Quiz("Elía (এলিয়া) এর অর্থ কী?",listOf("জলপাই","আলু","গম"),0,"Ελιά (Elía) = জলপাই"),
        Quiz("Éxoda (এক্সোদা) এর অর্থ কী?",listOf("আয়","খরচ","লাভ"),1,"Έξοδα (Éxoda) = খরচ"),
        Quiz("Kérdos (কেরদোস) এর অর্থ কী?",listOf("ক্ষতি","লাভ","রসিদ"),1,"Κέρδος (Kérdos) = লাভ"),
        Quiz("Apódixi (আপোদিক্সি) এর অর্থ কী?",listOf("রসিদ","ঠিকানা","সময়"),0,"Απόδειξη (Apódixi) = রসিদ"),
        Quiz("Katharízo (কাথারিজো) এর অর্থ কী?",listOf("আমি পরিষ্কার করি","আমি রান্না করি","আমি গাড়ি চালাই"),0,"Καθαρίζω (Katharízo) = আমি পরিষ্কার করি"),
        Quiz("Domátio (দোমাতিও) এর অর্থ কী?",listOf("দোকান","রুম","হোটেল"),1,"Δωμάτιο (Domátio) = রুম"),
        Quiz("Timí (তিমি) এর অর্থ কী?",listOf("দাম","সময়","কাজ"),0,"Τιμή (Timí) = দাম"),
        Quiz("Parádosi (পারাদোসি) এর অর্থ কী?",listOf("ডেলিভারি","ঠিকানা","বাস"),0,"Παράδοση (Parádosi) = ডেলিভারি"),
        Quiz("Kaliméra (কালিমেরা) এর অর্থ কী?",listOf("শুভরাত্রি","সুপ্রভাত","ধন্যবাদ"),1,"Καλημέρα (Kaliméra) = সুপ্রভাত")
    )
    private val groups=linkedMapOf(
      "দৈনন্দিন কথা" to listOf(Word("Γεια σου","Yia sou","ইয়া সু","হ্যালো"),Word("Καλημέρα","Kaliméra","কালিমেরা","সুপ্রভাত"),Word("Ευχαριστώ","Efharistó","এফহারিস্তো","ধন্যবাদ"),Word("Παρακαλώ","Parakaló","পারাকালো","দয়া করে / স্বাগতম"),Word("Ναι","Ne","নে","হ্যাঁ"),Word("Όχι","Ohi","ওহি","না"),Word("Πόσο κάνει;","Póso káni?","পোসো কানি","দাম কত?"),Word("Ακριβό","Akrivó","আক্রিভো","দামি"),Word("Φθηνό","Fthinó","ফথিনো","সস্তা"),Word("Με","Me","মে","সাথে"),Word("Χωρίς","Horís","হোরিস","ছাড়া")),
      "Painting / রংয়ের কাজ" to listOf(Word("Χρώμα","Hróma","খ্রোমা","রং"),Word("Πινέλο","Pinélo","পিনেলো","তুলি"),Word("Ρολό","Roló","রোলো","রোলার"),Word("Τοίχος","Toíchos","তোইখোস","দেয়াল"),Word("Ταβάνι","Taváni","তাভানি","ছাদ"),Word("Βάφω","Váfo","ভাফো","আমি রং করি"),Word("Αστάρι","Astári","আস্তারি","প্রাইমার"),Word("Στόκος","Stókos","স্তোকোস","পুটি")),
      "Building / Construction" to listOf(Word("Τσιμέντο","Tsimentó","ৎসিমেন্তো","সিমেন্ট"),Word("Τούβλο","Túvlo","তুভলো","ইট"),Word("Άμμος","Ámmos","আমোস","বালি"),Word("Σκάλα","Skála","স্কালা","সিঁড়ি"),Word("Σφυρί","Sfyrí","স্ফিরি","হাতুড়ি")),
      "Restaurant / Kitchen" to listOf(Word("Νερό","Neró","নেরো","পানি"),Word("Ψωμί","Psomí","প্সোমি","রুটি"),Word("Φαγητό","Fagitó","ফাগিতো","খাবার"),Word("Λογαριασμός","Logariasmós","লোগারিয়াসমোস","বিল")),
      "Olive / Agriculture" to listOf(Word("Ελιά","Eliá","এলিয়া","জলপাই"),Word("Ελαιόλαδο","Eleólado","এলেঅলাদো","অলিভ অয়েল"),Word("Χωράφι","Horáfi","হোরাফি","খেত"),Word("Μάζεμα","Má zema","মাজেমা","ফসল তোলা")),
      "Cleaning / Hotel" to listOf(Word("Καθαρίζω","Katharízo","কাথারিজো","আমি পরিষ্কার করি"),Word("Δωμάτιο","Domátio","দোমাতিও","রুম"),Word("Πετσέτα","Petséta","পেৎসেতা","তোয়ালে"),Word("Κλειδί","Kleidí","ক্লিদি","চাবি")),
      "Factory / Shop" to listOf(Word("Εργοστάσιο","Er gostásio","এরগোস্তাসিও","কারখানা"),Word("Κατάστημα","Katástima","কাতাস্তিমা","দোকান"),Word("Τιμή","Timí","তিমি","দাম"),Word("Ταμείο","Tamío","তামিও","ক্যাশ কাউন্টার")),
      "Driving / Delivery" to listOf(Word("Αυτοκίνητο","Aftokínito","আফতোকিনিতো","গাড়ি"),Word("Δρόμος","Drómos","দ্রোমোস","রাস্তা"),Word("Διεύθυνση","Diéfthynsi","দিয়েফথিনসি","ঠিকানা"),Word("Παράδοση","Parádosi","পারাদোসি","ডেলিভারি")),
      "Business / Accounting" to listOf(Word("Έσοδα","Ésoda","এসোদা","আয়"),Word("Έξοδα","Éxoda","এক্সোদা","খরচ"),Word("Κέρδος","Kérdos","কেরদোস","লাভ"),Word("Ζημιά","Zimiá","জিমিয়া","ক্ষতি"),Word("Απόδειξη","Apódixi","আপোদিক্সি","রসিদ"))
    )
    private val cities=listOf("Αθήνα — Athens — এথেন্স","Θεσσαλονίκη — Thessaloniki — থেসালোনিকি","Πάτρα — Patra — পাত্রা","Καλαμάτα — Kalamata — কালামাতা","Ηράκλειο — Heraklion — ইরাক্লিও","Λάρισα — Larissa — লারিসা","Βόλος — Volos — ভোলোস","Ιωάννινα — Ioannina — ইয়ানিনা","Χανιά — Chania — খানিয়া","Ρόδος — Rhodes — রোদোস","Κέρκυρα — Corfu — কেরকিরা","Καβάλα — Kavala — কাভালা","Τρίπολη — Tripoli — ত্রিপোলি","Σπάρτη — Sparta — স্পার্টি","Κόρινθος — Corinth — কোরিন্থোস","Πύργος — Pyrgos — পিরগোস","Ναύπλιο — Nafplio — নাফপ্লিও","Κατερίνη — Katerini — কাতেরিনি","Ξάνθη — Xanthi — জান্থি","Σέρρες — Serres — সেরেস","Αλεξανδρούπολη — Alexandroupoli — আলেকজান্দ্রুপোলি","Καλαμάτα — Kalamata — কালামাতা","Κομοτηνή — Komotini — কোমোতিনি","Δράμα — Drama — দ্রামা","Βέροια — Veria — ভেরিয়া","Έδεσσα — Edessa — এধেসা","Λαμία — Lamia — লামিয়া","Χαλκίδα — Chalkida — খালকিদা","Θήβα — Thebes — থিভা","Λιβαδειά — Livadeia — লিভাধিয়া","Άργος — Argos — আরগোস","Κιάτο — Kiato — কিয়াতো","Αίγιο — Aigio — আইয়িও","Αμαλιάδα — Amaliada — আমালিয়াদা","Γύθειο — Gythio — গিথিও","Μονεμβασιά — Monemvasia — মোনেমভাসিয়া","Κυπαρισσία — Kyparissia — কিপারিসিয়া","Πύλος — Pylos — পিলোস","Μεσσήνη — Messini — মেসিনি","Φιλιατρά — Filiatra — ফিলিয়াত্রা","Κόρινθος — Corinth — কোরিন্থোস","Λουτράκι — Loutraki — লুত্রাকি","Σαντορίνη — Santorini — সান্তোরিনি","Μύκονος — Mykonos — মিকোনোস","Λέσβος — Lesvos — লেসভোস","Χίος — Chios — খিওস","Σάμος — Samos — সামোস","Κως — Kos — কোস","Ζάκυνθος — Zakynthos — জাকিনথোস","Κεφαλονιά — Kefalonia — কেফালোনিয়া","Λευκάδα — Lefkada — লেফকাদা","Νάξος — Naxos — নাক্সোস","Πάρος — Paros — পারোস","Τήνος — Tinos — তিনোস","Κάλυμνος — Kalymnos — কালিমনোস","Καστοριά — Kastoria — কাস্তোরিয়া","Φλώρινα — Florina — ফ্লোরিনা","Γρεβενά — Grevena — গ্রেভেনা","Κιλκίς — Kilkis — কিলকিস","Πολύγυρος — Polygyros — পলিগিরোস","Ορεστιάδα — Orestiada — ওরেস্তিয়াদা")
    private fun loadVocabularyAsset(){
      try {
        val root=org.json.JSONObject(assets.open("vocabulary-bn-el.json").bufferedReader().use{it.readText()})
        val categories=root.getJSONArray("categories")
        val target=mapOf(
          "painting" to "Painting / রংয়ের কাজ",
          "construction" to "Building / Construction",
          "restaurant" to "Restaurant / Kitchen",
          "olive" to "Olive / Agriculture",
          "agriculture" to "Olive / Agriculture",
          "cleaning" to "Cleaning / Hotel",
          "hotel" to "Cleaning / Hotel",
          "factory" to "Factory / Shop",
          "shop" to "Factory / Shop",
          "delivery" to "Driving / Delivery",
          "accounting" to "Business / Accounting"
        )
        for(i in 0 until categories.length()){
          val category=categories.getJSONObject(i)
          val key=target[category.optString("id")] ?: continue
          val merged=groups[key].orEmpty().toMutableList()
          val words=category.getJSONArray("words")
          for(j in 0 until words.length()){
            val item=words.getJSONArray(j)
            if(item.length()<4) continue
            val greek=item.getString(0)
            if(merged.none{it.gr==greek}){
              merged.add(Word(greek,item.getString(1).trim(),item.getString(2),item.getString(3)))
            }
          }
          groups[key]=merged
        }
      } catch(_:Exception) {
        // Keep the built-in starter vocabulary available if the optional asset cannot be read.
      }
    }
    override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);prefs=getSharedPreferences("shikhun_greek_progress",MODE_PRIVATE);totalXp=prefs.getInt("xp",0);tts=TextToSpeech(this,this);loadVocabularyAsset();home()}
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
      label("এই সংস্করণে পাঠ, শব্দভান্ডার, কুইজ ও শহর তালিকা অফলাইনে চলে।",14);label("তোমার মোট XP: $totalXp",16,true)
      button("📘 পাঠ ও শব্দভান্ডার"){categories()}
      button("🧠 কুইজ / XP"){qi=0;score=0;question()}
      button("🇬🇷 My Greece — শহর খুঁজুন"){cityPage()}
      button("❔ Help Center"){help()}
      label("গোপনীয়তা: এই প্রাথমিক সংস্করণে অ্যাকাউন্ট বা ব্যক্তিগত তথ্য সংগ্রহ হয় না।",13)
      label("লাইভ বাস/ট্রেন সময়, বুকিং, পূর্ণ মানচিত্র, ছবি অনুবাদ, বিজ্ঞাপন ও পেমেন্ট এখনো যুক্ত হয়নি।",13)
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
      shell("কুইজ • স্কোর "+score+" / "+quiz.size+" • XP "+totalXp)
      if(qi>=quiz.size){label("কুইজ শেষ! স্কোর: "+score+" / "+quiz.size,22,true);label("মোট XP: "+totalXp,18,true);button("আবার কুইজ দাও"){qi=0;score=0;question()};return}
      val q=quiz[qi];label("প্রশ্ন "+(qi+1)+": "+q.q,20,true)
      q.opts.forEachIndexed{i,opt->button(opt){if(i==q.answer){score++;totalXp+=10;prefs.edit().putInt("xp",totalXp).apply()};shell("কুইজের ফল");label(if(i==q.answer)"সঠিক উত্তর! ✓" else "এবার সঠিক হয়নি।",21,true);label(q.note);button("পরের প্রশ্ন"){qi++;question()}}}
    }
    private fun cityPage(){
      shell("My Greece — শহর");val search=EditText(this).apply{hint="শহরের নাম লিখুন"};page.addView(search)
      val results=LinearLayout(this).apply{orientation=LinearLayout.VERTICAL};page.addView(results)
      fun render(q:String){results.removeAllViews();cities.filter{it.contains(q,true)}.forEach{v->results.addView(TextView(this).apply{text=v;textSize=17f;setTextColor(0xFF24364B.toInt());setPadding(4,12,4,12)})}}
      render("");search.addTextChangedListener(object:android.text.TextWatcher{override fun beforeTextChanged(s:CharSequence?,st:Int,c:Int,a:Int){};override fun onTextChanged(s:CharSequence?,st:Int,b:Int,c:Int){render(s?.toString().orEmpty())};override fun afterTextChanged(e:android.text.Editable?){}})
      label("প্রাথমিক শহর তালিকা। পূর্ণ গ্রিস শহর ডেটাবেস, GPS ও মানচিত্র এখনো বাকি।",13)
    }
    private fun help(){
      shell("Help Center")
      label("দৈনন্দিন গ্রিস জীবনের দরকারি গ্রিক বাক্য",16)
      data class Phrase(val topic:String,val gr:String,val sound:String,val meaning:String)
      val phrases=listOf(
        Phrase("বাস / ট্রেন / ফেরি","Πού είναι η στάση του λεωφορείου;","পু ইনেএ স্তাসি তু লেওফোরিউ?","বাস স্টপ কোথায়?"),
        Phrase("বাস / ট্রেন / ফেরি","Πόσο κοστίζει το εισιτήριο;","পোসো কোস্তিজি তো ইসিতিরিও?","টিকিটের দাম কত?"),
        Phrase("বাস / ট্রেন / ফেরি","Θέλω να πάω στην Αθήνα.","থেলো না পაო স্তিন আথিনা","আমি এথেন্স যেতে চাই।"),
        Phrase("বাসা / হোটেল","Ψάχνω ένα δωμάτιο.","প্সাখনো এনা ধোমাতিও","আমি একটি রুম খুঁজছি।"),
        Phrase("বাসা / হোটেল","Πόσο είναι το ενοίκιο;","পোসো ইনেএ তো এনিকিও?","বাড়ি ভাড়া কত?"),
        Phrase("কাজ / নিয়োগকর্তা","Ψάχνω για δουλειά.","প্সাখনো ইয়্যা ধুলিয়া","আমি কাজ খুঁজছি।"),
        Phrase("কাজ / নিয়োগকর্তা","Τι ώρα αρχίζουμε;","তি ওরা আরখিজুমে?","আমরা কয়টায় শুরু করি?"),
        Phrase("কাজ / নিয়োগকর্তা","Τελειώσαμε για σήμερα.","তেলিওসামে ইয়্যা সিমেরা","আজকের কাজ শেষ।"),
        Phrase("দোকান / কেনাকাটা","Πόσο κάνει αυτό;","পোসো কানি আফতো?","এটার দাম কত?"),
        Phrase("দোকান / কেনাকাটা","Θέλω μόνο ένα.","থেলো মোনো এনা","আমি শুধু একটা চাই।"),
        Phrase("স্বাস্থ্যসেবা","Χρειάζομαι φαρμακείο.","খ্রিয়াজোমে ফারমাকিও","আমার ফার্মেসি দরকার।"),
        Phrase("দিকনির্দেশ","Πώς πάω στο κέντρο;","পোস পაო স্তো কেন্দ্রো?","আমি কীভাবে শহরের কেন্দ্রে যাব?"),
        Phrase("সাধারণ সাহায্য","Μπορείτε να με βοηθήσετε;","বোরিতে না মে ভোইথিসেতে?","আপনি কি আমাকে সাহায্য করতে পারেন?")
      )
      phrases.forEach{p->button(p.topic+" — "+p.meaning){shell(p.topic);label(p.gr,22,true);label("উচ্চারণ: "+p.sound);label("বাংলা অর্থ: "+p.meaning);button("🔊 উচ্চারণ শুনুন"){tts?.speak(p.gr,TextToSpeech.QUEUE_FLUSH,null,"help_phrase")}}}
      label("এগুলো অফলাইন ভাষা-সহায়তা। লাইভ সময়সূচি, ভাড়া, ঠিকানা ও বুকিংয়ের তথ্য এখানে এখনো সংযুক্ত নয়।",13)
    }
}