package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class H1 {

    /* renamed from: a, reason: collision with root package name */
    public final E1 f8504a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8505b;

    /* renamed from: c, reason: collision with root package name */
    public final long[] f8506c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f8507d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final long[] f8508f;
    public final int[] g;

    /* renamed from: h, reason: collision with root package name */
    public final long f8509h;

    public H1(E1 e12, long[] jArr, int[] iArr, int i6, long[] jArr2, int[] iArr2, long j6) {
        boolean z5;
        boolean z6;
        int length = iArr.length;
        int length2 = jArr2.length;
        if (length == length2) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.M(z5);
        int length3 = jArr.length;
        if (length3 == length2) {
            z6 = true;
        } else {
            z6 = false;
        }
        K.M(z6);
        int length4 = iArr2.length;
        K.M(length4 == length2);
        this.f8504a = e12;
        this.f8506c = jArr;
        this.f8507d = iArr;
        this.e = i6;
        this.f8508f = jArr2;
        this.g = iArr2;
        this.f8509h = j6;
        this.f8505b = length3;
        if (length4 > 0) {
            int i7 = length4 - 1;
            iArr2[i7] = iArr2[i7] | 536870912;
        }
    }

    public final int a(long j6) {
        int i6;
        int i7 = AbstractC1230sp.f14158a;
        long[] jArr = this.f8508f;
        int binarySearch = Arrays.binarySearch(jArr, j6);
        if (binarySearch < 0) {
            i6 = ~binarySearch;
        } else {
            while (true) {
                int i8 = binarySearch + 1;
                if (i8 >= jArr.length || jArr[i8] != j6) {
                    break;
                }
                binarySearch = i8;
            }
            i6 = binarySearch;
        }
        while (i6 < jArr.length) {
            if ((this.g[i6] & 1) != 0) {
                return i6;
            }
            i6++;
        }
        return -1;
    }
}
