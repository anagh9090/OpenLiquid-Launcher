package com.google.android.gms.internal.ads;

import android.app.ActivityManager;
import android.os.Handler;
import android.provider.Settings;
import android.view.View;
import android.webkit.WebView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class Pr {

    /* renamed from: a, reason: collision with root package name */
    public final C0805j2 f9786a;

    /* renamed from: d, reason: collision with root package name */
    public AbstractC0664fs f9789d;
    public final String g;

    /* renamed from: b, reason: collision with root package name */
    public final C0490bs f9787b = new C0490bs();
    public boolean e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f9790f = false;

    /* renamed from: c, reason: collision with root package name */
    public C1146qs f9788c = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r2v1, types: [com.google.android.gms.internal.ads.qs, java.lang.ref.WeakReference] */
    /* JADX WARN: Type inference failed for: r8v3, types: [com.google.android.gms.internal.ads.qs, java.lang.ref.WeakReference] */
    public Pr(Ns ns, C0805j2 c0805j2, String str) {
        this.f9786a = c0805j2;
        this.g = str;
        Or or = Or.f9659l;
        Or or2 = (Or) c0805j2.f12588q;
        if (or2 != or && or2 != Or.f9660m) {
            this.f9789d = new C0795is(str, Collections.unmodifiableMap((HashMap) c0805j2.f12585n));
        } else {
            AbstractC0664fs abstractC0664fs = new AbstractC0664fs(str);
            WebView webView = (WebView) c0805j2.f12583l;
            if (!webView.getSettings().getJavaScriptEnabled()) {
                webView.getSettings().setJavaScriptEnabled(true);
            }
            abstractC0664fs.f12188b = new WeakReference(webView);
            this.f9789d = abstractC0664fs;
        }
        this.f9789d.f();
        Xr.f10972c.f10973a.add(this);
        AbstractC0664fs abstractC0664fs2 = this.f9789d;
        WebView a6 = abstractC0664fs2.a();
        JSONObject jSONObject = new JSONObject();
        AbstractC0838js.c(jSONObject, "impressionOwner", (Tr) ns.f9509l);
        AbstractC0838js.c(jSONObject, "mediaEventsOwner", (Tr) ns.f9510m);
        AbstractC0838js.c(jSONObject, "creativeType", (Qr) ns.f9511n);
        AbstractC0838js.c(jSONObject, "impressionType", (Sr) ns.f9512o);
        AbstractC0838js.c(jSONObject, "isolateVerificationScripts", Boolean.valueOf(ns.f9508k));
        K.v(a6, "init", jSONObject, abstractC0664fs2.f12187a);
    }

    public final void a() {
        boolean z5 = true;
        if (this.f9790f) {
            return;
        }
        this.f9788c.clear();
        if (!this.f9790f) {
            this.f9787b.f11526a.clear();
        }
        this.f9790f = true;
        AbstractC0664fs abstractC0664fs = this.f9789d;
        K.v(abstractC0664fs.a(), "finishSession", abstractC0664fs.f12187a);
        Xr xr = Xr.f10972c;
        ArrayList arrayList = xr.f10973a;
        ArrayList arrayList2 = xr.f10974b;
        if (arrayList2.size() <= 0) {
            z5 = false;
        }
        arrayList.remove(this);
        arrayList2.remove(this);
        if (z5 && arrayList2.size() <= 0) {
            C0576ds a6 = C0576ds.a();
            a6.getClass();
            C0926ls c0926ls = C0926ls.g;
            c0926ls.getClass();
            Handler handler = C0926ls.f13033i;
            if (handler != null) {
                handler.removeCallbacks(C0926ls.f13035k);
                C0926ls.f13033i = null;
            }
            c0926ls.f13036a.clear();
            C0926ls.f13032h.post(new RunnableC0746hm(12, c0926ls));
            Wr wr = Wr.f10870n;
            wr.f11256k = false;
            wr.f11258m = null;
            Ur ur = a6.f11911b;
            ur.f10473a.getContentResolver().unregisterContentObserver(ur);
        }
        this.f9789d.b();
        this.f9789d = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.google.android.gms.internal.ads.qs, java.lang.ref.WeakReference] */
    public final void b(View view) {
        if (!this.f9790f && ((View) this.f9788c.get()) != view) {
            this.f9788c = new WeakReference(view);
            AbstractC0664fs abstractC0664fs = this.f9789d;
            abstractC0664fs.getClass();
            abstractC0664fs.f12189c = System.nanoTime();
            abstractC0664fs.f12190d = 1;
            Collection<Pr> unmodifiableCollection = Collections.unmodifiableCollection(Xr.f10972c.f10973a);
            if (unmodifiableCollection != null && !unmodifiableCollection.isEmpty()) {
                for (Pr pr : unmodifiableCollection) {
                    if (pr != this && ((View) pr.f9788c.get()) == view) {
                        pr.f9788c.clear();
                    }
                }
            }
        }
    }

    public final void c() {
        boolean z5;
        Date date;
        boolean z6;
        if (this.e) {
            return;
        }
        this.e = true;
        ArrayList arrayList = Xr.f10972c.f10974b;
        if (arrayList.size() > 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        arrayList.add(this);
        if (!z5) {
            C0576ds a6 = C0576ds.a();
            a6.getClass();
            Wr wr = Wr.f10870n;
            wr.f11258m = a6;
            wr.f11256k = true;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance != 100 && !wr.b()) {
                z6 = false;
            } else {
                z6 = true;
            }
            wr.f11257l = z6;
            wr.a(z6);
            C0926ls.g.getClass();
            C0926ls.b();
            Ur ur = a6.f11911b;
            ur.f10475c = ur.a();
            ur.b();
            ur.f10473a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, ur);
        }
        float f6 = C0576ds.a().f11910a;
        AbstractC0664fs abstractC0664fs = this.f9789d;
        K.v(abstractC0664fs.a(), "setDeviceVolume", Float.valueOf(f6), abstractC0664fs.f12187a);
        AbstractC0664fs abstractC0664fs2 = this.f9789d;
        Date date2 = (Date) Vr.e.f10740c;
        if (date2 != null) {
            date = (Date) date2.clone();
        } else {
            date = null;
        }
        abstractC0664fs2.c(date);
        this.f9789d.d(this, this.f9786a);
    }
}
