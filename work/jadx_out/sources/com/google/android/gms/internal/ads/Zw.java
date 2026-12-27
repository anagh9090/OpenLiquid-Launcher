package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: classes.dex */
public final class Zw extends AbstractC1545zw {

    /* renamed from: a, reason: collision with root package name */
    public final String f11272a;

    /* renamed from: b, reason: collision with root package name */
    public final Gw f11273b;

    public Zw(String str, Gw gw) {
        this.f11272a = str;
        this.f11273b = gw;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1193rw
    public final boolean a() {
        return this.f11273b != Gw.f8495y;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Zw)) {
            return false;
        }
        Zw zw = (Zw) obj;
        if (!zw.f11272a.equals(this.f11272a) || !zw.f11273b.equals(this.f11273b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(Zw.class, this.f11272a, this.f11273b);
    }

    public final String toString() {
        return "LegacyKmsAead Parameters (keyUri: " + this.f11272a + ", variant: " + this.f11273b.f8498l + ")";
    }
}
