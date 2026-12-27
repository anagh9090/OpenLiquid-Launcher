package com.luutinhit.weather;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.leftpage.widgets.C1607j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.TimeZone;
import r0.AbstractC2049D;

/* loaded from: classes.dex */
public class WeatherCitiesActivity extends AppCompatActivity implements View.OnClickListener {

    /* renamed from: G, reason: collision with root package name */
    public RecyclerView f20810G;

    /* renamed from: H, reason: collision with root package name */
    public ImageView f20811H;

    /* renamed from: I, reason: collision with root package name */
    public X3.e f20812I;

    /* renamed from: J, reason: collision with root package name */
    public g f20813J;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.luutinhit.launcher6.leftpage.widgets.j, java.lang.Object] */
    public static C1607j F(String str, String str2) {
        String str3;
        ?? obj = new Object();
        obj.f18894d = str;
        obj.f18891a = str2;
        obj.f18892b = "" + (new Random().nextInt(10) + 25);
        StringBuilder sb = new StringBuilder("GMT");
        if (str2.length() % 2 == 1) {
            str3 = "-";
        } else {
            str3 = "+";
        }
        sb.append(str3);
        sb.append(new Random().nextInt(12));
        obj.f18893c = TimeZone.getTimeZone(sb.toString());
        return obj;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00f6, code lost:
    
        if (r3 != null) goto L30;
     */
    /* JADX WARN: Type inference failed for: r13v5, types: [r0.D, X3.e] */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate(Bundle bundle) {
        int size;
        super.onCreate(bundle);
        setContentView(R.layout.activity_weather_cities);
        this.f20810G = (RecyclerView) findViewById(R.id.cities);
        ?? abstractC2049D = new AbstractC2049D();
        abstractC2049D.f4063n = new SparseArray();
        abstractC2049D.f4064o = LayoutInflater.from(this);
        abstractC2049D.f4065p = null;
        this.f20812I = abstractC2049D;
        this.f20810G.setLayoutManager(new LinearLayoutManager(1));
        this.f20810G.setAdapter(this.f20812I);
        if (g.f20878m == null) {
            synchronized (g.class) {
                try {
                    if (g.f20878m == null) {
                        g gVar = new g(this, "weather.db", (SQLiteDatabase.CursorFactory) null, 1);
                        gVar.f20880l = "create table if not exists city(_id integer primary key autoincrement, _city_name text not null, _city_code text not null, _timezone text)";
                        g.f20878m = gVar;
                    }
                } finally {
                }
            }
        }
        this.f20813J = g.f20878m;
        ArrayList arrayList = new ArrayList();
        arrayList.add(F("0", getSharedPreferences("persistence", 0).getString("local_city", "")));
        this.f20813J.getClass();
        SQLiteDatabase writableDatabase = g.f20878m.getWritableDatabase();
        ArrayList arrayList2 = new ArrayList();
        Cursor query = writableDatabase.query("city", null, null, null, null, null, null);
        while (query != null) {
            try {
                try {
                    if (!query.moveToNext()) {
                        break;
                    }
                    HashMap hashMap = new HashMap();
                    int i6 = query.getInt(query.getColumnIndex("_id"));
                    String string = query.getString(query.getColumnIndex("_city_name"));
                    String string2 = query.getString(query.getColumnIndex("_city_code"));
                    String string3 = query.getString(query.getColumnIndex("_timezone"));
                    hashMap.put("id", Integer.valueOf(i6));
                    hashMap.put("city", string);
                    hashMap.put("cityCode", string2);
                    hashMap.put("timezone", string3);
                    arrayList2.add(hashMap);
                } catch (Exception e) {
                    e.printStackTrace();
                    query.close();
                    int size2 = arrayList2.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj = arrayList2.get(i7);
                        i7++;
                        Map map = (Map) obj;
                        arrayList.add(F(map.get("cityCode").toString(), map.get("city").toString()));
                    }
                    X3.e eVar = this.f20812I;
                    eVar.f4065p = arrayList;
                    eVar.f();
                    View inflate = LayoutInflater.from(this).inflate(R.layout.layout_city_footer, (ViewGroup) this.f20810G, false);
                    this.f20811H = (ImageView) inflate.findViewById(R.id.add_city);
                    X3.e eVar2 = this.f20812I;
                    SparseArray sparseArray = eVar2.f4063n;
                    sparseArray.put(sparseArray.size() + 20000, inflate);
                    ArrayList arrayList3 = eVar2.f4065p;
                    if (arrayList3 == null) {
                        size = sparseArray.size();
                    } else {
                        size = (arrayList3.size() - 1) + sparseArray.size();
                    }
                    eVar2.f23586k.e(size, 1);
                    this.f20811H.setOnClickListener(this);
                    X3.e eVar3 = this.f20812I;
                    eVar3.f4066q = this;
                    eVar3.f4067r = this;
                    return;
                }
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
    }
}
