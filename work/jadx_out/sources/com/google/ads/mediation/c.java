package com.google.ads.mediation;

import E1.k;
import G1.j;
import H3.e;
import W1.w;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.InterfaceC0282Fa;
import com.google.android.gms.internal.ads.Qq;
import u1.C2153i;

/* loaded from: classes.dex */
public final class c extends F1.b {

    /* renamed from: c, reason: collision with root package name */
    public final AbstractAdViewAdapter f6917c;

    /* renamed from: d, reason: collision with root package name */
    public final j f6918d;

    public c(AbstractAdViewAdapter abstractAdViewAdapter, j jVar) {
        this.f6917c = abstractAdViewAdapter;
        this.f6918d = jVar;
    }

    @Override // u1.p
    public final void c(C2153i c2153i) {
        ((Qq) this.f6918d).h(c2153i);
    }

    @Override // u1.p
    public final void f(Object obj) {
        F1.a aVar = (F1.a) obj;
        AbstractAdViewAdapter abstractAdViewAdapter = this.f6917c;
        abstractAdViewAdapter.mInterstitialAd = aVar;
        j jVar = this.f6918d;
        aVar.b(new e(abstractAdViewAdapter, jVar));
        Qq qq = (Qq) jVar;
        qq.getClass();
        w.b("#008 Must be called on the main UI thread.");
        k.d("Adapter called onAdLoaded.");
        try {
            ((InterfaceC0282Fa) qq.f9900l).n();
        } catch (RemoteException e) {
            k.i("#007 Could not call remote method.", e);
        }
    }
}
