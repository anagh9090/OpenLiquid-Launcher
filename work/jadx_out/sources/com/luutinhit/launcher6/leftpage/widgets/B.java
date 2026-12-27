package com.luutinhit.launcher6.leftpage.widgets;

import android.content.Context;
import android.widget.LinearLayout;
import com.google.android.gms.internal.ads.C1141qn;
import com.luutinhit.launcherios.themestudio.ThemeStudioActivity;
import java.io.Serializable;
import java.util.ArrayList;
import o3.RunnableC1986b;
import o3.ViewOnClickListenerC1988d;
import org.json.JSONArray;
import org.json.JSONObject;
import p0.InterfaceC2002b;
import p3.C2012g;
import r3.C2093a;

/* loaded from: classes.dex */
public final /* synthetic */ class B implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f18498k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f18499l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f18500m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f18501n;

    public /* synthetic */ B(Object obj, int i6, Object obj2, int i7) {
        this.f18498k = i7;
        this.f18501n = obj;
        this.f18500m = i6;
        this.f18499l = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C2012g c2012g;
        String str = "";
        int i6 = 0;
        Object obj = this.f18499l;
        int i7 = this.f18500m;
        Object obj2 = this.f18501n;
        switch (this.f18498k) {
            case 0:
                C c6 = (C) obj2;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("title", c6.f18553a);
                    jSONObject.put("year", c6.f18554b);
                    jSONObject.put("month", c6.f18555c);
                    jSONObject.put("day", c6.f18556d);
                    jSONObject.put("repeatYearly", c6.e);
                    jSONObject.put("iconKey", c6.f18557f);
                    jSONObject.put("themeKey", c6.g);
                    str = jSONObject.toString();
                } catch (Throwable unused) {
                }
                ((Context) obj).getSharedPreferences("countdown_widget_prefs", 0).edit().putString("countdown_data_" + i7, str).apply();
                return;
            case 1:
                V v5 = (V) obj2;
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    Object obj3 = v5.f18794a;
                    ArrayList arrayList = v5.f18797d;
                    jSONObject2.put("mode", obj3);
                    jSONObject2.put("title", v5.f18795b);
                    jSONObject2.put("body", v5.f18796c);
                    jSONObject2.put("themeKey", v5.e);
                    JSONArray jSONArray = new JSONArray();
                    int min = Math.min(6, arrayList.size());
                    for (int i8 = 0; i8 < min; i8++) {
                        U u4 = (U) arrayList.get(i8);
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("text", u4.f18792a);
                        jSONObject3.put("checked", u4.f18793b);
                        jSONArray.put(jSONObject3);
                    }
                    jSONObject2.put("items", jSONArray);
                    str = jSONObject2.toString();
                } catch (Throwable unused2) {
                }
                ((Context) obj).getSharedPreferences("notes_widget_prefs", 0).edit().putString("notes_data_" + i7, str).apply();
                return;
            case 2:
                JSONArray jSONArray2 = new JSONArray();
                for (String str2 : (String[]) obj2) {
                    jSONArray2.put(str2);
                }
                ((Context) obj).getSharedPreferences("world_clock_widget_prefs", 0).edit().putString("world_clock_slots_" + i7, jSONArray2.toString()).apply();
                return;
            case 3:
                if (((ThemeStudioActivity) obj2).f20411H0 != i7) {
                    LinearLayout linearLayout = (LinearLayout) obj;
                    linearLayout.setVisibility(8);
                    linearLayout.setTranslationX(0.0f);
                    return;
                }
                return;
            case 4:
                ViewOnClickListenerC1988d viewOnClickListenerC1988d = (ViewOnClickListenerC1988d) obj2;
                if (viewOnClickListenerC1988d.f23339x != null && (c2012g = viewOnClickListenerC1988d.f23320A) != null) {
                    c2012g.v(i7);
                    C2093a c2093a = (C2093a) obj;
                    if (c2093a != null) {
                        int i9 = c2093a.f23900a;
                        int i10 = PhotoWidget.f18762k1;
                        if (i9 > 0) {
                            i9 += 1000000;
                        }
                        int i11 = c2093a.e;
                        if (i11 != 30 && i11 != 31) {
                            if (i11 != 90 && i11 != 91) {
                                if (i11 != 110 && i11 != 111) {
                                    if (i11 == 121) {
                                        m0.a(viewOnClickListenerC1988d.getContext(), i9);
                                    }
                                } else {
                                    D.d(viewOnClickListenerC1988d.getContext(), i9);
                                }
                            } else {
                                W.b(viewOnClickListenerC1988d.getContext(), i9);
                            }
                        } else {
                            PhotoWidget.J0(viewOnClickListenerC1988d.getContext(), i9);
                        }
                    }
                    new Thread(new RunnableC1986b(viewOnClickListenerC1988d, c2093a, i6)).start();
                    return;
                }
                return;
            default:
                ((InterfaceC2002b) ((C1141qn) obj2).f13887m).f(i7, (Serializable) obj);
                return;
        }
    }

    public /* synthetic */ B(Object obj, Context context, int i6, int i7) {
        this.f18498k = i7;
        this.f18501n = obj;
        this.f18499l = context;
        this.f18500m = i6;
    }
}
