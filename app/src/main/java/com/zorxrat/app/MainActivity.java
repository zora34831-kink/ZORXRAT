package com.zorxrat.app;

import android.app.*;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.*;
import android.text.InputType;

public class MainActivity extends Activity {
    private final int BG=0xFF06132F, CARD=0xFF0A2048, CARD2=0xFF0D2B5B, ORANGE=0xFFFF8A24, AMBER=0xFFFFB45E, WHITE=0xFFF4F7FF, MUTED=0xFF9CB3D4;
    private LinearLayout page;
    private String username="";
    private int d(float n){return (int)(n*getResources().getDisplayMetrics().density+.5f);}
    @Override public void onCreate(Bundle b){super.onCreate(b);getWindow().setStatusBarColor(0xFF030A18);getWindow().setNavigationBarColor(0xFF030A18);login();}
    private GradientDrawable bg(int c,int stroke,int radius){
        GradientDrawable g=new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{c,0xFF071832});
        g.setCornerRadius(d(radius));if(stroke!=0)g.setStroke(d(1),stroke);return g;
    }
    private TextView t(String s,int size,int color,boolean bold){
        TextView v=new TextView(this);v.setText(s);v.setTextSize(size);v.setTextColor(color);v.setTypeface(Typeface.create("sans-serif",bold?Typeface.BOLD:Typeface.NORMAL));return v;
    }
    private LinearLayout col(){LinearLayout l=new LinearLayout(this);l.setOrientation(1);return l;}
    private LinearLayout row(){LinearLayout l=new LinearLayout(this);l.setOrientation(0);l.setGravity(Gravity.CENTER_VERTICAL);return l;}
    private void shell(){
        ScrollView sc=new ScrollView(this);sc.setFillViewport(true);sc.setBackgroundColor(BG);
        page=col();page.setPadding(d(17),d(12),d(17),d(18));sc.addView(page);setContentView(sc);
    }
    private void login(){
        shell();page.setGravity(Gravity.CENTER);
        TextView logo=t("ZORXRAT",34,AMBER,true);logo.setGravity(Gravity.CENTER);logo.setLetterSpacing(.18f);page.addView(logo,new LinearLayout.LayoutParams(-1,d(58)));
        TextView sub=t("MEMBER ACCESS  •  SIGN IN",10,MUTED,true);sub.setGravity(Gravity.CENTER);page.addView(sub);
        LinearLayout box=col();box.setPadding(d(18),d(22),d(18),d(20));box.setBackground(bg(CARD,ORANGE,20));
        LinearLayout.LayoutParams bp=new LinearLayout.LayoutParams(-1,-2);bp.topMargin=d(30);page.addView(box,bp);
        TextView title=t("WELCOME BACK",17,WHITE,true);title.setGravity(Gravity.CENTER);box.addView(title);
        TextView desc=t("Masuk untuk membuka dashboard",11,MUTED,false);desc.setGravity(Gravity.CENTER);LinearLayout.LayoutParams dp=new LinearLayout.LayoutParams(-1,-2);dp.bottomMargin=d(20);box.addView(desc,dp);
        EditText u=input("Username",InputType.TYPE_CLASS_TEXT);box.addView(u,new LinearLayout.LayoutParams(-1,d(51)));
        EditText p=input("Password",InputType.TYPE_CLASS_TEXT|InputType.TYPE_TEXT_VARIATION_PASSWORD);LinearLayout.LayoutParams pp=new LinearLayout.LayoutParams(-1,d(51));pp.topMargin=d(11);box.addView(p,pp);
        TextView go=button("LOGIN  ›");LinearLayout.LayoutParams gp=new LinearLayout.LayoutParams(-1,d(50));gp.topMargin=d(19);box.addView(go,gp);
        go.setOnClickListener(v->{if(u.length()==0||p.length()==0){Toast.makeText(this,"Username dan password wajib diisi",Toast.LENGTH_SHORT).show();return;}username=u.getText().toString().trim();dashboard();});
        TextView note=t("LOCAL UI DEMO",9,MUTED,true);note.setGravity(Gravity.CENTER);LinearLayout.LayoutParams np=new LinearLayout.LayoutParams(-1,-2);np.topMargin=d(15);box.addView(note,np);
    }
    private EditText input(String hint,int type){
        EditText e=new EditText(this);e.setSingleLine(true);e.setTextSize(13);e.setTextColor(WHITE);e.setHintTextColor(MUTED);e.setHint(hint);e.setInputType(type);e.setPadding(d(14),0,d(14),0);e.setBackground(bg(0xFF06152F,0xFFB96A2D,12));return e;
    }
    private TextView button(String s){TextView v=t(s,13,0xFF1A130C,true);v.setGravity(Gravity.CENTER);v.setBackground(bg(ORANGE,AMBER,13));v.setElevation(d(4));return v;}
    private void section(String s){TextView v=t(s,12,AMBER,true);v.setLetterSpacing(.08f);LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.topMargin=d(17);p.bottomMargin=d(9);page.addView(v,p);}
    private void dashboard(){
        shell();
        LinearLayout head=row();TextView menu=t("☰",25,AMBER,true);head.addView(menu);
        TextView hello=t("  Hai, "+username,19,WHITE,true);head.addView(hello,new LinearLayout.LayoutParams(0,-2,1));
        TextView headset=t("♧   ◎",21,AMBER,true);head.addView(headset);page.addView(head);
        TextView tiny=t("ZORXRAT  /  DASHBOARD",9,MUTED,true);LinearLayout.LayoutParams tp=new LinearLayout.LayoutParams(-1,-2);tp.topMargin=d(5);page.addView(tiny,tp);
        LinearLayout banner=col();banner.setPadding(d(17),d(15),d(17),d(15));banner.setBackground(bg(0xFF71360F,ORANGE,18));
        TextView tag=t("FEATURED  •  ZORXRAT",9,0xFFFFD4A8,true);banner.addView(tag);
        TextView big=t("VISUAL CONTROL",21,WHITE,true);LinearLayout.LayoutParams bp=new LinearLayout.LayoutParams(-1,-2);bp.topMargin=d(6);banner.addView(big,bp);
        TextView small=t("A clean interface for local previews",10,0xFFFFD9B6,false);LinearLayout.LayoutParams sp=new LinearLayout.LayoutParams(-1,-2);sp.topMargin=d(3);banner.addView(small,sp);
        LinearLayout.LayoutParams banp=new LinearLayout.LayoutParams(-1,d(118));banp.topMargin=d(15);page.addView(banner,banp);
        section("PILIH MODE");
        LinearLayout chips=row();chips.addView(chip("01  BASIC"),new LinearLayout.LayoutParams(0,d(38),1));View gap=new View(this);chips.addView(gap,new LinearLayout.LayoutParams(d(8),1));chips.addView(chip("02  ADVANCED"),new LinearLayout.LayoutParams(0,d(38),1));page.addView(chips);
        section("DETAIL INPUT");
        LinearLayout fieldbox=col();fieldbox.setPadding(d(12),d(10),d(12),d(10));fieldbox.setBackground(bg(CARD,0xFFB96A2D,14));
        TextView label=t("TARGET LABEL",9,MUTED,true);fieldbox.addView(label);
        EditText target=input("Masukkan teks untuk preview",InputType.TYPE_CLASS_TEXT);target.setBackgroundColor(Color.TRANSPARENT);fieldbox.addView(target,new LinearLayout.LayoutParams(-1,d(42)));page.addView(fieldbox);
        section("SELECT MODULE");
        LinearLayout first=row();first.addView(module("DELAY INVISIBLE","LOCAL VISUAL PREVIEW",true),new LinearLayout.LayoutParams(0,d(142),1));View gap2=new View(this);first.addView(gap2,new LinearLayout.LayoutParams(d(10),1));first.addView(module("DELAY + EFFECT","ANIMATION PREVIEW",false),new LinearLayout.LayoutParams(0,d(142),1));page.addView(first);
        LinearLayout second=row();LinearLayout.LayoutParams rp=new LinearLayout.LayoutParams(-1,d(142));rp.topMargin=d(10);second.addView(module("INTERFACE TEST","LAYOUT PREVIEW",false),new LinearLayout.LayoutParams(0,d(142),1));View gap3=new View(this);second.addView(gap3,new LinearLayout.LayoutParams(d(10),1));second.addView(module("MOTION TEST","TRANSITION PREVIEW",false),new LinearLayout.LayoutParams(0,d(142),1));page.addView(second,rp);
        TextView start=button("START PREVIEW  ›");LinearLayout.LayoutParams st=new LinearLayout.LayoutParams(-1,d(49));st.topMargin=d(15);page.addView(start,st);
        start.setOnClickListener(v->{AlphaAnimation a=new AlphaAnimation(.45f,1f);a.setDuration(420);v.startAnimation(a);Toast.makeText(this,"Preview lokal dimulai",Toast.LENGTH_SHORT).show();});
        LinearLayout nav=row();nav.setGravity(Gravity.CENTER);nav.setBackground(bg(0xFF081A38,0xFF70411F,17));nav.setPadding(d(5),d(8),d(5),d(8));String[] tabs={"⌂\nHOME","▦\nMODULE","◷\nHISTORY","⚙\nTOOLS"};for(int i=0;i<tabs.length;i++){TextView n=t(tabs[i],10,i==0?AMBER:MUTED,true);n.setGravity(Gravity.CENTER);nav.addView(n,new LinearLayout.LayoutParams(0,d(48),1));}LinearLayout.LayoutParams np=new LinearLayout.LayoutParams(-1,-2);np.topMargin=d(16);page.addView(nav,np);
        menu.setOnClickListener(v->new AlertDialog.Builder(this).setItems(new String[]{"Dashboard","Logout"},(a,w)->{if(w==1)login();}).show());
        headset.setOnClickListener(v->new AlertDialog.Builder(this).setTitle("ZORXRAT").setMessage("Dashboard preview lokal. Modul hanya menjalankan animasi dan preview di aplikasi.").setPositiveButton("OK",null).show());
    }
    private View chip(String s){TextView v=t(s,10,WHITE,true);v.setGravity(Gravity.CENTER);v.setBackground(bg(CARD2,0xFFB96A2D,10));return v;}
    private View module(String title,String subtitle,boolean selected){
        LinearLayout c=col();c.setPadding(d(12),d(11),d(10),d(10));c.setBackground(bg(selected?0xFF81400F:CARD,selected?AMBER:0xFF9C5A2C,15));
        TextView icon=t(selected?"◈":"◇",23,AMBER,true);c.addView(icon);
        TextView name=t(title,11,WHITE,true);LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.topMargin=d(12);c.addView(name,p);
        TextView desc=t(subtitle,8,MUTED,false);LinearLayout.LayoutParams dp=new LinearLayout.LayoutParams(-1,-2);dp.topMargin=d(4);c.addView(desc,dp);
        TextView ready=t("●  READY",8,AMBER,true);LinearLayout.LayoutParams rp=new LinearLayout.LayoutParams(-1,-2);rp.topMargin=d(8);c.addView(ready,rp);
        c.setOnClickListener(v->Toast.makeText(this,title+" dipilih",Toast.LENGTH_SHORT).show());return c;
    }
}