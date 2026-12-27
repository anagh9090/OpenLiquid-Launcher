package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.ads.e6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0591e6 {

    /* renamed from: b, reason: collision with root package name */
    public static final C0591e6 f11984b = new C0591e6(new C0410a[0]);

    /* renamed from: c, reason: collision with root package name */
    public static final C0410a f11985c;

    /* renamed from: a, reason: collision with root package name */
    public final C0410a[] f11986a;

    static {
        C0410a c0410a = new C0410a(-1, new int[0], new C1337v7[0], new long[0]);
        int[] iArr = c0410a.f11281d;
        int length = iArr.length;
        int max = Math.max(0, length);
        int[] copyOf = Arrays.copyOf(iArr, max);
        Arrays.fill(copyOf, length, max, 0);
        long[] jArr = c0410a.e;
        int length2 = jArr.length;
        int max2 = Math.max(0, length2);
        long[] copyOf2 = Arrays.copyOf(jArr, max2);
        Arrays.fill(copyOf2, length2, max2, -9223372036854775807L);
        f11985c = new C0410a(0, copyOf, (C1337v7[]) Arrays.copyOf(c0410a.f11280c, 0), copyOf2);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
    }

    public C0591e6(C0410a[] c0410aArr) {
        this.f11986a = c0410aArr;
    }

    public final C0410a a(int i6) {
        if (i6 < 0) {
            return f11985c;
        }
        return this.f11986a[i6];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0591e6.class == obj.getClass()) {
            int i6 = AbstractC1230sp.f14158a;
            if (Arrays.equals(this.f11986a, ((C0591e6) obj).f11986a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f11986a) + (((int) (-9223372036854775807L)) * 961);
    }

    public final String toString() {
        return "AdPlaybackState(adsId=null, adResumePositionUs=0, adGroups=[])";
    }
}
