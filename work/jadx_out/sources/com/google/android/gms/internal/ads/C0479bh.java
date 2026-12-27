package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.google.android.gms.internal.ads.bh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0479bh implements D1.j {

    /* renamed from: k, reason: collision with root package name */
    public final Sh f11484k;

    /* renamed from: l, reason: collision with root package name */
    public final AtomicBoolean f11485l = new AtomicBoolean(false);

    /* renamed from: m, reason: collision with root package name */
    public final AtomicBoolean f11486m = new AtomicBoolean(false);

    public C0479bh(Sh sh) {
        this.f11484k = sh;
    }

    @Override // D1.j
    public final void O() {
        AtomicBoolean atomicBoolean = this.f11486m;
        if (!atomicBoolean.get()) {
            atomicBoolean.set(true);
            this.f11484k.g1(new Rh(0));
        }
    }

    @Override // D1.j
    public final void U2(int i6) {
        this.f11485l.set(true);
        AtomicBoolean atomicBoolean = this.f11486m;
        if (!atomicBoolean.get()) {
            atomicBoolean.set(true);
            this.f11484k.g1(new Rh(0));
        }
    }

    @Override // D1.j
    public final void d3() {
    }

    @Override // D1.j
    public final void f0() {
        this.f11484k.g1(new Rh(2));
    }

    @Override // D1.j
    public final void v2() {
    }

    @Override // D1.j
    public final void w3() {
    }
}
