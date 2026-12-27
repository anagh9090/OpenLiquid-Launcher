package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* renamed from: com.google.android.gms.internal.ads.mb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0953mb implements D1.j {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ zzbre f13116k;

    public C0953mb(zzbre zzbreVar) {
        this.f13116k = zzbreVar;
    }

    @Override // D1.j
    public final void O() {
        E1.k.d("Delay close AdMobCustomTabsAdapter overlay.");
    }

    @Override // D1.j
    public final void U2(int i6) {
        E1.k.d("AdMobCustomTabsAdapter overlay is closed.");
        Qq qq = (Qq) this.f13116k.f16017b;
        qq.getClass();
        W1.w.b("#008 Must be called on the main UI thread.");
        E1.k.d("Adapter called onAdClosed.");
        try {
            ((InterfaceC0282Fa) qq.f9900l).c();
        } catch (RemoteException e) {
            E1.k.i("#007 Could not call remote method.", e);
        }
    }

    @Override // D1.j
    public final void d3() {
    }

    @Override // D1.j
    public final void f0() {
        E1.k.d("Opening AdMobCustomTabsAdapter overlay.");
        Qq qq = (Qq) this.f13116k.f16017b;
        qq.getClass();
        W1.w.b("#008 Must be called on the main UI thread.");
        E1.k.d("Adapter called onAdOpened.");
        try {
            ((InterfaceC0282Fa) qq.f9900l).p();
        } catch (RemoteException e) {
            E1.k.i("#007 Could not call remote method.", e);
        }
    }

    @Override // D1.j
    public final void v2() {
        E1.k.d("AdMobCustomTabsAdapter overlay is resumed.");
    }

    @Override // D1.j
    public final void w3() {
        E1.k.d("AdMobCustomTabsAdapter overlay is paused.");
    }
}
