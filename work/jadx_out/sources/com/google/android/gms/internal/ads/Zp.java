package com.google.android.gms.internal.ads;

import B1.InterfaceC0030m0;
import B1.InterfaceC0039r0;
import B1.InterfaceC0044u;
import B1.InterfaceC0045u0;
import B1.InterfaceC0050x;
import B1.InterfaceC0054z;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import d2.InterfaceC1722a;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class Zp extends B1.I implements D1.j, T5 {

    /* renamed from: k, reason: collision with root package name */
    public final C1308uf f11235k;

    /* renamed from: l, reason: collision with root package name */
    public final Context f11236l;

    /* renamed from: n, reason: collision with root package name */
    public final String f11238n;

    /* renamed from: o, reason: collision with root package name */
    public final Wp f11239o;

    /* renamed from: p, reason: collision with root package name */
    public final Vp f11240p;

    /* renamed from: q, reason: collision with root package name */
    public final E1.a f11241q;

    /* renamed from: r, reason: collision with root package name */
    public final C0875kl f11242r;

    /* renamed from: t, reason: collision with root package name */
    public C1221sg f11244t;

    /* renamed from: u, reason: collision with root package name */
    public C1309ug f11245u;

    /* renamed from: m, reason: collision with root package name */
    public AtomicBoolean f11237m = new AtomicBoolean();

    /* renamed from: s, reason: collision with root package name */
    public long f11243s = -1;

    public Zp(C1308uf c1308uf, Context context, String str, Wp wp, Vp vp, E1.a aVar, C0875kl c0875kl) {
        this.f11235k = c1308uf;
        this.f11236l = context;
        this.f11238n = str;
        this.f11239o = wp;
        this.f11240p = vp;
        this.f11241q = aVar;
        this.f11242r = c0875kl;
        vp.f10731p.set(this);
    }

    @Override // B1.J
    public final synchronized void C() {
        W1.w.b("resume must be called on the main UI thread.");
    }

    @Override // B1.J
    public final synchronized void D1() {
    }

    @Override // B1.J
    public final synchronized void D2(B1.S0 s02) {
    }

    @Override // B1.J
    public final synchronized String F() {
        return null;
    }

    @Override // B1.J
    public final synchronized void F0(B1.S s4) {
    }

    public final synchronized void G3(int i6) {
        try {
            if (this.f11237m.compareAndSet(false, true)) {
                this.f11240p.a();
                C1221sg c1221sg = this.f11244t;
                if (c1221sg != null) {
                    A1.r.f67A.f72f.s(c1221sg);
                }
                if (this.f11245u != null) {
                    long j6 = -1;
                    if (this.f11243s != -1) {
                        A1.r.f67A.f75j.getClass();
                        j6 = SystemClock.elapsedRealtime() - this.f11243s;
                    }
                    this.f11245u.d(i6, j6);
                }
                z();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // B1.J
    public final synchronized void I() {
    }

    @Override // D1.j
    public final void O() {
    }

    @Override // B1.J
    public final synchronized void T1(B7 b7) {
    }

    @Override // D1.j
    public final void U2(int i6) {
        if (i6 != 0) {
            int i7 = i6 - 1;
            if (i7 != 0) {
                if (i7 != 1) {
                    if (i7 != 2) {
                        G3(6);
                        return;
                    } else {
                        G3(3);
                        return;
                    }
                }
                G3(4);
                return;
            }
            G3(2);
            return;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006e A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0070 A[Catch: all -> 0x0026, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0026, blocks: (B:3:0x0001, B:5:0x0010, B:8:0x0028, B:11:0x0045, B:13:0x0051, B:16:0x0056, B:20:0x0068, B:24:0x0070, B:27:0x0040), top: B:2:0x0001 }] */
    /* JADX WARN: Type inference failed for: r0v13, types: [com.google.android.gms.internal.ads.K, java.lang.Object] */
    @Override // B1.J
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized boolean W2(B1.V0 v02) {
        boolean z5;
        try {
            if (((Boolean) T7.f10282d.t()).booleanValue()) {
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.ia)).booleanValue()) {
                    z5 = true;
                    if (this.f11241q.f1052m >= ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.ja)).intValue() || !z5) {
                        W1.w.b("loadAd must be called on the main UI thread.");
                    }
                    com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
                    if (com.google.android.gms.ads.internal.util.J.f(this.f11236l) && v02.f338C == null) {
                        E1.k.e("Failed to load the ad because app ID is missing.");
                        this.f11240p.z0(K.G(4, null, null));
                        return false;
                    }
                    if (!b3()) {
                        return false;
                    }
                    this.f11237m = new AtomicBoolean();
                    return this.f11239o.a(v02, this.f11238n, new Object(), new Yi(19, this));
                }
            }
            z5 = false;
            if (this.f11241q.f1052m >= ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.ja)).intValue()) {
            }
            W1.w.b("loadAd must be called on the main UI thread.");
            com.google.android.gms.ads.internal.util.J j62 = A1.r.f67A.f70c;
            if (com.google.android.gms.ads.internal.util.J.f(this.f11236l)) {
                E1.k.e("Failed to load the ad because app ID is missing.");
                this.f11240p.z0(K.G(4, null, null));
                return false;
            }
            if (!b3()) {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // B1.J
    public final void Y1(boolean z5) {
    }

    @Override // B1.J
    public final boolean b0() {
        return false;
    }

    @Override // B1.J
    public final void b2(B1.b1 b1Var) {
        this.f11239o.f10866i.f8651i = b1Var;
    }

    @Override // B1.J
    public final synchronized boolean b3() {
        boolean z5;
        W2.a aVar = this.f11239o.f10867j;
        if (aVar != null) {
            if (!aVar.isDone()) {
                z5 = true;
            }
        }
        z5 = false;
        return z5;
    }

    @Override // B1.J
    public final InterfaceC0050x d() {
        return null;
    }

    @Override // D1.j
    public final synchronized void d3() {
        C1309ug c1309ug = this.f11245u;
        if (c1309ug != null) {
            A1.r.f67A.f75j.getClass();
            c1309ug.d(1, SystemClock.elapsedRealtime() - this.f11243s);
        }
    }

    @Override // D1.j
    public final synchronized void f0() {
        if (this.f11245u != null) {
            A1.r rVar = A1.r.f67A;
            rVar.f75j.getClass();
            this.f11243s = SystemClock.elapsedRealtime();
            int i6 = this.f11245u.f14864k;
            if (i6 > 0) {
                C1221sg c1221sg = new C1221sg((ScheduledExecutorService) this.f11235k.f14831d.e(), rVar.f75j);
                this.f11244t = c1221sg;
                c1221sg.b(i6, new Xp(this, 1));
            }
        }
    }

    @Override // B1.J
    public final synchronized B1.Y0 h() {
        return null;
    }

    @Override // B1.J
    public final B1.O i() {
        return null;
    }

    @Override // B1.J
    public final Bundle j() {
        return new Bundle();
    }

    @Override // B1.J
    public final synchronized InterfaceC0039r0 k() {
        return null;
    }

    @Override // B1.J
    public final void k3(InterfaceC0417a6 interfaceC0417a6) {
        this.f11240p.f10727l.set(interfaceC0417a6);
    }

    @Override // B1.J
    public final synchronized InterfaceC0045u0 l() {
        return null;
    }

    @Override // B1.J
    public final synchronized void l1() {
        W1.w.b("pause must be called on the main UI thread.");
    }

    @Override // B1.J
    public final InterfaceC1722a m() {
        return null;
    }

    @Override // B1.J
    public final synchronized String s() {
        return this.f11238n;
    }

    @Override // B1.J
    public final synchronized void t3(boolean z5) {
    }

    @Override // B1.J
    public final synchronized void u1(B1.Y0 y02) {
        W1.w.b("setAdSize must be called on the main UI thread.");
    }

    @Override // B1.J
    public final synchronized boolean u2() {
        return false;
    }

    @Override // D1.j
    public final void v2() {
    }

    @Override // B1.J
    public final synchronized String w() {
        return null;
    }

    @Override // D1.j
    public final void w3() {
    }

    @Override // B1.J
    public final synchronized void z() {
        W1.w.b("destroy must be called on the main UI thread.");
        C1309ug c1309ug = this.f11245u;
        if (c1309ug != null) {
            c1309ug.b();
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
    public final void h0() {
    }

    @Override // B1.J
    public final void i0() {
    }

    @Override // B1.J
    public final void C1(InterfaceC0050x interfaceC0050x) {
    }

    @Override // B1.J
    public final void D3(B1.O o5) {
    }

    @Override // B1.J
    public final void M2(InterfaceC1722a interfaceC1722a) {
    }

    @Override // B1.J
    public final void Q1(InterfaceC0044u interfaceC0044u) {
    }

    @Override // B1.J
    public final void U0(C1261tc c1261tc) {
    }

    @Override // B1.J
    public final void o1(B1.U u4) {
    }

    @Override // B1.J
    public final void u0(InterfaceC0030m0 interfaceC0030m0) {
    }

    @Override // B1.J
    public final void p2(B1.V0 v02, InterfaceC0054z interfaceC0054z) {
    }
}
