package com.lionapp1.insaatkrali;

import android.app.*;
import android.os.Bundle;
import android.content.*;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.*;
import android.widget.*;
import java.text.NumberFormat;
import java.util.Locale;

public class MainActivity extends Activity {
    int money=2500000, day=1, reputation=10, workers=3, level=1, projectStage=0;
    boolean hasLand=false, project=false;
    String projectName="—", screen="home";
    final int[] stageCosts={350000,520000,410000,260000};
    final String[] stages={"Arsa bekliyor","Temel ve hafriyat","Kaba inşaat","İnce işler","Teslimata hazır"};
    LinearLayout root, content, nav;
    TextView balance;
    android.content.SharedPreferences prefs;
    final int bg=Color.rgb(13,19,31), panel=Color.rgb(24,33,49), gold=Color.rgb(255,190,65), white=Color.WHITE, muted=Color.rgb(170,183,202);

    @Override public void onCreate(Bundle b){super.onCreate(b); getWindow().setStatusBarColor(bg); getWindow().setNavigationBarColor(bg); prefs=getSharedPreferences("career",0); load(); show("home");}
    String cash(int n){return NumberFormat.getCurrencyInstance(new Locale("tr","TR")).format(n);}
    void save(){prefs.edit().putInt("money",money).putInt("day",day).putInt("rep",reputation).putInt("workers",workers).putInt("level",level).putInt("stage",projectStage).putBoolean("land",hasLand).putBoolean("project",project).putString("pname",projectName).apply();}
    void load(){money=prefs.getInt("money",money);day=prefs.getInt("day",day);reputation=prefs.getInt("rep",reputation);workers=prefs.getInt("workers",workers);level=prefs.getInt("level",level);projectStage=prefs.getInt("stage",projectStage);hasLand=prefs.getBoolean("land",false);project=prefs.getBoolean("project",false);projectName=prefs.getString("pname","—");}
    TextView text(String s,int size,int color){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);return t;}
    void show(String page){
        screen=page; root=new LinearLayout(this);root.setOrientation(1);root.setBackgroundColor(bg);root.setPadding(20,18,20,12);
        ScrollView scroll=new ScrollView(this); content=new LinearLayout(this);content.setOrientation(1);content.setPadding(0,4,0,18);scroll.addView(content);
        TextView brand=text("İNŞAAT KRALI  /  "+page.toUpperCase(new Locale("tr","TR")),13,gold);brand.setTypeface(null,1);root.addView(brand);
        balance=text(cash(money)+"   •   Gün "+day,18,white);balance.setPadding(0,10,0,16);root.addView(balance);
        root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));
        nav=new LinearLayout(this);nav.setOrientation(0);nav.setBackgroundColor(panel);String[] names={"Şehir","Projeler","Şirket","Banka"};String[] ids={"home","projects","company","bank"};
        for(int i=0;i<names.length;i++){final String id=ids[i];Button b=button(names[i]);b.setTextSize(12);b.setPadding(3,12,3,12);nav.addView(b,new LinearLayout.LayoutParams(0,-2,1));b.setOnClickListener(v->show(id));}
        root.addView(nav);setContentView(root);
        if(page.equals("home"))home();else if(page.equals("projects"))projects();else if(page.equals("company"))company();else if(page.equals("bank"))bank();
    }
    Button button(String label){Button b=new Button(this);b.setText(label);b.setAllCaps(false);b.setTextColor(white);b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(panel));return b;}
    void card(String title,String body){LinearLayout box=new LinearLayout(this);box.setOrientation(1);box.setPadding(16,14,16,14);box.setBackgroundTintList(null);box.setBackgroundColor(panel);TextView h=text(title,17,gold);h.setTypeface(null,1);box.addView(h);TextView d=text(body,14,muted);d.setPadding(0,8,0,0);box.addView(d);LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.bottomMargin=12;content.addView(box,lp);}
    void action(String label,Runnable r){Button b=button(label);LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.bottomMargin=8;content.addView(b,lp);b.setOnClickListener(v->r.run());}
    void refresh(){save();show(screen);}
    void home(){
        card("Şirket merkezi","İtibar "+reputation+"  •  Seviye "+level+"  •  Çalışan "+workers+" kişi");
        card("Şehrin fırsatı","Yeni konut projeleri için talep yükseliyor. Doğru yatırımla şirketini büyüt.");
        card("Aktif proje",project?projectName+"\n"+stages[Math.min(projectStage,4)]: "Henüz aktif inşaatın yok. Projeler ekranından arsa satın al.");
        action("Günü ilerlet  →",()->{day++;if(project&&projectStage<4){money-=workers*1800; if(money<0)money=0;}refresh();});
        action("Projeleri görüntüle",()->show("projects"));
    }
    void projects(){
        card("Konut projeleri","Küçük başlayıp büyük projelere ilerle. Her aşama maliyet ve zaman ister.");
        if(!hasLand){card("Boş arsa • Çankaya","Satın alma bedeli: "+cash(650000)+"\nİlk yatırımını yap, şantiyeni kur.");action("Arsayı satın al — 650.000 ₺",()->{if(money>=650000){money-=650000;hasLand=true;refresh();}else msg("Yeterli paran yok.");});}
        else if(!project){card("Proje seçimi","3 katlı aile apartmanı\nTahmini satış: 2.650.000 ₺\nToplam inşaat maliyeti: 1.540.000 ₺");action("Apartman projesini başlat",()->{project=true;projectName="Çankaya Aile Apartmanı";projectStage=0;refresh();});}
        else {card(projectName,stages[Math.min(projectStage,4)]+"\nAşama "+projectStage+"/4");if(projectStage<4)action("İnşaat aşamasını tamamla — "+cash(stageCosts[projectStage]),()->{int cost=stageCosts[projectStage];if(money>=cost){money-=cost;projectStage++;day+=2;refresh();}else msg("Bu aşama için "+cash(cost-money)+" daha gerekiyor.");});else action("Projeyi teslim et ve sat — 2.650.000 ₺",()->{money+=2650000;project=false;hasLand=false;projectStage=0;reputation+=8;level=Math.max(level,2);refresh();});}
    }
    void company(){card("Şirket yönetimi","İş gücü, itibar ve büyüme");card("Personel","Mevcut ekip: "+workers+" kişi\nYeni çalışan maliyeti: 45.000 ₺");action("1 çalışan işe al",()->{if(money>=45000){money-=45000;workers++;refresh();}else msg("Bütçe yetersiz.");});action("Şirket seviyesini yükselt — 300.000 ₺",()->{if(money>=300000){money-=300000;level++;reputation+=5;refresh();}else msg("Bütçe yetersiz.");});}
    void bank(){card("Banka ve finans","Kredi alarak sermayeni güçlendir. Borçlarını yönet.");card("İşletme kredisi","Kredi: 500.000 ₺\nGeri ödeme: 560.000 ₺ (faiz dahil)");action("500.000 ₺ kredi kullan",()->{money+=500000;refresh();});action("Krediyi geri öde — 560.000 ₺",()->{if(money>=560000){money-=560000;refresh();}else msg("Ödeme için paran yeterli değil.");});}
    void msg(String s){new AlertDialog.Builder(this).setMessage(s).setPositiveButton("Tamam",null).show();}
}
