package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.ads.kc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0866kc {

    /* renamed from: a, reason: collision with root package name */
    public final Object f12791a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12792b;

    /* renamed from: c, reason: collision with root package name */
    public final C1337v7 f12793c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f12794d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final long f12795f;
    public final long g;

    /* renamed from: h, reason: collision with root package name */
    public final int f12796h;

    /* renamed from: i, reason: collision with root package name */
    public final int f12797i;

    static {
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
    }

    public C0866kc(Object obj, int i6, C1337v7 c1337v7, Object obj2, int i7, long j6, long j7, int i8, int i9) {
        this.f12791a = obj;
        this.f12792b = i6;
        this.f12793c = c1337v7;
        this.f12794d = obj2;
        this.e = i7;
        this.f12795f = j6;
        this.g = j7;
        this.f12796h = i8;
        this.f12797i = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0866kc.class == obj.getClass()) {
            C0866kc c0866kc = (C0866kc) obj;
            if (this.f12792b == c0866kc.f12792b && this.e == c0866kc.e && this.f12795f == c0866kc.f12795f && this.g == c0866kc.g && this.f12796h == c0866kc.f12796h && this.f12797i == c0866kc.f12797i && Ct.u(this.f12793c, c0866kc.f12793c) && Ct.u(this.f12791a, c0866kc.f12791a) && Ct.u(this.f12794d, c0866kc.f12794d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f12791a, Integer.valueOf(this.f12792b), this.f12793c, this.f12794d, Integer.valueOf(this.e), Long.valueOf(this.f12795f), Long.valueOf(this.g), Integer.valueOf(this.f12796h), Integer.valueOf(this.f12797i)});
    }
}
