package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.ads.Af, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0252Af {

    /* renamed from: a, reason: collision with root package name */
    public final int f7181a;

    /* renamed from: b, reason: collision with root package name */
    public final C1219se f7182b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f7183c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f7184d;
    public final boolean[] e;

    static {
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
    }

    public C0252Af(C1219se c1219se, boolean z5, int[] iArr, boolean[] zArr) {
        boolean z6;
        int i6 = c1219se.f14104a;
        this.f7181a = i6;
        if (i6 == iArr.length && i6 == zArr.length) {
            z6 = true;
        } else {
            z6 = false;
        }
        K.M(z6);
        this.f7182b = c1219se;
        this.f7183c = z5 && i6 > 1;
        this.f7184d = (int[]) iArr.clone();
        this.e = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0252Af.class == obj.getClass()) {
            C0252Af c0252Af = (C0252Af) obj;
            if (this.f7183c == c0252Af.f7183c && this.f7182b.equals(c0252Af.f7182b) && Arrays.equals(this.f7184d, c0252Af.f7184d) && Arrays.equals(this.e, c0252Af.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((Arrays.hashCode(this.f7184d) + (((this.f7182b.hashCode() * 31) + (this.f7183c ? 1 : 0)) * 31)) * 31);
    }
}
