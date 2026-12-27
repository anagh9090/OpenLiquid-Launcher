package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.logging.Level;

/* loaded from: classes.dex */
public abstract class Bv extends Ev {

    /* renamed from: y, reason: collision with root package name */
    public static final Z0.l f7419y = new Z0.l(Bv.class);

    /* renamed from: v, reason: collision with root package name */
    public AbstractC0972mu f7420v;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f7421w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f7422x;

    public Bv(AbstractC0972mu abstractC0972mu, boolean z5, boolean z6) {
        int size = abstractC0972mu.size();
        this.f7939r = null;
        this.f7940s = size;
        this.f7420v = abstractC0972mu;
        this.f7421w = z5;
        this.f7422x = z6;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1368vv
    public final String d() {
        AbstractC0972mu abstractC0972mu = this.f7420v;
        if (abstractC0972mu != null) {
            return "futures=".concat(abstractC0972mu.toString());
        }
        return super.d();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1368vv
    public final void e() {
        AbstractC0972mu abstractC0972mu = this.f7420v;
        boolean z5 = true;
        w(1);
        boolean z6 = this.f15080k instanceof C0885kv;
        if (abstractC0972mu == null) {
            z5 = false;
        }
        if (z5 & z6) {
            boolean m5 = m();
            Wu h6 = abstractC0972mu.h();
            while (h6.hasNext()) {
                ((Future) h6.next()).cancel(m5);
            }
        }
    }

    public final void r(AbstractC0972mu abstractC0972mu) {
        boolean z5;
        int c6 = Ev.f7937t.c(this);
        int i6 = 0;
        if (c6 >= 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        Ct.W("Less than 0 remaining futures", z5);
        if (c6 == 0) {
            if (abstractC0972mu != null) {
                Wu h6 = abstractC0972mu.h();
                while (h6.hasNext()) {
                    Future future = (Future) h6.next();
                    if (!future.isCancelled()) {
                        try {
                            t(i6, At.b0(future));
                        } catch (ExecutionException e) {
                            s(e.getCause());
                        } catch (Throwable th) {
                            s(th);
                        }
                    }
                    i6++;
                }
            }
            this.f7939r = null;
            u();
            w(2);
        }
    }

    public final void s(Throwable th) {
        String str;
        String str2;
        th.getClass();
        if (this.f7421w && !g(th)) {
            Set set = this.f7939r;
            if (set == null) {
                Set newSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
                newSetFromMap.getClass();
                if (!(this.f15080k instanceof C0885kv)) {
                    Throwable b2 = b();
                    Objects.requireNonNull(b2);
                    while (b2 != null && newSetFromMap.add(b2)) {
                        b2 = b2.getCause();
                    }
                }
                Ev.f7937t.B(this, newSetFromMap);
                Set set2 = this.f7939r;
                Objects.requireNonNull(set2);
                set = set2;
            }
            for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
                if (set.add(th2)) {
                }
            }
            if (true == (th instanceof Error)) {
                str2 = "Input Future failed with Error";
            } else {
                str2 = "Got more than one input Future failure. Logging failures after the first";
            }
            f7419y.b().logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFuture", "log", str2, th);
            return;
        }
        boolean z5 = th instanceof Error;
        if (z5) {
            if (true == z5) {
                str = "Input Future failed with Error";
            } else {
                str = "Got more than one input Future failure. Logging failures after the first";
            }
            f7419y.b().logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFuture", "log", str, th);
        }
    }

    public abstract void t(int i6, Object obj);

    public abstract void u();

    public final void v() {
        AbstractC0972mu abstractC0972mu;
        Objects.requireNonNull(this.f7420v);
        if (this.f7420v.isEmpty()) {
            u();
            return;
        }
        Lv lv = Lv.f9260k;
        if (this.f7421w) {
            Wu h6 = this.f7420v.h();
            int i6 = 0;
            while (h6.hasNext()) {
                W2.a aVar = (W2.a) h6.next();
                aVar.a(new Jl(this, aVar, i6), lv);
                i6++;
            }
            return;
        }
        if (this.f7422x) {
            abstractC0972mu = this.f7420v;
        } else {
            abstractC0972mu = null;
        }
        Ym ym = new Ym(13, this, abstractC0972mu);
        Wu h7 = this.f7420v.h();
        while (h7.hasNext()) {
            ((W2.a) h7.next()).a(ym, lv);
        }
    }

    public abstract void w(int i6);
}
