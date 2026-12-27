package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import k0.AbstractC1854a;

/* renamed from: com.google.android.gms.internal.ads.fw, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableFutureC0668fw extends Mv implements RunnableFuture {

    /* renamed from: r, reason: collision with root package name */
    public volatile Vv f12197r;

    public RunnableFutureC0668fw(Callable callable) {
        this.f12197r = new C0624ew(this, callable);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1368vv
    public final String d() {
        Vv vv = this.f12197r;
        if (vv != null) {
            return AbstractC1854a.o("task=[", vv.toString(), "]");
        }
        return super.d();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1368vv
    public final void e() {
        Vv vv;
        if (m() && (vv = this.f12197r) != null) {
            vv.g();
        }
        this.f12197r = null;
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        Vv vv = this.f12197r;
        if (vv != null) {
            vv.run();
        }
        this.f12197r = null;
    }
}
