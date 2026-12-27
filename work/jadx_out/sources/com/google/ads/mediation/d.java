package com.google.ads.mediation;

import E1.k;
import G1.l;
import W1.w;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.C0922lo;
import com.google.android.gms.internal.ads.InterfaceC0282Fa;
import com.google.android.gms.internal.ads.Qq;
import com.google.android.gms.internal.ads.Vl;
import u1.AbstractC2145a;
import u1.C2153i;

/* loaded from: classes.dex */
public final class d extends AbstractC2145a {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6919k = 0;

    /* renamed from: l, reason: collision with root package name */
    public final Object f6920l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f6921m;

    public d(AbstractAdViewAdapter abstractAdViewAdapter, l lVar) {
        this.f6920l = abstractAdViewAdapter;
        this.f6921m = lVar;
    }

    @Override // u1.AbstractC2145a
    public void a() {
        switch (this.f6919k) {
            case 0:
                Qq qq = (Qq) ((l) this.f6921m);
                qq.getClass();
                w.b("#008 Must be called on the main UI thread.");
                k.d("Adapter called onAdClosed.");
                try {
                    ((InterfaceC0282Fa) qq.f9900l).c();
                    return;
                } catch (RemoteException e) {
                    k.i("#007 Could not call remote method.", e);
                    return;
                }
            default:
                return;
        }
    }

    @Override // u1.AbstractC2145a
    public final void b(C2153i c2153i) {
        switch (this.f6919k) {
            case 0:
                ((Qq) ((l) this.f6921m)).i(c2153i);
                return;
            default:
                ((Vl) this.f6921m).L3(Vl.K3(c2153i), (String) this.f6920l);
                return;
        }
    }

    @Override // u1.AbstractC2145a
    public void e() {
        switch (this.f6919k) {
            case 0:
                Qq qq = (Qq) ((l) this.f6921m);
                qq.getClass();
                w.b("#008 Must be called on the main UI thread.");
                a aVar = (a) qq.f9901m;
                if (((C0922lo) qq.f9902n) == null) {
                    if (aVar == null) {
                        k.i("#007 Could not call remote method.", null);
                        return;
                    } else if (!aVar.f6914m) {
                        k.d("Could not call onAdImpression since setOverrideImpressionRecording is not set to true");
                        return;
                    }
                }
                k.d("Adapter called onAdImpression.");
                try {
                    ((InterfaceC0282Fa) qq.f9900l).o();
                    return;
                } catch (RemoteException e) {
                    k.i("#007 Could not call remote method.", e);
                    return;
                }
            default:
                return;
        }
    }

    @Override // u1.AbstractC2145a
    public void f() {
        int i6 = this.f6919k;
    }

    @Override // u1.AbstractC2145a
    public void j() {
        switch (this.f6919k) {
            case 0:
                Qq qq = (Qq) ((l) this.f6921m);
                qq.getClass();
                w.b("#008 Must be called on the main UI thread.");
                k.d("Adapter called onAdOpened.");
                try {
                    ((InterfaceC0282Fa) qq.f9900l).p();
                    return;
                } catch (RemoteException e) {
                    k.i("#007 Could not call remote method.", e);
                    return;
                }
            default:
                return;
        }
    }

    @Override // u1.AbstractC2145a
    public void y() {
        switch (this.f6919k) {
            case 0:
                Qq qq = (Qq) ((l) this.f6921m);
                qq.getClass();
                w.b("#008 Must be called on the main UI thread.");
                a aVar = (a) qq.f9901m;
                if (((C0922lo) qq.f9902n) == null) {
                    if (aVar == null) {
                        k.i("#007 Could not call remote method.", null);
                        return;
                    } else if (!aVar.f6915n) {
                        k.d("Could not call onAdClicked since setOverrideClickHandling is not set to true");
                        return;
                    }
                }
                k.d("Adapter called onAdClicked.");
                try {
                    ((InterfaceC0282Fa) qq.f9900l).a();
                    return;
                } catch (RemoteException e) {
                    k.i("#007 Could not call remote method.", e);
                    return;
                }
            default:
                return;
        }
    }

    public d(Vl vl, String str) {
        this.f6920l = str;
        this.f6921m = vl;
    }

    private final void k() {
    }
}
