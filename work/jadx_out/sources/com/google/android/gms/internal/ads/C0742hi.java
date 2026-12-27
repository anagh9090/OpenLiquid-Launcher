package com.google.android.gms.internal.ads;

import a2.C0162a;
import android.os.SystemClock;
import java.util.Collections;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.gms.internal.ads.hi, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0742hi extends AbstractC1429xB {

    /* renamed from: m, reason: collision with root package name */
    public final ScheduledExecutorService f12375m;

    /* renamed from: n, reason: collision with root package name */
    public final C0162a f12376n;

    /* renamed from: o, reason: collision with root package name */
    public long f12377o;

    /* renamed from: p, reason: collision with root package name */
    public long f12378p;

    /* renamed from: q, reason: collision with root package name */
    public long f12379q;

    /* renamed from: r, reason: collision with root package name */
    public long f12380r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f12381s;

    /* renamed from: t, reason: collision with root package name */
    public ScheduledFuture f12382t;

    /* renamed from: u, reason: collision with root package name */
    public ScheduledFuture f12383u;

    public C0742hi(ScheduledExecutorService scheduledExecutorService, C0162a c0162a) {
        super(Collections.EMPTY_SET);
        this.f12377o = -1L;
        this.f12378p = -1L;
        this.f12379q = -1L;
        this.f12380r = -1L;
        this.f12381s = false;
        this.f12375m = scheduledExecutorService;
        this.f12376n = c0162a;
    }

    public final synchronized void f() {
        this.f12381s = false;
        k1(0L);
    }

    public final synchronized void i1(int i6) {
        if (i6 > 0) {
            long millis = TimeUnit.SECONDS.toMillis(i6);
            if (this.f12381s) {
                long j6 = this.f12379q;
                if (j6 <= 0 || millis >= j6) {
                    millis = j6;
                }
                this.f12379q = millis;
                return;
            }
            this.f12376n.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j7 = this.f12377o;
            if (elapsedRealtime > j7 || j7 - elapsedRealtime > millis) {
                k1(millis);
            }
        }
    }

    public final synchronized void j1(int i6) {
        if (i6 > 0) {
            long millis = TimeUnit.SECONDS.toMillis(i6);
            if (this.f12381s) {
                long j6 = this.f12380r;
                if (j6 <= 0 || millis >= j6) {
                    millis = j6;
                }
                this.f12380r = millis;
                return;
            }
            this.f12376n.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j7 = this.f12378p;
            if (elapsedRealtime > j7 || j7 - elapsedRealtime > millis) {
                l1(millis);
            }
        }
    }

    public final synchronized void k1(long j6) {
        try {
            ScheduledFuture scheduledFuture = this.f12382t;
            if (scheduledFuture != null && !scheduledFuture.isDone()) {
                this.f12382t.cancel(false);
            }
            this.f12376n.getClass();
            this.f12377o = SystemClock.elapsedRealtime() + j6;
            this.f12382t = this.f12375m.schedule(new RunnableC0698gi(this, 0), j6, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void l1(long j6) {
        try {
            ScheduledFuture scheduledFuture = this.f12383u;
            if (scheduledFuture != null && !scheduledFuture.isDone()) {
                this.f12383u.cancel(false);
            }
            this.f12376n.getClass();
            this.f12378p = SystemClock.elapsedRealtime() + j6;
            this.f12383u = this.f12375m.schedule(new RunnableC0698gi(this, 1), j6, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            throw th;
        }
    }
}
