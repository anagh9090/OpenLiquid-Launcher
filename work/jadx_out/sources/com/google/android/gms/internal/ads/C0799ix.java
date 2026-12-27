package com.google.android.gms.internal.ads;

import java.util.Objects;
import k0.AbstractC1854a;

/* renamed from: com.google.android.gms.internal.ads.ix, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0799ix extends AbstractC1545zw {

    /* renamed from: a, reason: collision with root package name */
    public final C0974mw f12558a;

    public C0799ix(C0974mw c0974mw) {
        this.f12558a = c0974mw;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1193rw
    public final boolean a() {
        return this.f12558a != C0974mw.f13186G;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0799ix) || ((C0799ix) obj).f12558a != this.f12558a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(C0799ix.class, this.f12558a);
    }

    public final String toString() {
        return AbstractC1854a.o("XChaCha20Poly1305 Parameters (variant: ", this.f12558a.f13202l, ")");
    }
}
