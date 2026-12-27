package com.google.android.gms.internal.ads;

import java.util.Objects;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class Sw extends AbstractC1545zw {

    /* renamed from: a, reason: collision with root package name */
    public final int f10254a;

    /* renamed from: b, reason: collision with root package name */
    public final Gw f10255b;

    public Sw(int i6, Gw gw) {
        this.f10254a = i6;
        this.f10255b = gw;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1193rw
    public final boolean a() {
        return this.f10255b != Gw.f8493w;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Sw)) {
            return false;
        }
        Sw sw = (Sw) obj;
        if (sw.f10254a != this.f10254a || sw.f10255b != this.f10255b) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(Sw.class, Integer.valueOf(this.f10254a), this.f10255b);
    }

    public final String toString() {
        return Up.p(AbstractC1854a.p("AesGcmSiv Parameters (variant: ", String.valueOf(this.f10255b), ", "), this.f10254a, "-byte key)");
    }
}
