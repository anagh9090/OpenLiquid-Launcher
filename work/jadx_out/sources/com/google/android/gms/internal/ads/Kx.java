package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: classes.dex */
public final class Kx extends AbstractC1193rw {

    /* renamed from: a, reason: collision with root package name */
    public final C0800iy f9128a;

    public Kx(C0800iy c0800iy) {
        this.f9128a = c0800iy;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1193rw
    public final boolean a() {
        if (this.f9128a.f12560b.A() != Uz.RAW) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Kx)) {
            return false;
        }
        C0800iy c0800iy = ((Kx) obj).f9128a;
        C0800iy c0800iy2 = this.f9128a;
        if (c0800iy2.f12560b.A().equals(c0800iy.f12560b.A())) {
            String C2 = c0800iy2.f12560b.C();
            Bz bz = c0800iy.f12560b;
            if (C2.equals(bz.C()) && c0800iy2.f12560b.B().equals(bz.B())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        C0800iy c0800iy = this.f9128a;
        return Objects.hash(c0800iy.f12560b, c0800iy.f12559a);
    }

    public final String toString() {
        String str;
        C0800iy c0800iy = this.f9128a;
        String C2 = c0800iy.f12560b.C();
        int ordinal = c0800iy.f12560b.A().ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (ordinal != 4) {
                        str = "UNKNOWN";
                    } else {
                        str = "CRUNCHY";
                    }
                } else {
                    str = "RAW";
                }
            } else {
                str = "LEGACY";
            }
        } else {
            str = "TINK";
        }
        return "(typeUrl=" + C2 + ", outputPrefixType=" + str + ")";
    }
}
