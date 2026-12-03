package com.lionapp1.insaatkrali;

import android.app.*;
import android.os.*;
import android.content.*;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.*;
import android.widget.*;
import java.text.NumberFormat;
import java.util.Locale;

public class MainActivity extends Activity {
    int money=10000000, day=1, reputation=10, workers=5, level=1, projectStage=0, progress=0;
    boolean hasLand=false, project=false, running=false, loan=false;
    String page="home", district="Çankaya", projectName="Aile Apartmanı";
    final int[] costs={350000,520000,410000,260000};
    final String[] stages={"Arsa hazır","Temel ve hafriyat","Kaba inşaat","İnce işler","Teslimata hazır"};
    final int bg=Color.rgb(12,24,38), panel=Color.rgb(22,40,57), panel2=Color.rgb(31,55,74), gold=Color.rgb(255,190,65), white=Color.rgb(240,246,250), muted=Color.rgb(151,174,190), green=Color.rgb(85,205,150);
    LinearLayout root, main, sidebar, left;
    TextView balance, stageText;
    ProgressBar progressBar;
    SharedPreferences prefs;
    Handler handler=new Handler(Looper.getMainLooper());
    Runnable tick=new Runnable(){public void run(){if(!running)return;progress=Math.min(100,progress+5);if(progress>=100){running=false;projectStage=Math.min(4,projectStage+1);day++;if(projectStage==4)msg("İnşaat tamamlandı! Projeni satışa hazır hale getirdin.");}save();render();if(running)handler.postDelayed(this,1000);}};
    @Override public void onCreate(Bundle b){super.onCreate(b);getWindow().setStatusBarColor(bg);getWindow().setNavigationBarColor(bg);prefs=getSharedPreferences("career",0);load();render();if(running)handler.postDelayed(tick,1000);}
    String cash(int n){return NumberFormat.getCurrencyInstance(new Locale("tr","TR")).format(n);}
    void save(){prefs.edit().putInt("money",money).putInt("day",day).putInt("rep",reputation).putInt("workers",workers).putInt("level",level).putInt("stage",projectStage).putInt("progress",progress).putBoolean("running",running).putBoolean("land",hasLand).putBoolean("project",project).putBoolean("loan",loan).putString("district",district).apply();}
    void load(){money=prefs.getInt("money",money);day=prefs.getInt("day",day);reputation=prefs.getInt("rep",reputation);workers=prefs.getInt("workers",workers);level=prefs.getInt("level",level);projectStage=prefs.getInt("stage",projectStage);progress=prefs.getInt("progress",0);running=prefs.getBoolean("running",false);hasLand=prefs.getBoolean("land",false);project=prefs.getBoolean("project",false);loan=prefs.getBoolean("loan",false);district=prefs.getString("district",district);}
    TextView txt(String s,int size,int color,boolean bold){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);t.setGravity(Gravity.CENTER_VERTICAL);t.setIncludeFontPadding(false);if(bold)t.setTypeface(Typeface.create("sans-serif-medium",Typeface.BOLD));return t;}
    GradientDrawable shape(int color,int radius){GradientDrawable d=new GradientDrawable();d.setColor(color);d.setCornerRadius(radius);return d;}
    LinearLayout col(){LinearLayout l=new LinearLayout(this);l.setOrientation(1);return l;}
    LinearLayout row(){LinearLayout l=new LinearLayout(this);l.setOrientation(0);l.setGravity(Gravity.CENTER_VERTICAL);return l;}
    void render(){
        root=col();root.setPadding(10,8,10,8);root.setBackgroundColor(bg);
        LinearLayout top=row();top.setPadding(14,8,14,8);top.setBackground(shape(panel,14));
        TextView brand=txt("İNŞAAT KRALI",17,gold,true);top.addView(brand,new LinearLayout.LayoutParams(0,-2,1));
        top.addView(txt("KASA  "+cash(money),15,white,true));TextView dayLabel=txt("  •  GÜN "+day+"  ",12,muted,true);top.addView(dayLabel);TextView home=txt("⌂",22,gold,true);home.setPadding(12,0,4,0);home.setOnClickListener(v->go("home"));top.addView(home);root.addView(top);
        LinearLayout body=row();LinearLayout.LayoutParams bp=new LinearLayout.LayoutParams(-1,0,1);bp.topMargin=8;root.addView(body,bp);
        left=col();left.setPadding(5,8,5,8);left.setBackground(shape(panel,14));body.addView(left,new LinearLayout.LayoutParams(112,-1));
        String[][] menu={{"⌂","Ana ekran","home"},{"▦","Arsalar","land"},{"⌂","Projeler","projects"},{"♙","Şirketim","company"},{"₺","Banka","bank"}};
        for(String[] item:menu){TextView b=txt(item[0]+"  "+item[1],12,page.equals(item[2])?gold:muted,true);b.setPadding(9,13,5,13);b.setBackground(shape(page.equals(item[2])?panel2:Color.TRANSPARENT,10));b.setOnClickListener(v->go(item[2]));LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.bottomMargin=5;left.addView(b,lp);}
        ScrollView scroll=new ScrollView(this);scroll.setFillViewport(true);main=col();main.setPadding(12,4,12,12);scroll.addView(main);LinearLayout.LayoutParams cp=new LinearLayout.LayoutParams(0,-1,1);cp.leftMargin=8;cp.rightMargin=8;body.addView(scroll,cp);
        sidebar=col();sidebar.setPadding(12,12,12,12);sidebar.setBackground(shape(panel,14));body.addView(sidebar,new LinearLayout.LayoutParams(190,-1));
        if(page.equals("home"))homeScreen();else if(page.equals("land"))landScreen();else if(page.equals("projects"))projectScreen();else if(page.equals("company"))companyScreen();else bankScreen();
        sideInfo();
        setContentView(root);
    }
    void go(String p){page=p;render();}
    void title(String over,String headline,String sub){main.addView(txt(over.toUpperCase(new Locale("tr","TR")),10,gold,true));TextView h=txt(headline,22,white,true);LinearLayout.LayoutParams hp=new LinearLayout.LayoutParams(-1,-2);hp.topMargin=5;main.addView(h,hp);TextView d=txt(sub,12,muted,false);d.setPadding(0,5,0,12);main.addView(d);}
    void card(String head,String detail){LinearLayout c=col();c.setPadding(13,12,13,12);c.setBackground(shape(panel,12));c.addView(txt(head,14,white,true));TextView d=txt(detail,12,muted,false);d.setPadding(0,7,0,0);c.addView(d);LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.bottomMargin=9;main.addView(c,lp);}
    void button(String label,Runnable action){TextView b=txt(label,12,bg,true);b.setGravity(Gravity.CENTER);b.setPadding(12,12,12,12);b.setBackground(shape(gold,10));LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.bottomMargin=8;main.addView(b,lp);b.setOnClickListener(v->action.run());}
    void smallButton(String label,Runnable action){TextView b=txt(label,11,white,true);b.setGravity(Gravity.CENTER);b.setPadding(9,10,9,10);b.setBackground(shape(panel2,9));LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.bottomMargin=7;main.addView(b,lp);b.setOnClickListener(v->action.run());}
    void homeScreen(){
        title("Şirket merkezi","Şehrin yeni patronu sensin","İstanbul’dan başlayıp şirketini büyüt. Arsa seç, projeni kur ve kazancını yeniden yatır.");
        LinearLayout stats=row();String[] vals={"İTİBAR  "+reputation,"SEVİYE  "+level,"EKİP  "+workers};for(String s:vals){TextView t=txt(s,11,white,true);t.setGravity(Gravity.CENTER);t.setPadding(8,14,8,14);t.setBackground(shape(panel,10));LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(0,-2,1);p.rightMargin=6;stats.addView(t,p);}main.addView(stats);
        main.addView(txt("ŞEHİR HARİTASI  •  ANKARA",11,muted,true));TextView map=txt("  ÇANKAYA      YENİMAHALLE\n\n     ●  Merkez       ●  Gelişen bölge\n\n  ETİMESGUT      KEÇİÖREN",13,white,true);map.setGravity(Gravity.CENTER);map.setPadding(8,12,8,12);map.setBackground(shape(panel2,12));LinearLayout.LayoutParams mp=new LinearLayout.LayoutParams(-1,128);mp.topMargin=7;mp.bottomMargin=10;main.addView(map,mp);map.setOnClickListener(v->go("land"));
        card("ŞANTİYE DURUMU",project?projectName+" • "+stages[Math.min(projectStage,4)]+"\nİlerleme: "+progress+"%":"Henüz aktif şantiyen yok. Arsalar ekranından ilk yatırımını yap.");
        if(project){stageText=txt("ŞANTİYE İLERLEMESİ  "+progress+"%",11,muted,true);main.addView(stageText);progressBar=new ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal);progressBar.setMax(100);progressBar.setProgress(progress);LinearLayout.LayoutParams pp=new LinearLayout.LayoutParams(-1,9);pp.topMargin=5;pp.bottomMargin=10;main.addView(progressBar,pp);}
        button("ARSALARI KEŞFET  →",()->go("land"));smallButton("Şirket yönetimine git",()->go("company"));
    }
    void landScreen(){
        title("Arsa portföyü","Kârlı arsayı kap","İlçe seç, arazi fiyatını incele ve bütçene göre yatırım yap.");
        String[] areas={"Çankaya","Yenimahalle","Etimesgut"};int[] prices={650000,420000,290000};
        for(int i=0;i<areas.length;i++){final String area=areas[i];final int price=prices[i];card("ANKARA  /  "+area.toUpperCase(new Locale("tr","TR")), "Konut imarlı arsa • 650–900 m²\nArsa bedeli: "+cash(price)+"\nTahmini proje satış değeri: "+cash(price+2650000));button((hasLand&&district.equals(area)?"SEÇİLİ ARSA":"ARSAYI SATIN AL  ·  "+cash(price)),()->{if(hasLand){msg("Portföyünde zaten bir arsa var. Önce projeni tamamla.");return;}if(money<price){msg("Bütçen yetersiz. Eksik: "+cash(price-money));return;}money-=price;hasLand=true;district=area;save();render();});}
    }
    void projectScreen(){
        title("Proje tasarımı","Projeni hayata geçir","Yapı tipini ve bütçeni belirle. İnşaatı başlattığında şantiye gerçek zamanlı ilerler.");
        if(!hasLand){card("ÖNCE ARSA AL","Proje oluşturmak için Arsalar ekranından bir arsa satın al.");button("ARSALARA GİT",()->go("land"));return;}
        if(!project){card("AİLE APARTMANI  ·  3 KAT","Arsa: "+district+"\nTahmini satış: 2.650.000 ₺\nİnşaat bütçesi: 1.540.000 ₺");card("PROJE ÖZETİ","Konut • 3 kat • Standart malzeme • Otopark");button("PROJEYİ ONAYLA VE İNŞAATI BAŞLAT",()->{project=true;projectStage=0;progress=0;save();render();});}
        else {card(projectName,stages[Math.min(projectStage,4)]+"\nAşama "+projectStage+" / 4 • "+progress+"% tamamlandı");if(projectStage<4){if(running)smallButton("ŞANTİYE ÇALIŞIYOR  ·  "+progress+"%",()->{});else button("ŞANTİYEYİ ÇALIŞTIR  ·  "+cash(costs[projectStage]),()->{if(money<costs[projectStage]){msg("Bu aşama için "+cash(costs[projectStage]-money)+" daha gerekiyor.");return;}money-=costs[projectStage];progress=0;running=true;save();render();handler.removeCallbacks(tick);handler.postDelayed(tick,1000);});}else button("PROJEYİ TESLİM ET  ·  +2.650.000 ₺",()->{money+=2650000;project=false;hasLand=false;projectStage=0;progress=0;reputation+=8;level=Math.max(2,level);save();msg("Tebrikler! Projeni teslim ettin.");render();});}
    }
    void companyScreen(){title("Şirket yönetimi","Büyüyen bir holding","Ekibini geliştir, günlük giderlerini izle ve yeni projelere hazırlan.");card("ŞİRKET ÖZETİ","Seviye: "+level+"\nİtibar: "+reputation+"\nÇalışan: "+workers+" kişi\nGünlük ekip gideri: "+cash(workers*1800));button("1 ÇALIŞAN İŞE AL  ·  45.000 ₺",()->{if(money<45000){msg("Bütçen yetersiz.");return;}money-=45000;workers++;save();render();});button("ŞİRKETİ GELİŞTİR  ·  300.000 ₺",()->{if(money<300000){msg("Bütçen yetersiz.");return;}money-=300000;level++;reputation+=5;save();render();});}
    void bankScreen(){title("Banka","Nakit akışını yönet","Kredi alırken faiz ve geri ödeme tutarını hesaba kat.");card(loan?"AKTİF KREDİ":"İŞLETME KREDİSİ",loan?"Kredi: 500.000 ₺\nGeri ödeme: 560.000 ₺":"Kredi tutarı: 500.000 ₺\nToplam geri ödeme: 560.000 ₺");button(loan?"KREDİYİ KAPAT  ·  560.000 ₺":"500.000 ₺ KREDİ KULLAN",()->{if(!loan){money+=500000;loan=true;}else if(money>=560000){money-=560000;loan=false;}else{msg("Ödeme için "+cash(560000-money)+" daha gerekiyor.");return;}save();render();});card("KASA HAREKETİ","Günlük ekip gideri: "+cash(workers*1800)+"\nMevcut bakiye: "+cash(money));}
    void sideInfo(){sidebar.addView(txt("ŞİRKET DURUMU",11,gold,true));sidebar.addView(txt("Kasa bakiyesi",10,muted,false));sidebar.addView(txt(cash(money),16,white,true));gapSide(10);sidebar.addView(txt("AKTİF PROJE",10,muted,true));sidebar.addView(txt(project?projectName:"Henüz proje yok",12,white,true));sidebar.addView(txt(project?stages[Math.min(projectStage,4)]:"Arsa alarak başla",10,muted,false));gapSide(12);sidebar.addView(txt("HIZLI İŞLEMLER",10,gold,true));TextView next=txt("Günü ilerlet  →",11,white,true);next.setPadding(8,11,8,11);next.setBackground(shape(panel2,9));LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.topMargin=8;sidebar.addView(next,p);next.setOnClickListener(v->{if(running){msg("Şantiye çalışırken günü ilerletemezsin.");return;}day++;money=Math.max(0,money-workers*1800);save();render();});TextView tip=txt("İpucu: Bütçeni aşama maliyetleri ve ekip giderleri için dengede tut.",10,muted,false);tip.setPadding(0,14,0,0);sidebar.addView(tip);}
    void gapSide(int h){View v=new View(this);sidebar.addView(v,new LinearLayout.LayoutParams(1,h));}
    void msg(String s){new AlertDialog.Builder(this).setMessage(s).setPositiveButton("TAMAM",null).show();}
    @Override protected void onDestroy(){handler.removeCallbacks(tick);save();super.onDestroy();}
}