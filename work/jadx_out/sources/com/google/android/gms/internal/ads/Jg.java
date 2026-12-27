package com.google.android.gms.internal.ads;

import B1.InterfaceC0045u0;
import android.view.View;
import android.widget.FrameLayout;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class Jg extends AbstractC1397wg {

    /* renamed from: j, reason: collision with root package name */
    public final W8 f8910j;

    /* renamed from: k, reason: collision with root package name */
    public final RunnableC1022o f8911k;

    /* renamed from: l, reason: collision with root package name */
    public final Executor f8912l;

    public Jg(Q0.j jVar, W8 w8, RunnableC1022o runnableC1022o, Executor executor) {
        super(jVar);
        this.f8910j = w8;
        this.f8911k = runnableC1022o;
        this.f8912l = executor;
    }

    @Override // com.google.android.gms.internal.ads.Sg
    public final void a() {
        this.f8912l.execute(new Rv(21, this, new G4(20, new AtomicReference(this.f8911k))));
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1397wg
    public final int b() {
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1397wg
    public final int c() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1397wg
    public final View d() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1397wg
    public final InterfaceC0045u0 e() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1397wg
    public final Aq f() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1397wg
    public final Aq g() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1397wg
    public final void h() {
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1397wg
    public final void i(FrameLayout frameLayout, B1.Y0 y02) {
    }
}
