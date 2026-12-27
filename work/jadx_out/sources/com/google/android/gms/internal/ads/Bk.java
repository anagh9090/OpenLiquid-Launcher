package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class Bk implements Callable {

    /* renamed from: k, reason: collision with root package name */
    public final m2.h f7367k;

    /* renamed from: l, reason: collision with root package name */
    public final Context f7368l;

    /* renamed from: m, reason: collision with root package name */
    public final C0875kl f7369m;

    /* renamed from: n, reason: collision with root package name */
    public final Qm f7370n;

    /* renamed from: o, reason: collision with root package name */
    public final Executor f7371o;

    /* renamed from: p, reason: collision with root package name */
    public final L4 f7372p;

    /* renamed from: q, reason: collision with root package name */
    public final E1.a f7373q;

    /* renamed from: r, reason: collision with root package name */
    public final Nr f7374r;

    /* renamed from: s, reason: collision with root package name */
    public final Vm f7375s;

    /* renamed from: t, reason: collision with root package name */
    public final Jq f7376t;

    public Bk(Context context, Executor executor, L4 l42, E1.a aVar, m2.h hVar, Qm qm, Nr nr, C0875kl c0875kl, Vm vm, Jq jq) {
        this.f7368l = context;
        this.f7371o = executor;
        this.f7372p = l42;
        this.f7373q = aVar;
        this.f7367k = hVar;
        this.f7370n = qm;
        this.f7374r = nr;
        this.f7369m = c0875kl;
        this.f7375s = vm;
        this.f7376t = jq;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Dk dk = new Dk(this);
        synchronized (dk) {
            C1544zv X5 = At.X(At.V(new C0805j2(dk.f7800c, dk.f7802f, dk.g, dk.f7799b, dk.f7806k, dk.f7807l, (String) B1.r.f441d.f444c.a(AbstractC1293u7.f14662r3)), AbstractC0257Bd.e), new C0822jc(1, dk), dk.e);
            dk.f7808m = X5;
            L.n(X5, "NativeJavascriptExecutor.initializeEngine");
        }
        return dk;
    }
}
