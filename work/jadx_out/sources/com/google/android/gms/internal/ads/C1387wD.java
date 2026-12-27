package com.google.android.gms.internal.ads;

import android.os.Looper;
import android.os.SystemClock;
import java.util.concurrent.TimeoutException;

/* renamed from: com.google.android.gms.internal.ads.wD, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1387wD {

    /* renamed from: a, reason: collision with root package name */
    public final VE f15125a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1299uD f15126b;

    /* renamed from: c, reason: collision with root package name */
    public int f15127c;

    /* renamed from: d, reason: collision with root package name */
    public Object f15128d;
    public final Looper e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f15129f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f15130h;

    public C1387wD(InterfaceC1299uD interfaceC1299uD, VE ve, Looper looper) {
        this.f15126b = interfaceC1299uD;
        this.f15125a = ve;
        this.e = looper;
    }

    public final void a() {
        K.W(!this.f15129f);
        this.f15129f = true;
        C0555dD c0555dD = (C0555dD) this.f15126b;
        synchronized (c0555dD) {
            if (!c0555dD.f11786H && c0555dD.f11815t.getThread().isAlive()) {
                c0555dD.f11813r.a(14, this).a();
                return;
            }
            AbstractC0821jb.x("Ignoring messages sent after release.");
            b(false);
        }
    }

    public final synchronized void b(boolean z5) {
        this.g = z5 | this.g;
        this.f15130h = true;
        notifyAll();
    }

    public final synchronized void c(long j6) {
        boolean z5;
        try {
            K.W(this.f15129f);
            if (this.e.getThread() != Thread.currentThread()) {
                z5 = true;
            } else {
                z5 = false;
            }
            K.W(z5);
            long elapsedRealtime = SystemClock.elapsedRealtime() + j6;
            while (!this.f15130h) {
                if (j6 > 0) {
                    wait(j6);
                    j6 = elapsedRealtime - SystemClock.elapsedRealtime();
                } else {
                    throw new TimeoutException("Message delivery timed out.");
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
