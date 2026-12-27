package com.google.android.gms.internal.ads;

import B1.InterfaceC0030m0;
import B1.InterfaceC0039r0;
import B1.InterfaceC0044u;
import B1.InterfaceC0045u0;
import B1.InterfaceC0050x;
import B1.InterfaceC0054z;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import d2.InterfaceC1722a;

/* loaded from: classes.dex */
public final class Do extends B1.I {

    /* renamed from: k, reason: collision with root package name */
    public final B1.Y0 f7827k;

    /* renamed from: l, reason: collision with root package name */
    public final Context f7828l;

    /* renamed from: m, reason: collision with root package name */
    public final C1100pq f7829m;

    /* renamed from: n, reason: collision with root package name */
    public final String f7830n;

    /* renamed from: o, reason: collision with root package name */
    public final E1.a f7831o;

    /* renamed from: p, reason: collision with root package name */
    public final Ao f7832p;

    /* renamed from: q, reason: collision with root package name */
    public final C1187rq f7833q;

    /* renamed from: r, reason: collision with root package name */
    public final L4 f7834r;

    /* renamed from: s, reason: collision with root package name */
    public final C0875kl f7835s;

    /* renamed from: t, reason: collision with root package name */
    public C0524cj f7836t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f7837u = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14681v0)).booleanValue();

    public Do(Context context, B1.Y0 y02, String str, C1100pq c1100pq, Ao ao, C1187rq c1187rq, E1.a aVar, L4 l42, C0875kl c0875kl) {
        this.f7827k = y02;
        this.f7830n = str;
        this.f7828l = context;
        this.f7829m = c1100pq;
        this.f7832p = ao;
        this.f7833q = c1187rq;
        this.f7831o = aVar;
        this.f7834r = l42;
        this.f7835s = c0875kl;
    }

    @Override // B1.J
    public final synchronized void C() {
        W1.w.b("resume must be called on the main UI thread.");
        C0524cj c0524cj = this.f7836t;
        if (c0524cj != null) {
            Qh qh = c0524cj.f10205c;
            qh.getClass();
            qh.g1(new C0441an(null, 2));
        }
    }

    @Override // B1.J
    public final void C1(InterfaceC0050x interfaceC0050x) {
        W1.w.b("setAdListener must be called on the main UI thread.");
        this.f7832p.f7224k.set(interfaceC0050x);
    }

    @Override // B1.J
    public final synchronized void D1() {
        W1.w.b("showInterstitial must be called on the main UI thread.");
        if (this.f7836t == null) {
            E1.k.h("Interstitial can not be shown before loaded.");
            this.f7832p.p(K.G(9, null, null));
        } else {
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14672t2)).booleanValue()) {
                this.f7834r.f9146b.c(new Throwable().getStackTrace());
            }
            this.f7836t.b(null, this.f7837u);
        }
    }

    @Override // B1.J
    public final void D3(B1.O o5) {
        W1.w.b("setAppEventListener must be called on the main UI thread.");
        this.f7832p.w(o5);
    }

    @Override // B1.J
    public final synchronized String F() {
        Bh bh;
        C0524cj c0524cj = this.f7836t;
        if (c0524cj != null && (bh = c0524cj.f10207f) != null) {
            return bh.f7342k;
        }
        return null;
    }

    public final synchronized boolean G3() {
        C0524cj c0524cj = this.f7836t;
        if (c0524cj != null) {
            if (!c0524cj.f11637n.f11485l.get()) {
                return true;
            }
        }
        return false;
    }

    @Override // B1.J
    public final void I() {
    }

    @Override // B1.J
    public final synchronized void M2(InterfaceC1722a interfaceC1722a) {
        if (this.f7836t == null) {
            E1.k.h("Interstitial can not be shown before loaded.");
            this.f7832p.p(K.G(9, null, null));
            return;
        }
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14672t2)).booleanValue()) {
            this.f7834r.f9146b.c(new Throwable().getStackTrace());
        }
        this.f7836t.b((Activity) d2.b.U2(interfaceC1722a), this.f7837u);
    }

    @Override // B1.J
    public final synchronized void T1(B7 b7) {
        W1.w.b("setOnCustomRenderedAdLoadedListener must be called on the main UI thread.");
        this.f7829m.f13709f = b7;
    }

    @Override // B1.J
    public final void U0(C1261tc c1261tc) {
        this.f7833q.f14018o.set(c1261tc);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006e A[Catch: all -> 0x0026, TRY_LEAVE, TryCatch #0 {all -> 0x0026, blocks: (B:3:0x0001, B:5:0x0010, B:8:0x0028, B:11:0x0045, B:13:0x0052, B:15:0x0056, B:17:0x005f, B:21:0x0068, B:23:0x006e, B:26:0x0040), top: B:2:0x0001 }] */
    @Override // B1.J
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized boolean W2(B1.V0 v02) {
        boolean z5;
        try {
            if (((Boolean) T7.f10285i.t()).booleanValue()) {
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.ia)).booleanValue()) {
                    z5 = true;
                    if (this.f7831o.f1052m >= ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.ja)).intValue() || !z5) {
                        W1.w.b("loadAd must be called on the main UI thread.");
                    }
                    com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
                    if (!com.google.android.gms.ads.internal.util.J.f(this.f7828l) && v02.f338C == null) {
                        E1.k.e("Failed to load the ad because app ID is missing.");
                        Ao ao = this.f7832p;
                        if (ao != null) {
                            ao.z0(K.G(4, null, null));
                        }
                    } else if (!G3()) {
                        L.o(this.f7828l, v02.f351p);
                        this.f7836t = null;
                        return this.f7829m.b(v02, this.f7830n, new C0968mq(this.f7827k), new Cl(8, this));
                    }
                    return false;
                }
            }
            z5 = false;
            if (this.f7831o.f1052m >= ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.ja)).intValue()) {
            }
            W1.w.b("loadAd must be called on the main UI thread.");
            com.google.android.gms.ads.internal.util.J j62 = A1.r.f67A.f70c;
            if (!com.google.android.gms.ads.internal.util.J.f(this.f7828l)) {
            }
            if (!G3()) {
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // B1.J
    public final synchronized void Y1(boolean z5) {
        W1.w.b("setImmersiveMode must be called on the main UI thread.");
        this.f7837u = z5;
    }

    @Override // B1.J
    public final synchronized boolean b0() {
        W1.w.b("isLoaded must be called on the main UI thread.");
        return G3();
    }

    @Override // B1.J
    public final synchronized boolean b3() {
        return this.f7829m.a();
    }

    @Override // B1.J
    public final InterfaceC0050x d() {
        return this.f7832p.e();
    }

    @Override // B1.J
    public final B1.Y0 h() {
        return null;
    }

    @Override // B1.J
    public final void h0() {
        W1.w.b("setAdMetadataListener must be called on the main UI thread.");
    }

    @Override // B1.J
    public final B1.O i() {
        B1.O o5;
        Ao ao = this.f7832p;
        synchronized (ao) {
            o5 = (B1.O) ao.f7225l.get();
        }
        return o5;
    }

    @Override // B1.J
    public final Bundle j() {
        W1.w.b("getAdMetadata must be called on the main UI thread.");
        return new Bundle();
    }

    @Override // B1.J
    public final synchronized InterfaceC0039r0 k() {
        C0524cj c0524cj;
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.c6)).booleanValue() && (c0524cj = this.f7836t) != null) {
            return c0524cj.f10207f;
        }
        return null;
    }

    @Override // B1.J
    public final void k3(InterfaceC0417a6 interfaceC0417a6) {
    }

    @Override // B1.J
    public final InterfaceC0045u0 l() {
        return null;
    }

    @Override // B1.J
    public final synchronized void l1() {
        W1.w.b("pause must be called on the main UI thread.");
        C0524cj c0524cj = this.f7836t;
        if (c0524cj != null) {
            Qh qh = c0524cj.f10205c;
            qh.getClass();
            qh.g1(new C0533cs(null, 3));
        }
    }

    @Override // B1.J
    public final InterfaceC1722a m() {
        return null;
    }

    @Override // B1.J
    public final void o1(B1.U u4) {
        this.f7832p.f7228o.set(u4);
    }

    @Override // B1.J
    public final void p2(B1.V0 v02, InterfaceC0054z interfaceC0054z) {
        this.f7832p.f7227n.set(interfaceC0054z);
        W2(v02);
    }

    @Override // B1.J
    public final synchronized String s() {
        return this.f7830n;
    }

    @Override // B1.J
    public final void t3(boolean z5) {
    }

    @Override // B1.J
    public final void u0(InterfaceC0030m0 interfaceC0030m0) {
        W1.w.b("setPaidEventListener must be called on the main UI thread.");
        try {
            if (!interfaceC0030m0.c()) {
                this.f7835s.b();
            }
        } catch (RemoteException unused) {
            E1.k.j(3);
        }
        this.f7832p.f7226m.set(interfaceC0030m0);
    }

    @Override // B1.J
    public final synchronized boolean u2() {
        return false;
    }

    @Override // B1.J
    public final synchronized String w() {
        Bh bh;
        C0524cj c0524cj = this.f7836t;
        if (c0524cj != null && (bh = c0524cj.f10207f) != null) {
            return bh.f7342k;
        }
        return null;
    }

    @Override // B1.J
    public final synchronized void z() {
        W1.w.b("destroy must be called on the main UI thread.");
        C0524cj c0524cj = this.f7836t;
        if (c0524cj != null) {
            Qh qh = c0524cj.f10205c;
            qh.getClass();
            qh.g1(new C0533cs(null, 4));
        }
    }

    @Override // B1.J
    public final void G() {
    }

    @Override // B1.J
    public final void R() {
    }

    @Override // B1.J
    public final void T() {
    }

    @Override // B1.J
    public final void e0() {
    }

    @Override // B1.J
    public final void i0() {
    }

    @Override // B1.J
    public final void D2(B1.S0 s02) {
    }

    @Override // B1.J
    public final void F0(B1.S s4) {
    }

    @Override // B1.J
    public final void Q1(InterfaceC0044u interfaceC0044u) {
    }

    @Override // B1.J
    public final void b2(B1.b1 b1Var) {
    }

    @Override // B1.J
    public final void u1(B1.Y0 y02) {
    }
}
