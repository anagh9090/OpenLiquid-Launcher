package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.ads.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0410a {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f11277f = 0;

    /* renamed from: a, reason: collision with root package name */
    public final int f11278a;

    /* renamed from: b, reason: collision with root package name */
    public final Uri[] f11279b;

    /* renamed from: c, reason: collision with root package name */
    public final C1337v7[] f11280c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f11281d;
    public final long[] e;

    static {
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
        Integer.toString(7, 36);
        Integer.toString(8, 36);
    }

    public C0410a(int i6, int[] iArr, C1337v7[] c1337v7Arr, long[] jArr) {
        boolean z5;
        Uri uri;
        int length = iArr.length;
        int length2 = c1337v7Arr.length;
        int i7 = 0;
        if (length == length2) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.M(z5);
        this.f11278a = i6;
        this.f11281d = iArr;
        this.f11280c = c1337v7Arr;
        this.e = jArr;
        this.f11279b = new Uri[length2];
        while (true) {
            Uri[] uriArr = this.f11279b;
            if (i7 < uriArr.length) {
                C1337v7 c1337v7 = c1337v7Arr[i7];
                if (c1337v7 == null) {
                    uri = null;
                } else {
                    C1072p5 c1072p5 = c1337v7.f14941b;
                    c1072p5.getClass();
                    uri = c1072p5.f13510a;
                }
                uriArr[i7] = uri;
                i7++;
            } else {
                return;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0410a.class == obj.getClass()) {
            C0410a c0410a = (C0410a) obj;
            if (this.f11278a == c0410a.f11278a && Arrays.equals(this.f11280c, c0410a.f11280c) && Arrays.equals(this.f11281d, c0410a.f11281d) && Arrays.equals(this.e, c0410a.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.e) + ((Arrays.hashCode(this.f11281d) + ((Arrays.hashCode(this.f11280c) + (((this.f11278a * 31) - 1) * 961)) * 31)) * 31)) * 961;
    }
}
