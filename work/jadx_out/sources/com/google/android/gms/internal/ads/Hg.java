package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class Hg implements E5 {

    /* renamed from: k, reason: collision with root package name */
    public final C0354Qe f8617k;

    /* renamed from: l, reason: collision with root package name */
    public final Executor f8618l;

    /* renamed from: m, reason: collision with root package name */
    public final AtomicReference f8619m = new AtomicReference();

    public Hg(C0354Qe c0354Qe, Executor executor) {
        this.f8617k = c0354Qe;
        this.f8618l = executor;
    }

    @Override // com.google.android.gms.internal.ads.E5
    public final synchronized void C0(D5 d52) {
        if (this.f8617k != null) {
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Cb)).booleanValue()) {
                if (d52.f7601j) {
                    AtomicReference atomicReference = this.f8619m;
                    Boolean bool = Boolean.TRUE;
                    if (!bool.equals(atomicReference.getAndSet(bool))) {
                        Executor executor = this.f8618l;
                        C0354Qe c0354Qe = this.f8617k;
                        Objects.requireNonNull(c0354Qe);
                        executor.execute(new RunnableC0295Gg(c0354Qe, 0));
                        return;
                    }
                }
                if (!d52.f7601j) {
                    AtomicReference atomicReference2 = this.f8619m;
                    Boolean bool2 = Boolean.FALSE;
                    if (!bool2.equals(atomicReference2.getAndSet(bool2))) {
                        Executor executor2 = this.f8618l;
                        C0354Qe c0354Qe2 = this.f8617k;
                        Objects.requireNonNull(c0354Qe2);
                        executor2.execute(new RunnableC0295Gg(c0354Qe2, 1));
                    }
                }
            }
        }
    }
}
