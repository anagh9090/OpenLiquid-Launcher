package com.google.android.gms.internal.ads;

import B1.C0026k0;
import B1.InterfaceC0030m0;
import B1.InterfaceC0039r0;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import d2.InterfaceC1722a;

/* renamed from: com.google.android.gms.internal.ads.wq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1407wq extends AbstractBinderC0263Cc {

    /* renamed from: l, reason: collision with root package name */
    public final C1275tq f15216l;

    /* renamed from: m, reason: collision with root package name */
    public final C1187rq f15217m;

    /* renamed from: n, reason: collision with root package name */
    public final String f15218n;

    /* renamed from: o, reason: collision with root package name */
    public final Fq f15219o;

    /* renamed from: p, reason: collision with root package name */
    public final Context f15220p;

    /* renamed from: q, reason: collision with root package name */
    public final E1.a f15221q;

    /* renamed from: r, reason: collision with root package name */
    public final L4 f15222r;

    /* renamed from: s, reason: collision with root package name */
    public final C0875kl f15223s;

    /* renamed from: t, reason: collision with root package name */
    public Jk f15224t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f15225u = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14681v0)).booleanValue();

    public BinderC1407wq(String str, C1275tq c1275tq, Context context, C1187rq c1187rq, Fq fq, E1.a aVar, L4 l42, C0875kl c0875kl) {
        this.f15218n = str;
        this.f15216l = c1275tq;
        this.f15217m = c1187rq;
        this.f15219o = fq;
        this.f15220p = context;
        this.f15221q = aVar;
        this.f15222r = l42;
        this.f15223s = c0875kl;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0270Dc
    public final synchronized void C0(boolean z5) {
        W1.w.b("setImmersiveMode must be called on the main UI thread.");
        this.f15225u = z5;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0270Dc
    public final synchronized void E1(C0340Oc c0340Oc) {
        W1.w.b("#008 Must be called on the main UI thread.");
        Fq fq = this.f15219o;
        fq.f8225a = c0340Oc.f9615k;
        fq.f8226b = c0340Oc.f9616l;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0270Dc
    public final void G2(C0026k0 c0026k0) {
        C1187rq c1187rq = this.f15217m;
        if (c0026k0 == null) {
            c1187rq.f14015l.set(null);
        } else {
            c1187rq.f14015l.set(new C1363vq(this, c0026k0, 0));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v6, types: [com.google.android.gms.internal.ads.K, java.lang.Object] */
    public final synchronized void G3(B1.V0 v02, InterfaceC0316Kc interfaceC0316Kc, int i6) {
        try {
            boolean z5 = false;
            if (((Boolean) T7.f10287k.t()).booleanValue()) {
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.ia)).booleanValue()) {
                    z5 = true;
                }
            }
            if (this.f15221q.f1052m < ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.ja)).intValue() || !z5) {
                W1.w.b("#008 Must be called on the main UI thread.");
            }
            this.f15217m.f14016m.set(interfaceC0316Kc);
            com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
            if (com.google.android.gms.ads.internal.util.J.f(this.f15220p) && v02.f338C == null) {
                E1.k.e("Failed to load the ad because app ID is missing.");
                this.f15217m.z0(K.G(4, null, null));
                return;
            }
            if (this.f15224t != null) {
                return;
            }
            ?? obj = new Object();
            C1275tq c1275tq = this.f15216l;
            c1275tq.f14354h.f8657o.f1772l = i6;
            c1275tq.a(v02, this.f15218n, obj, new Cl(13, this));
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0270Dc
    public final void J0(InterfaceC0030m0 interfaceC0030m0) {
        W1.w.b("setOnPaidEventListener must be called on the main UI thread.");
        try {
            if (!interfaceC0030m0.c()) {
                this.f15223s.b();
            }
        } catch (RemoteException unused) {
            E1.k.j(3);
        }
        this.f15217m.f14021r.set(interfaceC0030m0);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0270Dc
    public final synchronized void Y(InterfaceC1722a interfaceC1722a) {
        a3(interfaceC1722a, this.f15225u);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0270Dc
    public final void Z0(InterfaceC0291Gc interfaceC0291Gc) {
        W1.w.b("#008 Must be called on the main UI thread.");
        this.f15217m.f14017n.set(interfaceC0291Gc);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0270Dc
    public final synchronized void Z1(B1.V0 v02, InterfaceC0316Kc interfaceC0316Kc) {
        G3(v02, interfaceC0316Kc, 2);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0270Dc
    public final synchronized String a() {
        Bh bh;
        Jk jk = this.f15224t;
        if (jk != null && (bh = jk.f10207f) != null) {
            return bh.f7342k;
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0270Dc
    public final synchronized void a3(InterfaceC1722a interfaceC1722a, boolean z5) {
        W1.w.b("#008 Must be called on the main UI thread.");
        if (this.f15224t == null) {
            E1.k.h("Rewarded can not be shown before loaded");
            this.f15217m.p(K.G(9, null, null));
            return;
        }
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14672t2)).booleanValue()) {
            this.f15222r.f9146b.c(new Throwable().getStackTrace());
        }
        this.f15224t.c((Activity) d2.b.U2(interfaceC1722a), z5);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0270Dc
    public final Bundle e() {
        W1.w.b("#008 Must be called on the main UI thread.");
        Jk jk = this.f15224t;
        if (jk != null) {
            return jk.b();
        }
        return new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0270Dc
    public final InterfaceC0039r0 f() {
        Jk jk;
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.c6)).booleanValue() && (jk = this.f15224t) != null) {
            return jk.f10207f;
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0270Dc
    public final InterfaceC0249Ac j() {
        W1.w.b("#008 Must be called on the main UI thread.");
        Jk jk = this.f15224t;
        if (jk != null) {
            return jk.f8920q;
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0270Dc
    public final void l2(C0322Lc c0322Lc) {
        W1.w.b("#008 Must be called on the main UI thread.");
        this.f15217m.f14019p.set(c0322Lc);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0270Dc
    public final boolean n() {
        W1.w.b("#008 Must be called on the main UI thread.");
        Jk jk = this.f15224t;
        if (jk != null && !jk.f8923t) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0270Dc
    public final synchronized void x2(B1.V0 v02, InterfaceC0316Kc interfaceC0316Kc) {
        G3(v02, interfaceC0316Kc, 3);
    }
}
