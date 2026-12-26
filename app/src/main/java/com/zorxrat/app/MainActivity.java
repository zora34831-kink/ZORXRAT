package com.zorxrat.app;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.*;
import android.text.InputType;
import java.util.Locale;

public class MainActivity extends Activity {
    private final int BG=Color.rgb(4,13,39), PANEL=Color.rgb(7,25,67), BLUE=Color.rgb(255,112,24), CYAN=Color.rgb(255,181,91), WHITE=Color.rgb(226,240,255), MUTED=Color.rgb(133,169,214);
    private LinearLayout root, content;
    private String username="";
    private int dp(float v){ return (int)(v*getResources().getDisplayMetrics().density+.5f); }
    @Override public void onCreate(Bundle b){ super.onCreate(b); getWindow().setStatusBarColor(BG); getWindow().setNavigationBarColor(BG); showLogin(); }
    private GradientDrawable shape(int color,int stroke,int radius){
        GradientDrawable d=new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{color,Color.rgb(5,20,55)});
        d.setCornerRadius(dp(radius)); if(stroke!=0)d.setStroke(dp(1),stroke); return d;
    }
    private TextView text(String s,int size,int color,boolean bold){
        TextView t=new TextView(this); t.setText(s); t.setTextColor(color); t.setTextSize(size); t.setTypeface(Typeface.create("sans-serif",bold?Typeface.BOLD:Typeface.NORMAL)); return t;
    }
    private LinearLayout column(){ LinearLayout l=new LinearLayout(this); l.setOrientation(1); return l; }
    private LinearLayout row(){ LinearLayout l=new LinearLayout(this); l.setOrientation(0); l.setGravity(Gravity.CENTER_VERTICAL); return l; }
    private void base(){
        root=column(); root.setBackgroundColor(BG);
        ScrollView scroll=new ScrollView(this); scroll.setFillViewport(true);
        content=column(); content.setPadding(dp(20),dp(18),dp(20),dp(22));
        scroll.addView(content); root.addView(scroll,new LinearLayout.LayoutParams(-1,-1)); setContentView(root);
    }
    private void showLogin(){
        base(); content.setGravity(Gravity.CENTER);
        TextView logo=text("ZORXRAT",32,CYAN,true); logo.setLetterSpacing(.16f); logo.setGravity(Gravity.CENTER);
        content.addView(logo,new LinearLayout.LayoutParams(-1,dp(60)));
        TextView sub=text("SECURE ACCESS  /  CONTROL INTERFACE",10,MUTED,true); sub.setGravity(Gravity.CENTER); content.addView(sub);
        View gap=new View(this); content.addView(gap,new LinearLayout.LayoutParams(1,dp(34)));
        LinearLayout card=column(); card.setPadding(dp(20),dp(24),dp(20),dp(22)); card.setBackground(shape(PANEL,BLUE,22));
        TextView title=text("WELCOME BACK",18,WHITE,true); title.setGravity(Gravity.CENTER); card.addView(title);
        TextView hint=text("Masuk menggunakan akun Anda",12,MUTED,false); hint.setGravity(Gravity.CENTER); LinearLayout.LayoutParams hp=new LinearLayout.LayoutParams(-1,-2); hp.bottomMargin=dp(22); card.addView(hint,hp);
        EditText user=field("Username",InputType.TYPE_CLASS_TEXT); card.addView(user,fieldParams());
        EditText pass=field("Password",InputType.TYPE_CLASS_TEXT|InputType.TYPE_TEXT_VARIATION_PASSWORD); LinearLayout.LayoutParams pp=fieldParams(); pp.topMargin=dp(12); card.addView(pass,pp);
        TextView login=button("LOGIN  →"); LinearLayout.LayoutParams bp=new LinearLayout.LayoutParams(-1,dp(52)); bp.topMargin=dp(20); card.addView(login,bp);
        TextView foot=text("Akses demo lokal • Tidak ada koneksi server",10,MUTED,false); foot.setGravity(Gravity.CENTER); LinearLayout.LayoutParams fp=new LinearLayout.LayoutParams(-1,-2); fp.topMargin=dp(18); card.addView(foot,fp);
        content.addView(card,new LinearLayout.LayoutParams(-1,-2));
        login.setOnClickListener(v->{String u=user.getText().toString().trim(), p=pass.getText().toString(); if(u.isEmpty()||p.isEmpty()){Toast.makeText(this,"Isi username dan password terlebih dahulu",Toast.LENGTH_SHORT).show();return;} username=u; showDashboard();});
    }
    private EditText field(String hint,int type){
        EditText e=new EditText(this); e.setSingleLine(true); e.setTextColor(WHITE); e.setHintTextColor(MUTED); e.setHint(hint); e.setTextSize(14); e.setInputType(type); e.setPadding(dp(15),0,dp(15),0); e.setBackground(shape(Color.rgb(39,18,9),CYAN,13)); return e;
    }
    private LinearLayout.LayoutParams fieldParams(){return new LinearLayout.LayoutParams(-1,dp(52));}
    private TextView button(String s){ TextView t=text(s,14,WHITE,true); t.setGravity(Gravity.CENTER); t.setBackground(shape(BLUE,CYAN,14)); t.setElevation(dp(5)); return t; }
    private void showDashboard(){
        base();
        LinearLayout top=row(); TextView menu=text("☰",26,CYAN,true); top.addView(menu); TextView hello=text("   Hai, "+username,19,WHITE,true); top.addView(hello,new LinearLayout.LayoutParams(0,-2,1)); TextView help=text("◉   ◎",20,CYAN,true); top.addView(help); content.addView(top);
        TextView status=text("ZORXRAT  /  PERSONAL INTERFACE",10,MUTED,true); LinearLayout.LayoutParams sp=new LinearLayout.LayoutParams(-1,-2); sp.topMargin=dp(8); sp.bottomMargin=dp(16); content.addView(status,sp);
        LinearLayout banner=column(); banner.setGravity(Gravity.CENTER); banner.setPadding(dp(18),dp(22),dp(18),dp(22)); banner.setBackground(shape(Color.rgb(116,47,10),CYAN,20));
        TextView b1=text("ZORXRAT",25,WHITE,true); b1.setLetterSpacing(.12f); banner.addView(b1); TextView b2=text("ADVANCED VISUAL CONTROL PANEL",10,Color.rgb(255,220,184),true); banner.addView(b2); content.addView(banner);
        section("QUICK ACCESS");
        LinearLayout info=row(); info.addView(metric("SYSTEM","READY"),new LinearLayout.LayoutParams(0,dp(76),1)); info.addView(metric("MODE","LOCAL DEMO"),new LinearLayout.LayoutParams(0,dp(76),1)); content.addView(info);
        section("SELECT MODULE");
        String[] names={"DELAY INVISIBLE","DELAY + VISUAL EFFECT","INTERFACE PREVIEW","ANIMATION TEST"};
        for(int i=0;i<names.length;i+=2){ LinearLayout r=row(); r.addView(module(names[i],i==0),new LinearLayout.LayoutParams(0,dp(132),1)); View spacer=new View(this); r.addView(spacer,new LinearLayout.LayoutParams(dp(12),1)); r.addView(module(names[i+1],false),new LinearLayout.LayoutParams(0,dp(132),1)); LinearLayout.LayoutParams rp=new LinearLayout.LayoutParams(-1,-2); rp.topMargin=dp(10); content.addView(r,rp); }
        section("SIMULATION SETTINGS");
        TextView infoText=text("Mode ini hanya menampilkan simulasi visual di aplikasi. Tidak mengirim paket, mengakses perangkat lain, atau menjalankan fungsi crash.",12,MUTED,false); infoText.setPadding(dp(14),dp(14),dp(14),dp(14)); infoText.setBackground(shape(PANEL,BLUE,14)); content.addView(infoText);
        TextView start=button("START VISUAL PREVIEW"); LinearLayout.LayoutParams st=new LinearLayout.LayoutParams(-1,dp(52)); st.topMargin=dp(16); content.addView(start,st);
        start.setOnClickListener(v->{Toast.makeText(this,"Visual preview dimulai",Toast.LENGTH_SHORT).show(); AlphaAnimation a=new AlphaAnimation(.55f,1f);a.setDuration(500);start.startAnimation(a);});
        LinearLayout nav=row(); nav.setGravity(Gravity.CENTER); nav.setPadding(0,dp(15),0,0); String[] tabs={"⌂  HOME","▦  MODULES","◷  HISTORY","⚙  PROFILE"}; for(String tab:tabs){TextView t=text(tab,9,CYAN,true);t.setGravity(Gravity.CENTER);nav.addView(t,new LinearLayout.LayoutParams(0,dp(38),1));} content.addView(nav);
        menu.setOnClickListener(v->new AlertDialog.Builder(this).setItems(new String[]{"Dashboard","Logout"},(d,w)->{if(w==1)showLogin();}).show());
        help.setOnClickListener(v->new AlertDialog.Builder(this).setTitle("ZORXRAT").setMessage("Antarmuka demo lokal. Semua modul hanya simulasi visual.").setPositiveButton("OK",null).show());
    }
    private View metric(String a,String b){ LinearLayout l=column();l.setGravity(Gravity.CENTER);l.setBackground(shape(PANEL,BLUE,14));TextView x=text(a,9,MUTED,true);TextView y=text(b,14,CYAN,true);l.addView(x);l.addView(y);return l;}
    private View module(String s,boolean selected){ LinearLayout l=column();l.setPadding(dp(13),dp(13),dp(10),dp(10));l.setBackground(shape(selected?Color.rgb(155,67,12):PANEL,selected?CYAN:BLUE,16));TextView icon=text(selected?"◈":"◇",22,CYAN,true);l.addView(icon);TextView title=text(s,11,WHITE,true);LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.topMargin=dp(13);l.addView(title,p);TextView tag=text("READY  /  LOCAL",8,MUTED,true);l.addView(tag);l.setOnClickListener(v->{Toast.makeText(this,s+" dipilih",Toast.LENGTH_SHORT).show();});return l;}
    private void section(String s){TextView t=text(s,11,CYAN,true);t.setLetterSpacing(.12f);LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.topMargin=dp(22);p.bottomMargin=dp(10);content.addView(t,p);}
}
