package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: classes.dex */
public final class Hw extends AbstractC1545zw {

    /* renamed from: a, reason: collision with root package name */
    public final int f8669a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8670b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8671c;

    /* renamed from: d, reason: collision with root package name */
    public final int f8672d;
    public final C0974mw e;

    /* renamed from: f, reason: collision with root package name */
    public final Gw f8673f;

    public Hw(int i6, int i7, int i8, int i9, C0974mw c0974mw, Gw gw) {
        this.f8669a = i6;
        this.f8670b = i7;
        this.f8671c = i8;
        this.f8672d = i9;
        this.e = c0974mw;
        this.f8673f = gw;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1193rw
    public final boolean a() {
        return this.e != C0974mw.f13192r;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Hw)) {
            return false;
        }
        Hw hw = (Hw) obj;
        if (hw.f8669a != this.f8669a || hw.f8670b != this.f8670b || hw.f8671c != this.f8671c || hw.f8672d != this.f8672d || hw.e != this.e || hw.f8673f != this.f8673f) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(Hw.class, Integer.valueOf(this.f8669a), Integer.valueOf(this.f8670b), Integer.valueOf(this.f8671c), Integer.valueOf(this.f8672d), this.e, this.f8673f);
    }

    public final String toString() {
        String valueOf = String.valueOf(this.e);
        String valueOf2 = String.valueOf(this.f8673f);
        StringBuilder sb = new StringBuilder("AesCtrHmacAead Parameters (variant: ");
        sb.append(valueOf);
        sb.append(", hashType: ");
        sb.append(valueOf2);
        sb.append(", ");
        sb.append(this.f8671c);
        sb.append("-byte IV, and ");
        sb.append(this.f8672d);
        sb.append("-byte tags, and ");
        sb.append(this.f8669a);
        sb.append("-byte AES key, and ");
        return Up.p(sb, this.f8670b, "-byte HMAC key)");
    }
}
