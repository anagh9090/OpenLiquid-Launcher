package com.google.android.gms.internal.ads;

import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import java.util.concurrent.PriorityBlockingQueue;

/* loaded from: classes.dex */
public final class E3 extends Thread {

    /* renamed from: k, reason: collision with root package name */
    public final PriorityBlockingQueue f7870k;

    /* renamed from: l, reason: collision with root package name */
    public final C0922lo f7871l;

    /* renamed from: m, reason: collision with root package name */
    public final P3.h f7872m;

    /* renamed from: n, reason: collision with root package name */
    public volatile boolean f7873n = false;

    /* renamed from: o, reason: collision with root package name */
    public final O4 f7874o;

    public E3(PriorityBlockingQueue priorityBlockingQueue, C0922lo c0922lo, P3.h hVar, O4 o42) {
        this.f7870k = priorityBlockingQueue;
        this.f7871l = c0922lo;
        this.f7872m = hVar;
        this.f7874o = o42;
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [com.google.android.gms.internal.ads.K3, java.lang.Exception] */
    public final void a() {
        int i6 = 1;
        O4 o42 = this.f7874o;
        I3 i32 = (I3) this.f7870k.take();
        SystemClock.elapsedRealtime();
        i32.i();
        Object obj = null;
        try {
            try {
                i32.d("network-queue-take");
                i32.l();
                TrafficStats.setThreadStatsTag(i32.f8694n);
                G3 f6 = this.f7871l.f(i32);
                i32.d("network-http-complete");
                if (f6.e && i32.k()) {
                    i32.f("not-modified");
                    i32.g();
                } else {
                    V0.b a6 = i32.a(f6);
                    i32.d("network-parse-complete");
                    if (((C1421x3) a6.f3638m) != null) {
                        this.f7872m.c(i32.b(), (C1421x3) a6.f3638m);
                        i32.d("network-cache-written");
                    }
                    synchronized (i32.f8695o) {
                        i32.f8699s = true;
                    }
                    o42.j(i32, a6, null);
                    i32.h(a6);
                }
            } catch (K3 e) {
                SystemClock.elapsedRealtime();
                o42.getClass();
                i32.d("post-error");
                ((A3) o42.f9559l).f7152l.post(new RunnableC1022o(i32, new V0.b(e), obj, i6));
                i32.g();
            } catch (Exception e4) {
                N3.b("Unhandled exception %s", e4.toString());
                ?? exc = new Exception(e4);
                SystemClock.elapsedRealtime();
                o42.getClass();
                i32.d("post-error");
                ((A3) o42.f9559l).f7152l.post(new RunnableC1022o(i32, new V0.b((K3) exc), obj, i6));
                i32.g();
            }
            i32.i();
        } catch (Throwable th) {
            i32.i();
            throw th;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(10);
        while (true) {
            try {
                a();
            } catch (InterruptedException unused) {
                if (this.f7873n) {
                    Thread.currentThread().interrupt();
                    return;
                }
                N3.b("Ignoring spurious interrupt of NetworkDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }
}
