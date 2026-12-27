package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.Ke, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0318Ke implements D1.j {

    /* renamed from: k, reason: collision with root package name */
    public final C0354Qe f9065k;

    /* renamed from: l, reason: collision with root package name */
    public final D1.j f9066l;

    public C0318Ke(C0354Qe c0354Qe, D1.j jVar) {
        this.f9065k = c0354Qe;
        this.f9066l = jVar;
    }

    @Override // D1.j
    public final void O() {
        D1.j jVar = this.f9066l;
        if (jVar != null) {
            jVar.O();
        }
    }

    @Override // D1.j
    public final void U2(int i6) {
        D1.j jVar = this.f9066l;
        if (jVar != null) {
            jVar.U2(i6);
        }
        ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se = this.f9065k.f9850k;
        L.s((C1513z7) viewTreeObserverOnGlobalLayoutListenerC0366Se.f10173V.f13420m, viewTreeObserverOnGlobalLayoutListenerC0366Se.f10171T, "aeh2");
        HashMap hashMap = new HashMap(1);
        hashMap.put("version", viewTreeObserverOnGlobalLayoutListenerC0366Se.f10189o.f1050k);
        viewTreeObserverOnGlobalLayoutListenerC0366Se.a("onhide", hashMap);
    }

    @Override // D1.j
    public final void d3() {
        D1.j jVar = this.f9066l;
        if (jVar != null) {
            jVar.d3();
        }
    }

    @Override // D1.j
    public final void f0() {
        D1.j jVar = this.f9066l;
        if (jVar != null) {
            jVar.f0();
        }
        this.f9065k.b0();
    }

    @Override // D1.j
    public final void v2() {
    }

    @Override // D1.j
    public final void w3() {
    }
}
