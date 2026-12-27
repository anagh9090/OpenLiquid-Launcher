package com.google.ads.mediation;

import B1.InterfaceC0005a;
import E1.k;
import G1.h;
import W1.w;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.InterfaceC0282Fa;
import com.google.android.gms.internal.ads.Qq;
import u1.AbstractC2145a;
import u1.C2153i;
import v1.InterfaceC2168b;

/* loaded from: classes.dex */
public final class b extends AbstractC2145a implements InterfaceC2168b, InterfaceC0005a {

    /* renamed from: k, reason: collision with root package name */
    public final h f6916k;

    public b(AbstractAdViewAdapter abstractAdViewAdapter, h hVar) {
        this.f6916k = hVar;
    }

    @Override // v1.InterfaceC2168b
    public final void K(String str, String str2) {
        Qq qq = (Qq) this.f6916k;
        qq.getClass();
        w.b("#008 Must be called on the main UI thread.");
        k.d("Adapter called onAppEvent.");
        try {
            ((InterfaceC0282Fa) qq.f9900l).L1(str, str2);
        } catch (RemoteException e) {
            k.i("#007 Could not call remote method.", e);
        }
    }

    @Override // u1.AbstractC2145a
    public final void a() {
        Qq qq = (Qq) this.f6916k;
        qq.getClass();
        w.b("#008 Must be called on the main UI thread.");
        k.d("Adapter called onAdClosed.");
        try {
            ((InterfaceC0282Fa) qq.f9900l).c();
        } catch (RemoteException e) {
            k.i("#007 Could not call remote method.", e);
        }
    }

    @Override // u1.AbstractC2145a
    public final void b(C2153i c2153i) {
        ((Qq) this.f6916k).f(c2153i);
    }

    @Override // u1.AbstractC2145a
    public final void f() {
        Qq qq = (Qq) this.f6916k;
        qq.getClass();
        w.b("#008 Must be called on the main UI thread.");
        k.d("Adapter called onAdLoaded.");
        try {
            ((InterfaceC0282Fa) qq.f9900l).n();
        } catch (RemoteException e) {
            k.i("#007 Could not call remote method.", e);
        }
    }

    @Override // u1.AbstractC2145a
    public final void j() {
        Qq qq = (Qq) this.f6916k;
        qq.getClass();
        w.b("#008 Must be called on the main UI thread.");
        k.d("Adapter called onAdOpened.");
        try {
            ((InterfaceC0282Fa) qq.f9900l).p();
        } catch (RemoteException e) {
            k.i("#007 Could not call remote method.", e);
        }
    }

    @Override // u1.AbstractC2145a
    public final void y() {
        Qq qq = (Qq) this.f6916k;
        qq.getClass();
        w.b("#008 Must be called on the main UI thread.");
        k.d("Adapter called onAdClicked.");
        try {
            ((InterfaceC0282Fa) qq.f9900l).a();
        } catch (RemoteException e) {
            k.i("#007 Could not call remote method.", e);
        }
    }
}
