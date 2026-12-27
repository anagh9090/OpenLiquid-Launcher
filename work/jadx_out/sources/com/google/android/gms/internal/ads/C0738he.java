package com.google.android.gms.internal.ads;

import B1.C0035p;
import android.content.Context;
import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewGroup;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.he, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0738he implements InterfaceC0944m9 {

    /* renamed from: k, reason: collision with root package name */
    public boolean f12367k;

    public static int a(Context context, Map map, String str, int i6) {
        String str2 = (String) map.get(str);
        if (str2 != null) {
            try {
                E1.f fVar = C0035p.f435f.f436a;
                i6 = E1.f.n(context, Integer.parseInt(str2));
            } catch (NumberFormatException unused) {
                E1.k.h("Could not parse " + str + " in a video GMSG: " + str2);
            }
        }
        if (com.google.android.gms.ads.internal.util.E.l()) {
            com.google.android.gms.ads.internal.util.E.k("Parse pixels for " + str + ", got string " + str2 + ", int " + i6 + ".");
        }
        return i6;
    }

    public static void b(C0347Pd c0347Pd, Map map) {
        String str = (String) map.get("minBufferMs");
        String str2 = (String) map.get("maxBufferMs");
        String str3 = (String) map.get("bufferForPlaybackMs");
        String str4 = (String) map.get("bufferForPlaybackAfterRebufferMs");
        String str5 = (String) map.get("socketReceiveBufferSize");
        AbstractC0329Md abstractC0329Md = c0347Pd.f9724q;
        if (str != null) {
            try {
                int parseInt = Integer.parseInt(str);
                if (abstractC0329Md != null) {
                    abstractC0329Md.a(parseInt);
                }
            } catch (NumberFormatException unused) {
                E1.k.h("Could not parse buffer parameters in loadControl video GMSG: (" + str + ", " + str2 + ")");
                return;
            }
        }
        if (str2 != null) {
            int parseInt2 = Integer.parseInt(str2);
            if (abstractC0329Md != null) {
                abstractC0329Md.D(parseInt2);
            }
        }
        if (str3 != null) {
            int parseInt3 = Integer.parseInt(str3);
            if (abstractC0329Md != null) {
                abstractC0329Md.B(parseInt3);
            }
        }
        if (str4 != null) {
            int parseInt4 = Integer.parseInt(str4);
            if (abstractC0329Md != null) {
                abstractC0329Md.C(parseInt4);
            }
        }
        if (str5 != null) {
            int parseInt5 = Integer.parseInt(str5);
            if (abstractC0329Md != null) {
                abstractC0329Md.g(parseInt5);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0944m9
    public final void f(Object obj, Map map) {
        Integer num;
        Integer num2;
        int min;
        int min2;
        int i6;
        C0347Pd c0347Pd;
        AbstractC0329Md abstractC0329Md;
        InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) obj;
        String str = (String) map.get("action");
        if (str == null) {
            E1.k.h("Action missing from video GMSG.");
            return;
        }
        Integer num3 = null;
        if (map.containsKey("playerId")) {
            num = Integer.valueOf(Integer.parseInt((String) map.get("playerId")));
        } else {
            num = null;
        }
        if (interfaceC0306Ie.n() != null && (c0347Pd = (C0347Pd) interfaceC0306Ie.n().f11335o) != null && (abstractC0329Md = c0347Pd.f9724q) != null) {
            num2 = abstractC0329Md.z();
        } else {
            num2 = null;
        }
        if (num != null && num2 != null && !num.equals(num2) && !str.equals("load")) {
            Locale locale = Locale.US;
            E1.k.g("Event intended for player " + num + ", but sent to player " + num2 + " - event ignored");
            return;
        }
        if (E1.k.j(3)) {
            JSONObject jSONObject = new JSONObject(map);
            jSONObject.remove("google.afma.Notify_dt");
            E1.k.d("Video GMSG: " + str + " " + jSONObject.toString());
        }
        if (str.equals("background")) {
            String str2 = (String) map.get("color");
            if (TextUtils.isEmpty(str2)) {
                E1.k.h("Color parameter missing from background video GMSG.");
                return;
            }
            try {
                interfaceC0306Ie.setBackgroundColor(Color.parseColor(str2));
                return;
            } catch (IllegalArgumentException unused) {
                E1.k.h("Invalid color parameter in background video GMSG.");
                return;
            }
        }
        if (str.equals("playerBackground")) {
            String str3 = (String) map.get("color");
            if (TextUtils.isEmpty(str3)) {
                E1.k.h("Color parameter missing from playerBackground video GMSG.");
                return;
            }
            try {
                interfaceC0306Ie.x(Color.parseColor(str3));
                return;
            } catch (IllegalArgumentException unused2) {
                E1.k.h("Invalid color parameter in playerBackground video GMSG.");
                return;
            }
        }
        if (str.equals("decoderProps")) {
            String str4 = (String) map.get("mimeTypes");
            if (str4 == null) {
                E1.k.h("No MIME types specified for decoder properties inspection.");
                HashMap hashMap = new HashMap();
                hashMap.put("event", "decoderProps");
                hashMap.put("error", "missingMimeTypes");
                interfaceC0306Ie.a("onVideoEvent", hashMap);
                return;
            }
            HashMap hashMap2 = new HashMap();
            for (String str5 : str4.split(",")) {
                hashMap2.put(str5, com.google.android.gms.ads.internal.util.C.a(str5.trim()));
            }
            HashMap hashMap3 = new HashMap();
            hashMap3.put("event", "decoderProps");
            hashMap3.put("mimeTypes", hashMap2);
            interfaceC0306Ie.a("onVideoEvent", hashMap3);
            return;
        }
        C0431ad n2 = interfaceC0306Ie.n();
        if (n2 == null) {
            E1.k.h("Could not get underlay container for a video GMSG.");
            return;
        }
        boolean equals = str.equals("new");
        boolean equals2 = str.equals("position");
        if (!equals && !equals2) {
            BinderC0378Ue u4 = interfaceC0306Ie.u();
            if (u4 != null) {
                if (str.equals("timeupdate")) {
                    String str6 = (String) map.get("currentTime");
                    if (str6 == null) {
                        E1.k.h("currentTime parameter missing from timeupdate video GMSG.");
                        return;
                    }
                    try {
                        float parseFloat = Float.parseFloat(str6);
                        synchronized (u4.f10441l) {
                            u4.f10449t = parseFloat;
                        }
                        return;
                    } catch (NumberFormatException unused3) {
                        E1.k.h("Could not parse currentTime parameter from timeupdate video GMSG: ".concat(str6));
                        return;
                    }
                }
                if (str.equals("skip")) {
                    u4.t();
                    return;
                }
            }
            C0347Pd c0347Pd2 = (C0347Pd) n2.f11335o;
            if (c0347Pd2 == null) {
                HashMap hashMap4 = new HashMap();
                hashMap4.put("event", "no_video_view");
                interfaceC0306Ie.a("onVideoEvent", hashMap4);
                return;
            }
            if (str.equals("click")) {
                Context context = interfaceC0306Ie.getContext();
                int a6 = a(context, map, "x", 0);
                float a7 = a(context, map, "y", 0);
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, a6, a7, 0);
                AbstractC0329Md abstractC0329Md2 = c0347Pd2.f9724q;
                if (abstractC0329Md2 != null) {
                    abstractC0329Md2.dispatchTouchEvent(obtain);
                }
                obtain.recycle();
                return;
            }
            if (str.equals("currentTime")) {
                String str7 = (String) map.get("time");
                if (str7 == null) {
                    E1.k.h("Time parameter missing from currentTime video GMSG.");
                    return;
                }
                try {
                    int parseFloat2 = (int) (Float.parseFloat(str7) * 1000.0f);
                    AbstractC0329Md abstractC0329Md3 = c0347Pd2.f9724q;
                    if (abstractC0329Md3 != null) {
                        abstractC0329Md3.u(parseFloat2);
                        return;
                    }
                    return;
                } catch (NumberFormatException unused4) {
                    E1.k.h("Could not parse time parameter from currentTime video GMSG: ".concat(str7));
                    return;
                }
            }
            if (str.equals("hide")) {
                c0347Pd2.setVisibility(4);
                return;
            }
            if (str.equals("remove")) {
                c0347Pd2.setVisibility(8);
                return;
            }
            if (str.equals("load")) {
                AbstractC0329Md abstractC0329Md4 = c0347Pd2.f9724q;
                if (abstractC0329Md4 != null) {
                    if (!TextUtils.isEmpty(c0347Pd2.f9731x)) {
                        abstractC0329Md4.h(c0347Pd2.f9731x, c0347Pd2.f9732y, num);
                        return;
                    } else {
                        c0347Pd2.c("no_src", new String[0]);
                        return;
                    }
                }
                return;
            }
            if (str.equals("loadControl")) {
                b(c0347Pd2, map);
                return;
            }
            if (str.equals("muted")) {
                if (Boolean.parseBoolean((String) map.get("muted"))) {
                    AbstractC0329Md abstractC0329Md5 = c0347Pd2.f9724q;
                    if (abstractC0329Md5 != null) {
                        C0401Yd c0401Yd = abstractC0329Md5.f9336l;
                        c0401Yd.e = true;
                        c0401Yd.a();
                        abstractC0329Md5.m();
                        return;
                    }
                    return;
                }
                AbstractC0329Md abstractC0329Md6 = c0347Pd2.f9724q;
                if (abstractC0329Md6 != null) {
                    C0401Yd c0401Yd2 = abstractC0329Md6.f9336l;
                    c0401Yd2.e = false;
                    c0401Yd2.a();
                    abstractC0329Md6.m();
                    return;
                }
                return;
            }
            if (str.equals("pause")) {
                AbstractC0329Md abstractC0329Md7 = c0347Pd2.f9724q;
                if (abstractC0329Md7 != null) {
                    abstractC0329Md7.s();
                    return;
                }
                return;
            }
            if (str.equals("play")) {
                AbstractC0329Md abstractC0329Md8 = c0347Pd2.f9724q;
                if (abstractC0329Md8 != null) {
                    abstractC0329Md8.t();
                    return;
                }
                return;
            }
            if (str.equals("show")) {
                c0347Pd2.setVisibility(0);
                return;
            }
            if (str.equals("src")) {
                String str8 = (String) map.get("src");
                if (map.containsKey("periodicReportIntervalMs")) {
                    try {
                        num3 = Integer.valueOf(Integer.parseInt((String) map.get("periodicReportIntervalMs")));
                    } catch (NumberFormatException unused5) {
                        E1.k.h("Video gmsg invalid numeric parameter 'periodicReportIntervalMs': ".concat(String.valueOf((String) map.get("periodicReportIntervalMs"))));
                    }
                }
                String[] strArr = {str8};
                String str9 = (String) map.get("demuxed");
                if (str9 != null) {
                    try {
                        JSONArray jSONArray = new JSONArray(str9);
                        String[] strArr2 = new String[jSONArray.length()];
                        for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                            strArr2[i7] = jSONArray.getString(i7);
                        }
                        strArr = strArr2;
                    } catch (JSONException unused6) {
                        E1.k.h("Malformed demuxed URL list for playback: ".concat(str9));
                        strArr = new String[]{str8};
                    }
                }
                if (num3 != null) {
                    interfaceC0306Ie.F0(num3.intValue());
                }
                c0347Pd2.f9731x = str8;
                c0347Pd2.f9732y = strArr;
                return;
            }
            if (str.equals("touchMove")) {
                Context context2 = interfaceC0306Ie.getContext();
                int a8 = a(context2, map, "dx", 0);
                int a9 = a(context2, map, "dy", 0);
                float f6 = a8;
                float f7 = a9;
                AbstractC0329Md abstractC0329Md9 = c0347Pd2.f9724q;
                if (abstractC0329Md9 != null) {
                    abstractC0329Md9.y(f6, f7);
                }
                if (!this.f12367k) {
                    interfaceC0306Ie.t();
                    this.f12367k = true;
                    return;
                }
                return;
            }
            if (str.equals("volume")) {
                String str10 = (String) map.get("volume");
                if (str10 == null) {
                    E1.k.h("Level parameter missing from volume video GMSG.");
                    return;
                }
                try {
                    float parseFloat3 = Float.parseFloat(str10);
                    AbstractC0329Md abstractC0329Md10 = c0347Pd2.f9724q;
                    if (abstractC0329Md10 != null) {
                        C0401Yd c0401Yd3 = abstractC0329Md10.f9336l;
                        c0401Yd3.f11053f = parseFloat3;
                        c0401Yd3.a();
                        abstractC0329Md10.m();
                        return;
                    }
                    return;
                } catch (NumberFormatException unused7) {
                    E1.k.h("Could not parse volume parameter from volume video GMSG: ".concat(str10));
                    return;
                }
            }
            if (str.equals("watermark")) {
                c0347Pd2.i();
                return;
            } else {
                E1.k.h("Unknown video action: ".concat(str));
                return;
            }
        }
        Context context3 = interfaceC0306Ie.getContext();
        int a10 = a(context3, map, "x", 0);
        int a11 = a(context3, map, "y", 0);
        int a12 = a(context3, map, "w", -1);
        C1161r7 c1161r7 = AbstractC1293u7.f14694x3;
        B1.r rVar = B1.r.f441d;
        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
            if (a12 == -1) {
                min = interfaceC0306Ie.g();
            } else {
                min = Math.min(a12, interfaceC0306Ie.g());
            }
        } else {
            if (com.google.android.gms.ads.internal.util.E.l()) {
                StringBuilder r5 = Up.r("Calculate width with original width ", a12, ", videoHost.getVideoBoundingWidth() ", interfaceC0306Ie.g(), ", x ");
                r5.append(a10);
                r5.append(".");
                com.google.android.gms.ads.internal.util.E.k(r5.toString());
            }
            min = Math.min(a12, interfaceC0306Ie.g() - a10);
        }
        int a13 = a(context3, map, "h", -1);
        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
            if (a13 == -1) {
                min2 = interfaceC0306Ie.h();
            } else {
                min2 = Math.min(a13, interfaceC0306Ie.h());
            }
        } else {
            if (com.google.android.gms.ads.internal.util.E.l()) {
                StringBuilder r6 = Up.r("Calculate height with original height ", a13, ", videoHost.getVideoBoundingHeight() ", interfaceC0306Ie.h(), ", y ");
                r6.append(a11);
                r6.append(".");
                com.google.android.gms.ads.internal.util.E.k(r6.toString());
            }
            min2 = Math.min(a13, interfaceC0306Ie.h() - a11);
        }
        try {
            i6 = Integer.parseInt((String) map.get("player"));
        } catch (NumberFormatException unused8) {
            i6 = 0;
        }
        boolean parseBoolean = Boolean.parseBoolean((String) map.get("spherical"));
        if (equals && ((C0347Pd) n2.f11335o) == null) {
            C0383Vd c0383Vd = new C0383Vd((String) map.get("flags"));
            if (((C0347Pd) n2.f11335o) == null) {
                C0354Qe c0354Qe = (C0354Qe) n2.f11333m;
                ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se = c0354Qe.f9850k;
                L.s((C1513z7) viewTreeObserverOnGlobalLayoutListenerC0366Se.f10173V.f13420m, viewTreeObserverOnGlobalLayoutListenerC0366Se.f10171T, "vpr2");
                C0347Pd c0347Pd3 = new C0347Pd((Context) n2.f11332l, c0354Qe, i6, parseBoolean, (C1513z7) c0354Qe.f9850k.f10173V.f13420m, c0383Vd);
                n2.f11335o = c0347Pd3;
                ((C0354Qe) n2.f11334n).addView(c0347Pd3, 0, new ViewGroup.LayoutParams(-1, -1));
                ((C0347Pd) n2.f11335o).a(a10, a11, min, min2);
                c0354Qe.f9850k.f10198x.f10831v = false;
            }
            C0347Pd c0347Pd4 = (C0347Pd) n2.f11335o;
            if (c0347Pd4 != null) {
                b(c0347Pd4, map);
                return;
            }
            return;
        }
        W1.w.b("The underlay may only be modified from the UI thread.");
        C0347Pd c0347Pd5 = (C0347Pd) n2.f11335o;
        if (c0347Pd5 != null) {
            c0347Pd5.a(a10, a11, min, min2);
        }
    }
}
