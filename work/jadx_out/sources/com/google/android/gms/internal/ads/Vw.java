package com.google.android.gms.internal.ads;

import java.util.Objects;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class Vw extends AbstractC1545zw {

    /* renamed from: a, reason: collision with root package name */
    public final C0974mw f10745a;

    public Vw(C0974mw c0974mw) {
        this.f10745a = c0974mw;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1193rw
    public final boolean a() {
        return this.f10745a != C0974mw.f13198x;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Vw) || ((Vw) obj).f10745a != this.f10745a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(Vw.class, this.f10745a);
    }

    public final String toString() {
        return AbstractC1854a.o("ChaCha20Poly1305 Parameters (variant: ", this.f10745a.f13202l, ")");
    }
}
