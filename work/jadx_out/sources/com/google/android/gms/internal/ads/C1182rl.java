package com.google.android.gms.internal.ads;

import B1.InterfaceC0005a;
import android.content.Context;
import android.os.SystemClock;
import android.util.JsonWriter;
import java.io.IOException;
import java.io.StringWriter;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import v1.InterfaceC2168b;

/* renamed from: com.google.android.gms.internal.ads.rl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1182rl implements InterfaceC2168b, InterfaceC0828ji, InterfaceC0005a, Eh, Oh, Ph, Vh, Hh, InterfaceC1232sr {

    /* renamed from: k, reason: collision with root package name */
    public final List f14004k;

    /* renamed from: l, reason: collision with root package name */
    public final C1095pl f14005l;

    /* renamed from: m, reason: collision with root package name */
    public long f14006m;

    public C1182rl(C1095pl c1095pl, C1308uf c1308uf) {
        this.f14005l = c1095pl;
        this.f14004k = Collections.singletonList(c1308uf);
    }

    @Override // com.google.android.gms.internal.ads.Ph
    public final void B(Context context) {
        O(Ph.class, "onDestroy", context);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1232sr
    public final void H(EnumC1057or enumC1057or, String str, Throwable th) {
        O(C1145qr.class, "onTaskFailed", str, th.getClass().getSimpleName());
    }

    @Override // v1.InterfaceC2168b
    public final void K(String str, String str2) {
        O(InterfaceC2168b.class, "onAppEvent", str, str2);
    }

    public final void O(Class cls, String str, Object... objArr) {
        String str2;
        String simpleName = cls.getSimpleName();
        List list = this.f14004k;
        String concat = "Event-".concat(simpleName);
        C1095pl c1095pl = this.f14005l;
        c1095pl.getClass();
        if (((Boolean) X7.f10914a.t()).booleanValue()) {
            c1095pl.f13692a.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            StringWriter stringWriter = new StringWriter();
            JsonWriter jsonWriter = new JsonWriter(stringWriter);
            try {
                jsonWriter.beginObject();
                jsonWriter.name("timestamp").value(currentTimeMillis);
                jsonWriter.name("source").value(concat);
                jsonWriter.name("event").value(str);
                jsonWriter.name("components").beginArray();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    jsonWriter.value(it.next().toString());
                }
                jsonWriter.endArray();
                jsonWriter.name("params").beginArray();
                for (Object obj : objArr) {
                    if (obj != null) {
                        str2 = obj.toString();
                    } else {
                        str2 = null;
                    }
                    jsonWriter.value(str2);
                }
                jsonWriter.endArray();
                jsonWriter.endObject();
                jsonWriter.flush();
                jsonWriter.close();
            } catch (IOException unused) {
                E1.k.f();
            }
            E1.k.g("AD-DBG ".concat(String.valueOf(stringWriter.toString())));
        }
    }

    @Override // com.google.android.gms.internal.ads.Ph
    public final void U(Context context) {
        O(Ph.class, "onResume", context);
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void a() {
        O(Eh.class, "onRewardedVideoCompleted", new Object[0]);
    }

    @Override // com.google.android.gms.internal.ads.Vh
    public final void a0() {
        A1.r.f67A.f75j.getClass();
        com.google.android.gms.ads.internal.util.E.k("Ad Request Latency : " + (SystemClock.elapsedRealtime() - this.f14006m));
        O(Vh.class, "onAdLoaded", new Object[0]);
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void b() {
        O(Eh.class, "onAdLeftApplication", new Object[0]);
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void c() {
        O(Eh.class, "onRewardedVideoStarted", new Object[0]);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1232sr
    public final void e(String str) {
        O(C1145qr.class, "onTaskCreated", str);
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void f() {
        O(Eh.class, "onAdClosed", new Object[0]);
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void j(BinderC1130qc binderC1130qc, String str, String str2) {
        O(Eh.class, "onRewarded", binderC1130qc, str, str2);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0828ji
    public final void k(Eq eq) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0828ji
    public final void k0(C0910lc c0910lc) {
        A1.r.f67A.f75j.getClass();
        this.f14006m = SystemClock.elapsedRealtime();
        O(InterfaceC0828ji.class, "onAdRequest", new Object[0]);
    }

    @Override // com.google.android.gms.internal.ads.Ph
    public final void l(Context context) {
        O(Ph.class, "onPause", context);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1232sr
    public final void p(EnumC1057or enumC1057or, String str) {
        O(C1145qr.class, "onTaskStarted", str);
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void r() {
        O(Eh.class, "onAdOpened", new Object[0]);
    }

    @Override // com.google.android.gms.internal.ads.Oh
    public final void s() {
        O(Oh.class, "onAdImpression", new Object[0]);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1232sr
    public final void w(EnumC1057or enumC1057or, String str) {
        O(C1145qr.class, "onTaskSucceeded", str);
    }

    @Override // B1.InterfaceC0005a
    public final void y() {
        O(InterfaceC0005a.class, "onAdClicked", new Object[0]);
    }

    @Override // com.google.android.gms.internal.ads.Hh
    public final void z0(B1.A0 a02) {
        O(Hh.class, "onAdFailedToLoad", Integer.valueOf(a02.f289k), a02.f290l, a02.f291m);
    }
}
