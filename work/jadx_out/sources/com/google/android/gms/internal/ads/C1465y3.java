package com.google.android.gms.internal.ads;

import android.os.Process;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.PriorityBlockingQueue;

/* renamed from: com.google.android.gms.internal.ads.y3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1465y3 extends Thread {

    /* renamed from: q, reason: collision with root package name */
    public static final boolean f15501q = N3.f9418a;

    /* renamed from: k, reason: collision with root package name */
    public final PriorityBlockingQueue f15502k;

    /* renamed from: l, reason: collision with root package name */
    public final PriorityBlockingQueue f15503l;

    /* renamed from: m, reason: collision with root package name */
    public final P3.h f15504m;

    /* renamed from: n, reason: collision with root package name */
    public volatile boolean f15505n = false;

    /* renamed from: o, reason: collision with root package name */
    public final androidx.work.impl.constraints.trackers.h f15506o;

    /* renamed from: p, reason: collision with root package name */
    public final O4 f15507p;

    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.work.impl.constraints.trackers.h, java.lang.Object] */
    public C1465y3(PriorityBlockingQueue priorityBlockingQueue, PriorityBlockingQueue priorityBlockingQueue2, P3.h hVar, O4 o42) {
        this.f15502k = priorityBlockingQueue;
        this.f15503l = priorityBlockingQueue2;
        this.f15504m = hVar;
        this.f15507p = o42;
        ?? obj = new Object();
        obj.f6658k = new HashMap();
        obj.f6661n = o42;
        obj.f6659l = this;
        obj.f6660m = priorityBlockingQueue2;
        this.f15506o = obj;
    }

    public final void a() {
        boolean z5;
        I3 i32 = (I3) this.f15502k.take();
        i32.d("cache-queue-take");
        i32.i();
        try {
            i32.l();
            C1421x3 a6 = this.f15504m.a(i32.b());
            if (a6 == null) {
                i32.d("cache-miss");
                if (!this.f15506o.y(i32)) {
                    this.f15503l.put(i32);
                }
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                boolean z6 = false;
                if (a6.e < currentTimeMillis) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    i32.d("cache-hit-expired");
                    i32.f8700t = a6;
                    if (!this.f15506o.y(i32)) {
                        this.f15503l.put(i32);
                    }
                } else {
                    i32.d("cache-hit");
                    byte[] bArr = a6.f15266a;
                    Map map = a6.g;
                    V0.b a7 = i32.a(new G3(200, bArr, map, G3.a(map), false));
                    i32.d("cache-hit-parsed");
                    if (((K3) a7.f3639n) == null) {
                        z6 = true;
                    }
                    if (!z6) {
                        i32.d("cache-parsing-failed");
                        P3.h hVar = this.f15504m;
                        String b2 = i32.b();
                        synchronized (hVar) {
                            try {
                                C1421x3 a8 = hVar.a(b2);
                                if (a8 != null) {
                                    a8.f15270f = 0L;
                                    a8.e = 0L;
                                    hVar.c(b2, a8);
                                }
                            } finally {
                            }
                        }
                        i32.f8700t = null;
                        if (!this.f15506o.y(i32)) {
                            this.f15503l.put(i32);
                        }
                    } else if (a6.f15270f < currentTimeMillis) {
                        i32.d("cache-hit-refresh-needed");
                        i32.f8700t = a6;
                        a7.f3636k = true;
                        if (!this.f15506o.y(i32)) {
                            this.f15507p.j(i32, a7, new Rv(this, i32, 3, false));
                        } else {
                            this.f15507p.j(i32, a7, null);
                        }
                    } else {
                        this.f15507p.j(i32, a7, null);
                    }
                }
            }
            i32.i();
        } catch (Throwable th) {
            i32.i();
            throw th;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (f15501q) {
            N3.a("start new dispatcher", new Object[0]);
        }
        Process.setThreadPriority(10);
        this.f15504m.b();
        while (true) {
            try {
                a();
            } catch (InterruptedException unused) {
                if (this.f15505n) {
                    Thread.currentThread().interrupt();
                    return;
                }
                N3.b("Ignoring spurious interrupt of CacheDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }
}
