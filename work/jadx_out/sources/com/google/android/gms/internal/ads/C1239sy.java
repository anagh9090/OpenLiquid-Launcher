package com.google.android.gms.internal.ads;

import java.util.Objects;
import k0.AbstractC1854a;

/* renamed from: com.google.android.gms.internal.ads.sy, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1239sy extends By {

    /* renamed from: a, reason: collision with root package name */
    public final int f14177a;

    /* renamed from: b, reason: collision with root package name */
    public final int f14178b;

    /* renamed from: c, reason: collision with root package name */
    public final Gw f14179c;

    public C1239sy(int i6, int i7, Gw gw) {
        this.f14177a = i6;
        this.f14178b = i7;
        this.f14179c = gw;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1193rw
    public final boolean a() {
        return this.f14179c != Gw.f8482E;
    }

    public final int b() {
        Gw gw = Gw.f8482E;
        int i6 = this.f14178b;
        Gw gw2 = this.f14179c;
        if (gw2 == gw) {
            return i6;
        }
        if (gw2 == Gw.f8479B || gw2 == Gw.f8480C || gw2 == Gw.f8481D) {
            return i6 + 5;
        }
        throw new IllegalStateException("Unknown variant");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1239sy)) {
            return false;
        }
        C1239sy c1239sy = (C1239sy) obj;
        if (c1239sy.f14177a != this.f14177a || c1239sy.b() != b() || c1239sy.f14179c != this.f14179c) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(C1239sy.class, Integer.valueOf(this.f14177a), Integer.valueOf(this.f14178b), this.f14179c);
    }

    public final String toString() {
        StringBuilder p5 = AbstractC1854a.p("AES-CMAC Parameters (variant: ", String.valueOf(this.f14179c), ", ");
        p5.append(this.f14178b);
        p5.append("-byte tags, and ");
        return Up.p(p5, this.f14177a, "-byte key)");
    }
}
