package com.google.android.gms.internal.ads;

import java.util.Objects;

/* renamed from: com.google.android.gms.internal.ads.zy, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1547zy extends By {

    /* renamed from: a, reason: collision with root package name */
    public final int f16009a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16010b;

    /* renamed from: c, reason: collision with root package name */
    public final C1503yy f16011c;

    /* renamed from: d, reason: collision with root package name */
    public final C1459xy f16012d;

    public C1547zy(int i6, int i7, C1503yy c1503yy, C1459xy c1459xy) {
        this.f16009a = i6;
        this.f16010b = i7;
        this.f16011c = c1503yy;
        this.f16012d = c1459xy;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1193rw
    public final boolean a() {
        return this.f16011c != C1503yy.e;
    }

    public final int b() {
        C1503yy c1503yy = C1503yy.e;
        int i6 = this.f16010b;
        C1503yy c1503yy2 = this.f16011c;
        if (c1503yy2 == c1503yy) {
            return i6;
        }
        if (c1503yy2 == C1503yy.f15679b || c1503yy2 == C1503yy.f15680c || c1503yy2 == C1503yy.f15681d) {
            return i6 + 5;
        }
        throw new IllegalStateException("Unknown variant");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1547zy)) {
            return false;
        }
        C1547zy c1547zy = (C1547zy) obj;
        if (c1547zy.f16009a != this.f16009a || c1547zy.b() != b() || c1547zy.f16011c != this.f16011c || c1547zy.f16012d != this.f16012d) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(C1547zy.class, Integer.valueOf(this.f16009a), Integer.valueOf(this.f16010b), this.f16011c, this.f16012d);
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f16011c);
        String valueOf2 = String.valueOf(this.f16012d);
        StringBuilder sb = new StringBuilder("HMAC Parameters (variant: ");
        sb.append(valueOf);
        sb.append(", hashType: ");
        sb.append(valueOf2);
        sb.append(", ");
        sb.append(this.f16010b);
        sb.append("-byte tags, and ");
        return Up.p(sb, this.f16009a, "-byte key)");
    }
}
