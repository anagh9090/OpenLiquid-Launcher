package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.ads.iD, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0774iD {

    /* renamed from: a, reason: collision with root package name */
    public final long f12466a;

    /* renamed from: b, reason: collision with root package name */
    public final float f12467b;

    /* renamed from: c, reason: collision with root package name */
    public final long f12468c;

    public /* synthetic */ C0774iD(C0730hD c0730hD) {
        this.f12466a = c0730hD.f12354a;
        this.f12467b = c0730hD.f12355b;
        this.f12468c = c0730hD.f12356c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0774iD)) {
            return false;
        }
        C0774iD c0774iD = (C0774iD) obj;
        if (this.f12466a == c0774iD.f12466a && this.f12467b == c0774iD.f12467b && this.f12468c == c0774iD.f12468c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f12466a), Float.valueOf(this.f12467b), Long.valueOf(this.f12468c)});
    }
}
