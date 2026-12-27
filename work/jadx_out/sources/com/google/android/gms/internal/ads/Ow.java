package com.google.android.gms.internal.ads;

import java.util.Objects;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class Ow extends AbstractC1545zw {

    /* renamed from: a, reason: collision with root package name */
    public final int f9675a;

    /* renamed from: b, reason: collision with root package name */
    public final C0974mw f9676b;

    public Ow(int i6, C0974mw c0974mw) {
        this.f9675a = i6;
        this.f9676b = c0974mw;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1193rw
    public final boolean a() {
        return this.f9676b != C0974mw.f13195u;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Ow)) {
            return false;
        }
        Ow ow = (Ow) obj;
        if (ow.f9675a != this.f9675a || ow.f9676b != this.f9676b) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(Ow.class, Integer.valueOf(this.f9675a), 12, 16, this.f9676b);
    }

    public final String toString() {
        return Up.p(AbstractC1854a.p("AesGcm Parameters (variant: ", String.valueOf(this.f9676b), ", 12-byte IV, 16-byte tag, and "), this.f9675a, "-byte key)");
    }
}
