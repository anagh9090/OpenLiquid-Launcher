package com.google.android.gms.internal.ads;

import java.util.Objects;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class Lw extends AbstractC1545zw {

    /* renamed from: a, reason: collision with root package name */
    public final int f9262a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9263b;

    /* renamed from: c, reason: collision with root package name */
    public final Gw f9264c;

    public Lw(int i6, int i7, Gw gw) {
        this.f9262a = i6;
        this.f9263b = i7;
        this.f9264c = gw;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1193rw
    public final boolean a() {
        return this.f9264c != Gw.f8490t;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Lw)) {
            return false;
        }
        Lw lw = (Lw) obj;
        if (lw.f9262a != this.f9262a || lw.f9263b != this.f9263b || lw.f9264c != this.f9264c) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(Lw.class, Integer.valueOf(this.f9262a), Integer.valueOf(this.f9263b), 16, this.f9264c);
    }

    public final String toString() {
        StringBuilder p5 = AbstractC1854a.p("AesEax Parameters (variant: ", String.valueOf(this.f9264c), ", ");
        p5.append(this.f9263b);
        p5.append("-byte IV, 16-byte tag, and ");
        return Up.p(p5, this.f9262a, "-byte key)");
    }
}
