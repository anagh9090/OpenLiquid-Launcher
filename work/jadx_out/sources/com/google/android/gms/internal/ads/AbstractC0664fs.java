package com.google.android.gms.internal.ads;

import android.app.UiModeManager;
import android.os.Build;
import android.webkit.WebView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import k0.AbstractC1854a;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.fs, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0664fs {

    /* renamed from: a, reason: collision with root package name */
    public final String f12187a;

    /* renamed from: c, reason: collision with root package name */
    public long f12189c = System.nanoTime();

    /* renamed from: d, reason: collision with root package name */
    public int f12190d = 1;

    /* renamed from: b, reason: collision with root package name */
    public C1146qs f12188b = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r3v1, types: [com.google.android.gms.internal.ads.qs, java.lang.ref.WeakReference] */
    public AbstractC0664fs(String str) {
        this.f12187a = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final WebView a() {
        return (WebView) this.f12188b.get();
    }

    public void b() {
        this.f12188b.clear();
    }

    public final void c(Date date) {
        if (date == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        AbstractC0838js.c(jSONObject, "timestamp", Long.valueOf(date.getTime()));
        K.v(a(), "setLastActivity", jSONObject);
    }

    public void d(Pr pr, C0805j2 c0805j2) {
        e(pr, c0805j2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(Pr pr, C0805j2 c0805j2, JSONObject jSONObject) {
        char c6;
        String str;
        String str2;
        String str3;
        Iterator it;
        String str4 = pr.g;
        JSONObject jSONObject2 = new JSONObject();
        AbstractC0838js.c(jSONObject2, "environment", "app");
        AbstractC0838js.c(jSONObject2, "adSessionType", (Or) c0805j2.f12588q);
        JSONObject jSONObject3 = new JSONObject();
        AbstractC0838js.c(jSONObject3, "deviceType", Build.MANUFACTURER + "; " + Build.MODEL);
        AbstractC0838js.c(jSONObject3, "osVersion", Integer.toString(Build.VERSION.SDK_INT));
        AbstractC0838js.c(jSONObject3, "os", "Android");
        AbstractC0838js.c(jSONObject2, "deviceInfo", jSONObject3);
        UiModeManager uiModeManager = L.f9129b;
        if (uiModeManager != null) {
            int currentModeType = uiModeManager.getCurrentModeType();
            if (currentModeType != 1) {
                if (currentModeType == 4) {
                    c6 = 1;
                }
            } else {
                c6 = 2;
            }
            if (c6 == 1) {
                if (c6 != 2) {
                    if (c6 == 3) {
                        str = "other";
                    } else {
                        throw null;
                    }
                } else {
                    str = "mobile";
                }
            } else {
                str = "ctv";
            }
            AbstractC0838js.c(jSONObject2, "deviceCategory", str);
            JSONArray jSONArray = new JSONArray();
            jSONArray.put("clid");
            jSONArray.put("vlid");
            AbstractC0838js.c(jSONObject2, "supports", jSONArray);
            JSONObject jSONObject4 = new JSONObject();
            Ei ei = (Ei) c0805j2.f12582k;
            AbstractC0838js.c(jSONObject4, "partnerName", ei.f7904k);
            AbstractC0838js.c(jSONObject4, "partnerVersion", ei.f7905l);
            AbstractC0838js.c(jSONObject2, "omidNativeInfo", jSONObject4);
            JSONObject jSONObject5 = new JSONObject();
            AbstractC0838js.c(jSONObject5, "libraryVersion", "1.4.10-google_20240110");
            AbstractC0838js.c(jSONObject5, "appId", C0533cs.f11665m.f11667l.getApplicationContext().getPackageName());
            AbstractC0838js.c(jSONObject2, "app", jSONObject5);
            str2 = (String) c0805j2.f12587p;
            if (str2 != null) {
                AbstractC0838js.c(jSONObject2, "contentUrl", str2);
            }
            str3 = (String) c0805j2.f12586o;
            if (str3 != null) {
                AbstractC0838js.c(jSONObject2, "customReferenceData", str3);
            }
            JSONObject jSONObject6 = new JSONObject();
            it = Collections.unmodifiableList((ArrayList) c0805j2.f12584m).iterator();
            if (it.hasNext()) {
                K.v(a(), "startSession", str4, jSONObject2, jSONObject6, jSONObject);
                return;
            }
            throw AbstractC1854a.m(it);
        }
        c6 = 3;
        if (c6 == 1) {
        }
        AbstractC0838js.c(jSONObject2, "deviceCategory", str);
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put("clid");
        jSONArray2.put("vlid");
        AbstractC0838js.c(jSONObject2, "supports", jSONArray2);
        JSONObject jSONObject42 = new JSONObject();
        Ei ei2 = (Ei) c0805j2.f12582k;
        AbstractC0838js.c(jSONObject42, "partnerName", ei2.f7904k);
        AbstractC0838js.c(jSONObject42, "partnerVersion", ei2.f7905l);
        AbstractC0838js.c(jSONObject2, "omidNativeInfo", jSONObject42);
        JSONObject jSONObject52 = new JSONObject();
        AbstractC0838js.c(jSONObject52, "libraryVersion", "1.4.10-google_20240110");
        AbstractC0838js.c(jSONObject52, "appId", C0533cs.f11665m.f11667l.getApplicationContext().getPackageName());
        AbstractC0838js.c(jSONObject2, "app", jSONObject52);
        str2 = (String) c0805j2.f12587p;
        if (str2 != null) {
        }
        str3 = (String) c0805j2.f12586o;
        if (str3 != null) {
        }
        JSONObject jSONObject62 = new JSONObject();
        it = Collections.unmodifiableList((ArrayList) c0805j2.f12584m).iterator();
        if (it.hasNext()) {
        }
    }

    public void f() {
    }
}
