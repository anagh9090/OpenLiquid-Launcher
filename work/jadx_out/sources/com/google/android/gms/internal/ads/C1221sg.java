package com.google.android.gms.internal.ads;

import a2.C0162a;
import android.os.SystemClock;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.gms.internal.ads.sg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1221sg implements L5 {

    /* renamed from: a, reason: collision with root package name */
    public final ScheduledExecutorService f14116a;

    /* renamed from: b, reason: collision with root package name */
    public final C0162a f14117b;

    /* renamed from: c, reason: collision with root package name */
    public ScheduledFuture f14118c;

    /* renamed from: d, reason: collision with root package name */
    public long f14119d = -1;
    public long e = -1;

    /* renamed from: f, reason: collision with root package name */
    public Xp f14120f = null;
    public boolean g = false;

    public C1221sg(ScheduledExecutorService scheduledExecutorService, C0162a c0162a) {
        this.f14116a = scheduledExecutorService;
        this.f14117b = c0162a;
        A1.r.f67A.f72f.n(this);
    }

    public final synchronized void a() {
        try {
            if (!this.g) {
                ScheduledFuture scheduledFuture = this.f14118c;
                if (scheduledFuture != null && !scheduledFuture.isDone()) {
                    this.f14118c.cancel(true);
                    long j6 = this.f14119d;
                    this.f14117b.getClass();
                    this.e = j6 - SystemClock.elapsedRealtime();
                } else {
                    this.e = -1L;
                }
                this.g = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(int i6, Xp xp) {
        this.f14120f = xp;
        this.f14117b.getClass();
        long j6 = i6;
        this.f14119d = SystemClock.elapsedRealtime() + j6;
        this.f14118c = this.f14116a.schedule(xp, j6, TimeUnit.MILLISECONDS);
    }

    @Override // com.google.android.gms.internal.ads.L5
    public final void w(boolean z5) {
        ScheduledFuture scheduledFuture;
        if (z5) {
            synchronized (this) {
                try {
                    if (this.g) {
                        if (this.e > 0 && (scheduledFuture = this.f14118c) != null && scheduledFuture.isCancelled()) {
                            this.f14118c = this.f14116a.schedule(this.f14120f, this.e, TimeUnit.MILLISECONDS);
                        }
                        this.g = false;
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        a();
    }
}
