package com.google.android.gms.internal.ads;

import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class Gt extends Dt {

    /* renamed from: k, reason: collision with root package name */
    public final Object f8474k;

    public Gt(Object obj) {
        this.f8474k = obj;
    }

    @Override // com.google.android.gms.internal.ads.Dt
    public final Dt a(InterfaceC1542zt interfaceC1542zt) {
        Object a6 = interfaceC1542zt.a(this.f8474k);
        Ct.K(a6, "the Function passed to Optional.transform() must not return null.");
        return new Gt(a6);
    }

    @Override // com.google.android.gms.internal.ads.Dt
    public final Object b() {
        return this.f8474k;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Gt) {
            return this.f8474k.equals(((Gt) obj).f8474k);
        }
        return false;
    }

    public final int hashCode() {
        return this.f8474k.hashCode() + 1502476572;
    }

    public final String toString() {
        return AbstractC1854a.o("Optional.of(", this.f8474k.toString(), ")");
    }
}
