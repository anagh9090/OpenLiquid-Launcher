package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class Km {

    /* renamed from: a, reason: collision with root package name */
    public long f9097a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f9098b = 0;

    /* renamed from: c, reason: collision with root package name */
    public long f9099c = 0;

    /* renamed from: d, reason: collision with root package name */
    public long f9100d = 0;
    public long e = 0;

    /* renamed from: f, reason: collision with root package name */
    public final Object f9101f = new Object();
    public final Object g = new Object();

    /* renamed from: h, reason: collision with root package name */
    public final Object f9102h = new Object();

    /* renamed from: i, reason: collision with root package name */
    public final Object f9103i = new Object();

    /* renamed from: j, reason: collision with root package name */
    public final Object f9104j = new Object();

    public final int a() {
        int i6;
        synchronized (this.g) {
            i6 = this.f9098b;
        }
        return i6;
    }

    public final synchronized long b() {
        long j6;
        synchronized (this.f9104j) {
            j6 = this.e;
        }
        return j6;
    }

    public final synchronized long c() {
        long j6;
        synchronized (this.f9103i) {
            j6 = this.f9100d;
        }
        return j6;
    }

    public final synchronized long d() {
        long j6;
        synchronized (this.f9101f) {
            j6 = this.f9097a;
        }
        return j6;
    }

    public final synchronized void e(long j6) {
        synchronized (this.f9101f) {
            this.f9097a = j6;
        }
    }

    public final void f(int i6) {
        synchronized (this.g) {
            this.f9098b = i6;
        }
    }
}
