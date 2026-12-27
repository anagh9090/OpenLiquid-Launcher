package com.google.android.gms.ads.internal.util;

import java.util.Arrays;

/* renamed from: com.google.android.gms.ads.internal.util.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0246o {

    /* renamed from: a, reason: collision with root package name */
    public final String f7051a;

    /* renamed from: b, reason: collision with root package name */
    public final double f7052b;

    /* renamed from: c, reason: collision with root package name */
    public final double f7053c;

    /* renamed from: d, reason: collision with root package name */
    public final double f7054d;
    public final int e;

    public C0246o(String str, double d6, double d7, double d8, int i6) {
        this.f7051a = str;
        this.f7053c = d6;
        this.f7052b = d7;
        this.f7054d = d8;
        this.e = i6;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0246o)) {
            return false;
        }
        C0246o c0246o = (C0246o) obj;
        if (!W1.w.g(this.f7051a, c0246o.f7051a) || this.f7052b != c0246o.f7052b || this.f7053c != c0246o.f7053c || this.e != c0246o.e || Double.compare(this.f7054d, c0246o.f7054d) != 0) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f7051a, Double.valueOf(this.f7052b), Double.valueOf(this.f7053c), Double.valueOf(this.f7054d), Integer.valueOf(this.e)});
    }

    public final String toString() {
        m2.h hVar = new m2.h(this);
        hVar.b(this.f7051a, "name");
        hVar.b(Double.valueOf(this.f7053c), "minBound");
        hVar.b(Double.valueOf(this.f7052b), "maxBound");
        hVar.b(Double.valueOf(this.f7054d), "percent");
        hVar.b(Integer.valueOf(this.e), "count");
        return hVar.toString();
    }
}
