package com.google.android.gms.internal.ads;

import B1.InterfaceC0030m0;
import B1.InterfaceC0039r0;
import B1.InterfaceC0044u;
import B1.InterfaceC0045u0;
import B1.InterfaceC0050x;
import B1.InterfaceC0054z;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import d2.InterfaceC1722a;
import java.util.Collections;

/* renamed from: com.google.android.gms.internal.ads.yo, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1493yo extends B1.I implements InterfaceC0654fi {

    /* renamed from: k, reason: collision with root package name */
    public final Context f15633k;

    /* renamed from: l, reason: collision with root package name */
    public final C0488bq f15634l;

    /* renamed from: m, reason: collision with root package name */
    public final String f15635m;

    /* renamed from: n, reason: collision with root package name */
    public final Ao f15636n;

    /* renamed from: o, reason: collision with root package name */
    public B1.Y0 f15637o;

    /* renamed from: p, reason: collision with root package name */
    public final Hq f15638p;

    /* renamed from: q, reason: collision with root package name */
    public final E1.a f15639q;

    /* renamed from: r, reason: collision with root package name */
    public final C0875kl f15640r;

    /* renamed from: s, reason: collision with root package name */
    public AbstractC1397wg f15641s;

    public BinderC1493yo(Context context, B1.Y0 y02, String str, C0488bq c0488bq, Ao ao, E1.a aVar, C0875kl c0875kl) {
        this.f15633k = context;
        this.f15634l = c0488bq;
        this.f15637o = y02;
        this.f15635m = str;
        this.f15636n = ao;
        this.f15638p = c0488bq.f11520k;
        this.f15639q = aVar;
        this.f15640r = c0875kl;
        c0488bq.f11517h.f1(this, c0488bq.f11513b);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0041 A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #0 {all -> 0x0036, blocks: (B:3:0x0001, B:5:0x000f, B:7:0x0021, B:10:0x003d, B:12:0x0041, B:19:0x0038), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0052 A[DONT_GENERATE] */
    @Override // B1.J
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void C() {
        AbstractC1397wg abstractC1397wg;
        try {
            if (((Boolean) T7.f10284h.t()).booleanValue()) {
                C1161r7 c1161r7 = AbstractC1293u7.ea;
                B1.r rVar = B1.r.f441d;
                if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                    if (this.f15639q.f1052m < ((Integer) rVar.f444c.a(AbstractC1293u7.ka)).intValue()) {
                    }
                    abstractC1397wg = this.f15641s;
                    if (abstractC1397wg == null) {
                        Qh qh = abstractC1397wg.f10205c;
                        qh.getClass();
                        qh.g1(new C0441an(null, 2));
                        return;
                    }
                    return;
                }
            }
            W1.w.b("resume must be called on the main UI thread.");
            abstractC1397wg = this.f15641s;
            if (abstractC1397wg == null) {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // B1.J
    public final void C1(InterfaceC0050x interfaceC0050x) {
        if (I3()) {
            W1.w.b("setAdListener must be called on the main UI thread.");
        }
        this.f15636n.f7224k.set(interfaceC0050x);
    }

    @Override // B1.J
    public final void D1() {
    }

    @Override // B1.J
    public final synchronized void D2(B1.S0 s02) {
        try {
            if (I3()) {
                W1.w.b("setVideoOptions must be called on the main UI thread.");
            }
            this.f15638p.f8648d = s02;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // B1.J
    public final void D3(B1.O o5) {
        if (I3()) {
            W1.w.b("setAppEventListener must be called on the main UI thread.");
        }
        this.f15636n.w(o5);
    }

    @Override // B1.J
    public final synchronized String F() {
        Bh bh;
        AbstractC1397wg abstractC1397wg = this.f15641s;
        if (abstractC1397wg != null && (bh = abstractC1397wg.f10207f) != null) {
            return bh.f7342k;
        }
        return null;
    }

    @Override // B1.J
    public final synchronized void F0(B1.S s4) {
        W1.w.b("setCorrelationIdProvider must be called on the main UI thread");
        this.f15638p.f8663u = s4;
    }

    public final synchronized void G3(B1.Y0 y02) {
        Hq hq = this.f15638p;
        hq.f8646b = y02;
        hq.f8659q = this.f15637o.f376x;
    }

    public final synchronized boolean H3(B1.V0 v02) {
        try {
            if (I3()) {
                W1.w.b("loadAd must be called on the main UI thread.");
            }
            com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
            if (com.google.android.gms.ads.internal.util.J.f(this.f15633k) && v02.f338C == null) {
                E1.k.e("Failed to load the ad because app ID is missing.");
                Ao ao = this.f15636n;
                if (ao != null) {
                    ao.z0(K.G(4, null, null));
                }
                return false;
            }
            L.o(this.f15633k, v02.f351p);
            return this.f15634l.b(v02, this.f15635m, null, new Yi(15, this));
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // B1.J
    public final synchronized void I() {
        W1.w.b("recordManualImpression must be called on the main UI thread.");
        AbstractC1397wg abstractC1397wg = this.f15641s;
        if (abstractC1397wg != null) {
            abstractC1397wg.h();
        }
    }

    public final boolean I3() {
        boolean z5;
        if (((Boolean) T7.f10283f.t()).booleanValue()) {
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.ia)).booleanValue()) {
                z5 = true;
                if (this.f15639q.f1052m >= ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.ja)).intValue() || !z5) {
                    return true;
                }
                return false;
            }
        }
        z5 = false;
        if (this.f15639q.f1052m >= ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.ja)).intValue()) {
        }
        return true;
    }

    @Override // B1.J
    public final void Q1(InterfaceC0044u interfaceC0044u) {
        if (I3()) {
            W1.w.b("setAdListener must be called on the main UI thread.");
        }
        Co co = this.f15634l.e;
        synchronized (co) {
            co.f7554k = interfaceC0044u;
        }
    }

    @Override // B1.J
    public final synchronized void T1(B7 b7) {
        W1.w.b("setOnCustomRenderedAdLoadedListener must be called on the main UI thread.");
        this.f15634l.g = b7;
    }

    @Override // B1.J
    public final synchronized boolean W2(B1.V0 v02) {
        G3(this.f15637o);
        return H3(v02);
    }

    @Override // B1.J
    public final void Y1(boolean z5) {
    }

    @Override // B1.J
    public final boolean b0() {
        return false;
    }

    @Override // B1.J
    public final synchronized boolean b3() {
        return this.f15634l.a();
    }

    @Override // B1.J
    public final InterfaceC0050x d() {
        return this.f15636n.e();
    }

    @Override // B1.J
    public final synchronized B1.Y0 h() {
        W1.w.b("getAdSize must be called on the main UI thread.");
        AbstractC1397wg abstractC1397wg = this.f15641s;
        if (abstractC1397wg != null) {
            return L.f(this.f15633k, Collections.singletonList(abstractC1397wg.f()));
        }
        return this.f15638p.f8646b;
    }

    @Override // B1.J
    public final void h0() {
        W1.w.b("setAdMetadataListener must be called on the main UI thread.");
    }

    @Override // B1.J
    public final B1.O i() {
        B1.O o5;
        Ao ao = this.f15636n;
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
        AbstractC1397wg abstractC1397wg;
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.c6)).booleanValue() && (abstractC1397wg = this.f15641s) != null) {
            return abstractC1397wg.f10207f;
        }
        return null;
    }

    @Override // B1.J
    public final void k3(InterfaceC0417a6 interfaceC0417a6) {
    }

    @Override // B1.J
    public final synchronized InterfaceC0045u0 l() {
        W1.w.b("getVideoController must be called from the main thread.");
        AbstractC1397wg abstractC1397wg = this.f15641s;
        if (abstractC1397wg != null) {
            return abstractC1397wg.e();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0041 A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #0 {all -> 0x0036, blocks: (B:3:0x0001, B:5:0x000f, B:7:0x0021, B:10:0x003d, B:12:0x0041, B:19:0x0038), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0052 A[DONT_GENERATE] */
    @Override // B1.J
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void l1() {
        AbstractC1397wg abstractC1397wg;
        try {
            if (((Boolean) T7.g.t()).booleanValue()) {
                C1161r7 c1161r7 = AbstractC1293u7.ga;
                B1.r rVar = B1.r.f441d;
                if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                    if (this.f15639q.f1052m < ((Integer) rVar.f444c.a(AbstractC1293u7.ka)).intValue()) {
                    }
                    abstractC1397wg = this.f15641s;
                    if (abstractC1397wg == null) {
                        Qh qh = abstractC1397wg.f10205c;
                        qh.getClass();
                        qh.g1(new C0533cs(null, 3));
                        return;
                    }
                    return;
                }
            }
            W1.w.b("pause must be called on the main UI thread.");
            abstractC1397wg = this.f15641s;
            if (abstractC1397wg == null) {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // B1.J
    public final InterfaceC1722a m() {
        if (I3()) {
            W1.w.b("getAdFrame must be called on the main UI thread.");
        }
        return new d2.b(this.f15634l.f11516f);
    }

    @Override // B1.J
    public final synchronized String s() {
        return this.f15635m;
    }

    @Override // B1.J
    public final synchronized void t3(boolean z5) {
        try {
            if (I3()) {
                W1.w.b("setManualImpressionsEnabled must be called from the main thread.");
            }
            this.f15638p.e = z5;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // B1.J
    public final void u0(InterfaceC0030m0 interfaceC0030m0) {
        if (I3()) {
            W1.w.b("setPaidEventListener must be called on the main UI thread.");
        }
        try {
            if (!interfaceC0030m0.c()) {
                this.f15640r.b();
            }
        } catch (RemoteException unused) {
            E1.k.j(3);
        }
        this.f15636n.f7226m.set(interfaceC0030m0);
    }

    @Override // B1.J
    public final synchronized void u1(B1.Y0 y02) {
        W1.w.b("setAdSize must be called on the main UI thread.");
        this.f15638p.f8646b = y02;
        this.f15637o = y02;
        AbstractC1397wg abstractC1397wg = this.f15641s;
        if (abstractC1397wg != null) {
            abstractC1397wg.i(this.f15634l.f11516f, y02);
        }
    }

    @Override // B1.J
    public final synchronized boolean u2() {
        AbstractC1397wg abstractC1397wg = this.f15641s;
        if (abstractC1397wg != null) {
            if (abstractC1397wg.f10204b.f15973q0) {
                return true;
            }
        }
        return false;
    }

    @Override // B1.J
    public final synchronized String w() {
        Bh bh;
        AbstractC1397wg abstractC1397wg = this.f15641s;
        if (abstractC1397wg != null && (bh = abstractC1397wg.f10207f) != null) {
            return bh.f7342k;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0041 A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #0 {all -> 0x0036, blocks: (B:3:0x0001, B:5:0x000f, B:7:0x0021, B:10:0x003d, B:12:0x0041, B:19:0x0038), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0052 A[DONT_GENERATE] */
    @Override // B1.J
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void z() {
        AbstractC1397wg abstractC1397wg;
        try {
            if (((Boolean) T7.e.t()).booleanValue()) {
                C1161r7 c1161r7 = AbstractC1293u7.fa;
                B1.r rVar = B1.r.f441d;
                if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                    if (this.f15639q.f1052m < ((Integer) rVar.f444c.a(AbstractC1293u7.ka)).intValue()) {
                    }
                    abstractC1397wg = this.f15641s;
                    if (abstractC1397wg == null) {
                        Qh qh = abstractC1397wg.f10205c;
                        qh.getClass();
                        qh.g1(new C0533cs(null, 4));
                        return;
                    }
                    return;
                }
            }
            W1.w.b("destroy must be called on the main UI thread.");
            abstractC1397wg = this.f15641s;
            if (abstractC1397wg == null) {
            }
        } catch (Throwable th) {
            throw th;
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
    public final void M2(InterfaceC1722a interfaceC1722a) {
    }

    @Override // B1.J
    public final void U0(C1261tc c1261tc) {
    }

    @Override // B1.J
    public final void b2(B1.b1 b1Var) {
    }

    @Override // B1.J
    public final void o1(B1.U u4) {
    }

    @Override // B1.J
    public final void p2(B1.V0 v02, InterfaceC0054z interfaceC0054z) {
    }
}
