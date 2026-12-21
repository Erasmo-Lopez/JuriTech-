package bo.juritech.app;

import android.app.*;
import android.os.*;
import android.graphics.Color;
import android.view.*;
import android.view.inputmethod.InputMethodManager;
import android.content.Context;
import android.widget.*;
import org.json.*;
import java.net.*;
import java.io.*;
import java.util.concurrent.*;

public class MainActivity extends Activity {
    LinearLayout chat; EditText input; Button send;
    final String navy="#0B1424", panel="#17263A", gold="#D6B45B", white="#F2F5FA";
    // For a safe public release, route API calls through a server you control.
    // This demo intentionally ships with no secret API key and will not incur charges.
    String apiKey="";
    ExecutorService worker=Executors.newSingleThreadExecutor();

    @Override public void onCreate(Bundle b){
        super.onCreate(b);
        getWindow().setStatusBarColor(Color.parseColor(navy));
        getWindow().setNavigationBarColor(Color.parseColor(navy));
        LinearLayout root=new LinearLayout(this); root.setOrientation(1); root.setBackgroundColor(Color.parseColor(navy));
        LinearLayout header=new LinearLayout(this); header.setPadding(18,18,18,14); header.setGravity(Gravity.CENTER_VERTICAL);
        TextView title=new TextView(this); title.setText("⚖  JuriTech"); title.setTextColor(Color.parseColor(gold)); title.setTextSize(23); title.setTypeface(null,1);
        TextView sub=new TextView(this); sub.setText("Asistente Jurídico Inteligente · Bolivia"); sub.setTextColor(Color.LTGRAY); sub.setTextSize(12);
        LinearLayout headtxt=new LinearLayout(this); headtxt.setOrientation(1); headtxt.addView(title); headtxt.addView(sub); header.addView(headtxt);
        root.addView(header);
        ScrollView scroll=new ScrollView(this); chat=new LinearLayout(this); chat.setOrientation(1); chat.setPadding(14,10,14,14); scroll.addView(chat);
        root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));
        addBubble("JuriTech","Bienvenido/a. Puedo ayudarte a comprender el Derecho boliviano, localizar normas y preparar borradores jurídicos. Verifica siempre las respuestas con fuentes oficiales o un profesional. ¿Cuál es tu consulta?",false);
        LinearLayout bottom=new LinearLayout(this); bottom.setPadding(10,10,10,12); bottom.setBackgroundColor(Color.parseColor(panel));
        input=new EditText(this); input.setHint("Escribe tu consulta jurídica…"); input.setHintTextColor(Color.GRAY); input.setTextColor(Color.WHITE); input.setTextSize(16); input.setBackgroundColor(Color.parseColor("#22334B")); input.setPadding(14,10,14,10);
        bottom.addView(input,new LinearLayout.LayoutParams(0,-2,1));
        send=new Button(this); send.setText("Enviar"); send.setTextColor(Color.BLACK); send.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.parseColor(gold)));
        bottom.addView(send); root.addView(bottom); setContentView(root);
        send.setOnClickListener(v->{String q=input.getText().toString().trim(); if(q.isEmpty())return; input.setText(""); addBubble("Tú",q,true); hideKeyboard(); if(apiKey.isEmpty()) addBubble("JuriTech","La interfaz está lista, pero la conexión a la IA aún no está configurada. Para mantener el experimento en Bs 0, no se incluye ninguna API key ni facturación. Añade un backend gratuito protegido antes de publicar el APK.",false);});
    }
    void addBubble(String who,String msg,boolean user){
        TextView t=new TextView(this); t.setText((user?"TÚ":"⚖ JURITECH")+"\n\n"+msg); t.setTextColor(Color.parseColor(white)); t.setTextSize(15); t.setPadding(16,14,16,14);
        t.setBackgroundColor(Color.parseColor(user?"#233A59":"#142A29"));
        LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2); p.setMargins(0,8,0,8); chat.addView(t,p);
    }
    void hideKeyboard(){((InputMethodManager)getSystemService(Context.INPUT_METHOD_SERVICE)).hideSoftInputFromWindow(input.getWindowToken(),0);}
}
