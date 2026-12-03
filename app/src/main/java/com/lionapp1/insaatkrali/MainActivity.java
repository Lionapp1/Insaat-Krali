package com.lionapp1.insaatkrali;

import android.app.*;
import android.os.Bundle;
import android.content.*;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.*;
import android.widget.*;
import java.text.NumberFormat;
import java.util.Locale;

public class MainActivity extends Activity {
    int money=2500000, day=1, reputation=10, workers=3, level=1, projectStage=0, constructionProgress=0;
    boolean hasLand=false, project=false, loanActive=false;
    String projectName="Çankaya Aile Apartmanı", screen="home";
    final int[] stageCosts={350000,520000,410000,260000};
    final String[] stages={"Arsa hazır","Temel ve hafriyat","Kaba inşaat","İnce işler","Teslimata hazır"};
    final int bg=Color.rgb(11,16,27), panel=Color.rgb(22,30,46), panel2=Color.rgb(30,41,61), gold=Color.rgb(255,190,65), white=Color.rgb(245,247,252), muted=Color.rgb(157,172,194), green=Color.rgb(89,205,151);
    LinearLayout root, content, nav;
    TextView balance;
    android.content.SharedPreferences prefs;

    @Override public void onCreate(Bundle b){super.onCreate(b);getWindow().setStatusBarColor(bg);getWindow().setNavigationBarColor(bg);getWindow().getDecorView().setSystemUiVisibility(0);prefs=getSharedPreferences("career",0);load();show("home");}
    String cash(int n){return NumberFormat.getCurrencyInstance(new Locale("tr","TR")).format(n);}
    void save(){prefs.edit().putInt("money",money).putInt("day",day).putInt("rep",reputation).putInt("workers",workers).putInt("level",level).putInt("stage",projectStage).putInt("workProgress",constructionProgress).putBoolean("workRunning",workRunning).putBoolean("land",hasLand).putBoolean("project",project).putBoolean("loan",loanActive).putString("pname",projectName).apply();}
    void load(){money=prefs.getInt("money",money);day=prefs.getInt("day",day);reputation=prefs.getInt("rep",reputation);workers=prefs.getInt("workers",workers);level=prefs.getInt("level",level);projectStage=prefs.getInt("stage",projectStage);constructionProgress=prefs.getInt("workProgress",0);workRunning=prefs.getBoolean("workRunning",false);hasLand=prefs.getBoolean("land",false);project=prefs.getBoolean("project",false);loanActive=prefs.getBoolean("loan",false);projectName=prefs.getString("pname",projectName);}
    TextView text(String s,int size,int color){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);t.setTypeface(Typeface.create("sans-serif",Typeface.NORMAL));t.setIncludeFontPadding(false);return t;}
    GradientDrawable shape(int color,int radius){GradientDrawable d=new GradientDrawable();d.setColor(color);d.setCornerRadius(radius);return d;}
    LinearLayout vertical(){LinearLayout l=new LinearLayout(this);l.setOrientation(1);return l;}
    LinearLayout horizontal(){LinearLayout l=new LinearLayout(this);l.setOrientation(0);l.setGravity(Gravity.CENTER_VERTICAL);return l;}
    TextView label(String s,int size,int color,boolean bold){TextView t=text(s,size,color);if(bold)t.setTypeface(Typeface.create("sans-serif-medium",Typeface.BOLD));return t;}
    void show(String page){
        screen=page;
        root=vertical();root.setBackgroundColor(bg);root.setPadding(18,14,18,8);
        LinearLayout top=horizontal();TextView logo=label("İNŞAAT KRALI",17,gold,true);top.addView(logo,new LinearLayout.LayoutParams(0,-2,1));
        TextView dayLabel=label("GÜN "+day,12,muted,true);dayLabel.setBackground(shape(panel,24));dayLabel.setPadding(12,9,12,9);top.addView(dayLabel);root.addView(top);
        LinearLayout moneyCard=horizontal();moneyCard.setBackground(shape(panel,20));moneyCard.setPadding(16,13,16,13);LinearLayout moneyCol=vertical();moneyCol.addView(label("KASA BAKİYESİ",10,muted,true));balance=label(cash(money),22,white,true);moneyCol.addView(balance);moneyCard.addView(moneyCol,new LinearLayout.LayoutParams(0,-2,1));TextView coin=label("₺",25,gold,true);coin.setGravity(Gravity.CENTER);coin.setBackground(shape(panel2,18));coin.setPadding(15,10,15,10);moneyCard.addView(coin);LinearLayout.LayoutParams mp=new LinearLayout.LayoutParams(-1,-2);mp.topMargin=14;mp.bottomMargin=14;root.addView(moneyCard,mp);
        ScrollView scroll=new ScrollView(this);scroll.setFillViewport(false);content=vertical();content.setPadding(0,0,0,18);scroll.addView(content);root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));
        nav=horizontal();nav.setBackground(shape(panel,22));String[] names={"Şehir","Projeler","Şirket","Banka"};String[] ids={"home","projects","company","bank"};String[] icons={"⌂","▦","♙","₺"};
        for(int i=0;i<names.length;i++){final String id=ids[i];LinearLayout item=vertical();item.setGravity(Gravity.CENTER);item.setPadding(2,11,2,10);TextView ic=label(icons[i],19,id.equals(page)?gold:muted,true);ic.setGravity(Gravity.CENTER);TextView nm=label(names[i],10,id.equals(page)?white:muted,true);nm.setGravity(Gravity.CENTER);item.addView(ic);LinearLayout.LayoutParams nl=new LinearLayout.LayoutParams(-1,-2);nl.topMargin=4;item.addView(nm);item.setBackground(id.equals(page)?shape(panel2,16):shape(Color.TRANSPARENT,16));item.setOnClickListener(v->show(id));nav.addView(item,new LinearLayout.LayoutParams(0,-2,1));}
        LinearLayout.LayoutParams np=new LinearLayout.LayoutParams(-1,-2);np.bottomMargin=4;root.addView(nav,np);setContentView(root);
        if(page.equals("home"))home();else if(page.equals("projects"))projects();else if(page.equals("company"))company();else if(page.equals("bank"))bank();if(workRunning)handler.postDelayed(workTick,1000);
    }
    void gap(int h){View v=new View(this);content.addView(v,new LinearLayout.LayoutParams(1,h));}
    void card(String title,String body){LinearLayout box=vertical();box.setBackground(shape(panel,20));box.setPadding(16,16,16,16);box.addView(label(title,16,white,true));TextView d=text(body,13,muted);d.setLineSpacing(4,1.0f);d.setPadding(0,9,0,0);box.addView(d);LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.bottomMargin=12;content.addView(box,lp);}
    void section(String s){TextView t=label(s,12,muted,true);t.setLetterSpacing(.08f);LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.topMargin=6;p.bottomMargin=10;content.addView(t,p);}
    void action(String label,Runnable r){TextView b=label(label,14,bg,true);b.setGravity(Gravity.CENTER);b.setPadding(16,15,16,15);b.setBackground(shape(gold,16));LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.bottomMargin=10;content.addView(b,lp);b.setOnClickListener(v->r.run());}
    void secondary(String label,Runnable r){TextView b=label(label,13,white,true);b.setGravity(Gravity.CENTER);b.setPadding(14,13,14,13);b.setBackground(shape(panel2,16));LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.bottomMargin=10;content.addView(b,lp);b.setOnClickListener(v->r.run());}
    void hero(String eyebrow,String title,String detail){LinearLayout box=vertical();box.setPadding(18,20,18,20);box.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{Color.rgb(80,57,29),Color.rgb(36,34,43),Color.rgb(26,35,54)}));TextView e=label(eyebrow.toUpperCase(new Locale("tr","TR")),10,gold,true);e.setLetterSpacing(.1f);box.addView(e);TextView h=label(title,25,white,true);h.setPadding(0,9,0,7);box.addView(h);TextView d=text(detail,13,muted);d.setLineSpacing(4,1);box.addView(d);LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.bottomMargin=16;content.addView(box,p);}
    void stat(String title,String value){LinearLayout c=vertical();c.setPadding(13,14,13,14);c.setBackground(shape(panel,16));c.addView(label(title,10,muted,true));TextView v=label(value,18,white,true);v.setPadding(0,6,0,0);c.addView(v);content.addView(c,new LinearLayout.LayoutParams(-1,-2));}
    void refresh(){save();show(screen);}
    void home(){
        hero("Şirket merkezi","Şehrin yeni patronu sensin.","Arsanı al, ekibini kur ve şehrin siluetini değiştirecek projelere imza at.");
        section("ŞİRKETİN");stat("İTİBAR  •  SEVİYE  •  EKİP",reputation+"     /     "+level+"     /     "+workers+" kişi");gap(14);
        section("ŞANTİYE DURUMU");card(project?"AKTİF PROJE  ·  "+projectName:"YENİ BAŞLANGIÇ",project?stages[Math.min(projectStage,4)]+"\nProje ilerlemesi: "+(projectStage*25)+"%":"Henüz şantiyen yok. Projeler ekranından ilk arsana yatırım yap.");
        if(project){progressLabel=text("ŞANTİYE İLERLEMESİ  ·  "+constructionProgress+"%",11,muted);content.addView(progressLabel);workBar=new ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal);workBar.setMax(100);workBar.setProgress(constructionProgress);workBar.setProgressTintList(android.content.res.ColorStateList.valueOf(gold));workBar.setProgressBackgroundTintList(android.content.res.ColorStateList.valueOf(panel2));LinearLayout.LayoutParams bp=new LinearLayout.LayoutParams(-1,8);bp.topMargin=10;bp.bottomMargin=14;content.addView(workBar,bp);}
        action("GÜNÜ İLERLET  →",()->{if(workRunning){msg("Şantiye çalışırken gün ilerletme kullanılamaz.");return;}day++;money=Math.max(0,money-workers*1800);refresh();});
        secondary("Projeler ekranına git",()->show("projects"));
    }
    void projects(){
        hero("Yatırım ve inşaat","Projeni hayata geçir.","Her yatırımın bir maliyeti var. Bütçeni yönet, aşamaları tamamla ve projeni kârla teslim et.");
        if(!hasLand){section("ARSA FIRSATI");card("ÇANKAYA  /  KONUT ALANI","Şehir merkezine yakın, gelişen bölgede ilk arsan.\n\nSatın alma: "+cash(650000));action("ARSAYI SATIN AL  ·  650.000 ₺",()->{if(money>=650000){money-=650000;hasLand=true;refresh();}else msg("Bütçen yetersiz. Gerekli tutar: "+cash(650000-money));});}
        else if(!project){section("PROJE KATALOĞU");card("AİLE APARTMANI  ·  3 KAT","Modern aile konutları\nTahmini satış: 2.650.000 ₺\nİnşaat maliyeti: 1.540.000 ₺");action("İNŞAATI BAŞLAT",()->{project=true;projectStage=0;refresh();});}
        else {section("ŞANTİYE KONTROLÜ");card(projectName,stages[Math.min(projectStage,4)]+"\n\nAşama "+projectStage+" / 4  ·  "+(projectStage*25)+"% tamamlandı");if(projectStage<4){if(workRunning)secondary("ŞANTİYE ÇALIŞIYOR · "+constructionProgress+"%",()->{});else action("ŞANTİYEYİ ÇALIŞTIR  ·  "+cash(stageCosts[projectStage]),()->{int cost=stageCosts[projectStage];if(money>=cost){money-=cost;constructionProgress=0;workRunning=true;save();show(screen);}else msg("Bu aşama için "+cash(cost-money)+" daha gerekiyor.");});}else action("PROJEYİ TESLİM ET  ·  +2.650.000 ₺",()->{money+=2650000;project=false;hasLand=false;projectStage=0;reputation+=8;level=Math.max(level,2);refresh();});}
        secondary("Şehir merkezine dön",()->show("home"));
    }
    void company(){
        hero("İşletme yönetimi","Güçlü ekip, büyük işler.","İtibarını yükselt, çalışanlarını artır ve daha büyük projelerin kapısını aç.");
        section("ŞİRKET ÖZETİ");card("ŞİRKET SEVİYESİ  "+level,"İtibar: "+reputation+" puan\nÇalışan: "+workers+" kişi\nGünlük şantiye gideri: "+cash(workers*1800));
        section("EKİP YÖNETİMİ");card("Yeni usta ve işçiler","İşe alım bedeli: 45.000 ₺\nHer çalışan günlük 1.800 ₺ gider oluşturur.");action("1 ÇALIŞAN İŞE AL  ·  45.000 ₺",()->{if(money>=45000){money-=45000;workers++;refresh();}else msg("Bütçen yetersiz.");});
        section("ŞİRKET GELİŞİMİ");card("Seviye yükselt","Şirketini büyüt, itibar kazan ve yeni iş fırsatlarına hazırlan.");action("ŞİRKETİ GELİŞTİR  ·  300.000 ₺",()->{if(money>=300000){money-=300000;level++;reputation+=5;refresh();}else msg("Bütçen yetersiz.");});
    }
    void bank(){
        hero("Finans merkezi","Nakit akışını yönet.","Krediler kısa vadeli destek sağlar. Faiz ve geri ödeme yükünü hesaba kat.");
        section("KREDİ DURUMU");card(loanActive?"AKTİF KREDİ":"İŞLETME KREDİSİ",loanActive?"Kullanılan kredi: 500.000 ₺\nGeri ödeme: 560.000 ₺":"Kredi tutarı: 500.000 ₺\nToplam geri ödeme: 560.000 ₺\nFaiz dahil maliyet: 60.000 ₺");
        if(!loanActive)action("500.000 ₺ KREDİ KULLAN",()->{money+=500000;loanActive=true;refresh();});
        else action("KREDİYİ KAPAT  ·  560.000 ₺",()->{if(money>=560000){money-=560000;loanActive=false;refresh();}else msg("Ödeme için "+cash(560000-money)+" daha gerekiyor.");});
        section("KASA");card("Şirket kasası",cash(money)+"\nBütçeni inşaat aşamaları ve günlük giderler için dengeli kullan.");
    }
    void msg(String s){new AlertDialog.Builder(this).setMessage(s).setPositiveButton("TAMAM",null).show();}
}
