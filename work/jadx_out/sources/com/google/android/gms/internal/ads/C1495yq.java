package com.google.android.gms.internal.ads;

import a2.C0162a;

/* renamed from: com.google.android.gms.internal.ads.yq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1495yq {

    /* renamed from: a, reason: collision with root package name */
    public final C0162a f15648a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f15649b = new Object();

    /* renamed from: d, reason: collision with root package name */
    public volatile int f15651d = 1;

    /* renamed from: c, reason: collision with root package name */
    public volatile long f15650c = 0;

    public C1495yq(C0162a c0162a) {
        this.f15648a = c0162a;
    }

    public final boolean a() {
        boolean z5;
        synchronized (this.f15649b) {
            b();
            if (this.f15651d == 3) {
                z5 = true;
            } else {
                z5 = false;
            }
        }
        return z5;
    }

    public final void b() {
        this.f15648a.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (this.f15649b) {
            try {
                if (this.f15651d == 3) {
                    if (this.f15650c + ((Long) B1.r.f441d.f444c.a(AbstractC1293u7.p5)).longValue() <= currentTimeMillis) {
                        this.f15651d = 1;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(int i6, int i7) {
        b();
        Object obj = this.f15649b;
        this.f15648a.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (obj) {
            try {
                if (this.f15651d != i6) {
                    return;
                }
                this.f15651d = i7;
                if (this.f15651d == 3) {
                    this.f15650c = currentTimeMillis;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
