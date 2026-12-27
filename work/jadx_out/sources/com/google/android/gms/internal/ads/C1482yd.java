package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import java.math.BigInteger;
import java.util.HashSet;

/* renamed from: com.google.android.gms.internal.ads.yd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1482yd implements L5 {

    /* renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.ads.internal.util.H f15541b;

    /* renamed from: c, reason: collision with root package name */
    public final C0339Ob f15542c;

    /* renamed from: d, reason: collision with root package name */
    public final C1438xd f15543d;

    /* renamed from: a, reason: collision with root package name */
    public final Object f15540a = new Object();
    public final HashSet e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    public final HashSet f15544f = new HashSet();
    public boolean g = false;

    public C1482yd(String str, com.google.android.gms.ads.internal.util.H h6) {
        this.f15543d = new C1438xd(str, h6);
        this.f15541b = h6;
        C0339Ob c0339Ob = new C0339Ob(9);
        c0339Ob.f9613l = BigInteger.ONE;
        c0339Ob.f9614m = "0";
        this.f15542c = c0339Ob;
    }

    public final void a(C1174rd c1174rd) {
        synchronized (this.f15540a) {
            this.e.add(c1174rd);
        }
    }

    public final void b() {
        synchronized (this.f15540a) {
            this.f15543d.c();
        }
    }

    public final void c() {
        synchronized (this.f15540a) {
            this.f15543d.d();
        }
    }

    public final void d() {
        synchronized (this.f15540a) {
            this.f15543d.g();
        }
    }

    public final void e() {
        synchronized (this.f15540a) {
            this.f15543d.g();
        }
    }

    public final void f(B1.V0 v02, long j6) {
        synchronized (this.f15540a) {
            this.f15543d.e(v02, j6);
        }
    }

    public final void g(HashSet hashSet) {
        synchronized (this.f15540a) {
            this.e.addAll(hashSet);
        }
    }

    @Override // com.google.android.gms.internal.ads.L5
    public final void w(boolean z5) {
        A1.r.f67A.f75j.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        if (z5) {
            if (currentTimeMillis - this.f15541b.v() > ((Long) B1.r.f441d.f444c.a(AbstractC1293u7.f14467K0)).longValue()) {
                this.f15543d.f15307d = -1;
            } else {
                this.f15543d.f15307d = this.f15541b.u();
            }
            this.g = true;
            return;
        }
        com.google.android.gms.ads.internal.util.H h6 = this.f15541b;
        h6.s();
        synchronized (h6.f6970a) {
            try {
                if (h6.f6982o != currentTimeMillis) {
                    h6.f6982o = currentTimeMillis;
                    SharedPreferences.Editor editor = h6.g;
                    if (editor != null) {
                        editor.putLong("app_last_background_time_ms", currentTimeMillis);
                        h6.g.apply();
                    }
                    h6.t();
                }
            } finally {
            }
        }
        this.f15541b.k(this.f15543d.f15307d);
    }
}
