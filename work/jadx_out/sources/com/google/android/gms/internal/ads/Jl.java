package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutionException;

/* loaded from: classes.dex */
public final /* synthetic */ class Jl implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f8924k = 1;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f8925l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f8926m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f8927n;

    public /* synthetic */ Jl(Bv bv, W2.a aVar, int i6) {
        this.f8926m = bv;
        this.f8927n = aVar;
        this.f8925l = i6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8924k) {
            case 0:
                Iterator it = ((CopyOnWriteArraySet) this.f8926m).iterator();
                while (it.hasNext()) {
                    C0658fm c0658fm = (C0658fm) it.next();
                    if (!c0658fm.f12166d) {
                        int i6 = this.f8925l;
                        if (i6 != -1) {
                            c0658fm.f12164b.d(i6);
                        }
                        c0658fm.f12165c = true;
                        ((Ul) this.f8927n).mo1k(c0658fm.f12163a);
                    }
                }
                return;
            default:
                W2.a aVar = (W2.a) this.f8927n;
                int i7 = this.f8925l;
                Bv bv = (Bv) this.f8926m;
                try {
                    if (aVar.isCancelled()) {
                        bv.f7420v = null;
                        bv.cancel(false);
                    } else {
                        try {
                            bv.t(i7, At.b0(aVar));
                        } catch (ExecutionException e) {
                            bv.s(e.getCause());
                        } catch (Throwable th) {
                            bv.s(th);
                        }
                    }
                    return;
                } finally {
                    bv.r(null);
                }
        }
    }

    public /* synthetic */ Jl(CopyOnWriteArraySet copyOnWriteArraySet, int i6, Ul ul) {
        this.f8926m = copyOnWriteArraySet;
        this.f8925l = i6;
        this.f8927n = ul;
    }
}
