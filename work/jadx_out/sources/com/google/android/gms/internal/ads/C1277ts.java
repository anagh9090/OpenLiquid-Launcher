package com.google.android.gms.internal.ads;

import W1.InterfaceC0137b;
import W1.InterfaceC0138c;
import android.content.Context;
import android.os.DeadObjectException;
import android.os.HandlerThread;
import android.os.Parcel;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: com.google.android.gms.internal.ads.ts, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1277ts implements InterfaceC0137b, InterfaceC0138c {

    /* renamed from: k, reason: collision with root package name */
    public final Gs f14358k;

    /* renamed from: l, reason: collision with root package name */
    public final String f14359l;

    /* renamed from: m, reason: collision with root package name */
    public final String f14360m;

    /* renamed from: n, reason: collision with root package name */
    public final LinkedBlockingQueue f14361n;

    /* renamed from: o, reason: collision with root package name */
    public final HandlerThread f14362o;

    /* renamed from: p, reason: collision with root package name */
    public final V0.b f14363p;

    /* renamed from: q, reason: collision with root package name */
    public final long f14364q;

    /* renamed from: r, reason: collision with root package name */
    public final int f14365r;

    public C1277ts(Context context, int i6, String str, String str2, V0.b bVar) {
        this.f14359l = str;
        this.f14365r = i6;
        this.f14360m = str2;
        this.f14363p = bVar;
        HandlerThread handlerThread = new HandlerThread("GassDGClient");
        this.f14362o = handlerThread;
        handlerThread.start();
        this.f14364q = System.currentTimeMillis();
        Gs gs = new Gs(19621000, this, this, context, handlerThread.getLooper());
        this.f14358k = gs;
        this.f14361n = new LinkedBlockingQueue();
        gs.n();
    }

    @Override // W1.InterfaceC0137b
    public final void O(int i6) {
        try {
            b(4011, this.f14364q, null);
            this.f14361n.put(new Ms(null, 1, 1));
        } catch (InterruptedException unused) {
        }
    }

    @Override // W1.InterfaceC0137b
    public final void Q() {
        Js js;
        long j6 = this.f14364q;
        HandlerThread handlerThread = this.f14362o;
        try {
            js = (Js) this.f14358k.u();
        } catch (DeadObjectException | IllegalStateException unused) {
            js = null;
        }
        if (js != null) {
            try {
                Ks ks = new Ks(1, 1, this.f14365r - 1, this.f14359l, this.f14360m);
                Parcel Q5 = js.Q();
                AbstractC1467y5.c(Q5, ks);
                Parcel f0 = js.f0(Q5, 3);
                Ms ms = (Ms) AbstractC1467y5.a(f0, Ms.CREATOR);
                f0.recycle();
                b(5011, j6, null);
                this.f14361n.put(ms);
            } finally {
                try {
                } finally {
                }
            }
        }
    }

    public final void a() {
        Gs gs = this.f14358k;
        if (gs != null) {
            if (gs.a() || gs.f()) {
                gs.k();
            }
        }
    }

    public final void b(int i6, long j6, Exception exc) {
        this.f14363p.g(i6, System.currentTimeMillis() - j6, exc);
    }

    @Override // W1.InterfaceC0138c
    public final void f0(T1.b bVar) {
        try {
            b(4012, this.f14364q, null);
            this.f14361n.put(new Ms(null, 1, 1));
        } catch (InterruptedException unused) {
        }
    }
}
