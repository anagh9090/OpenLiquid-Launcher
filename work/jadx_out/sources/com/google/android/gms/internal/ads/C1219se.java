package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.ads.se, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1219se {

    /* renamed from: a, reason: collision with root package name */
    public final int f14104a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14105b;

    /* renamed from: c, reason: collision with root package name */
    public final int f14106c;

    /* renamed from: d, reason: collision with root package name */
    public final A0[] f14107d;
    public int e;

    static {
        Integer.toString(0, 36);
        Integer.toString(1, 36);
    }

    public C1219se(String str, A0... a0Arr) {
        boolean z5;
        int length = a0Arr.length;
        int i6 = 1;
        if (length > 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.M(z5);
        this.f14105b = str;
        this.f14107d = a0Arr;
        this.f14104a = length;
        int b2 = AbstractC0734ha.b(a0Arr[0].f7130m);
        this.f14106c = b2 == -1 ? AbstractC0734ha.b(a0Arr[0].f7129l) : b2;
        String str2 = a0Arr[0].f7123d;
        str2 = (str2 == null || str2.equals("und")) ? "" : str2;
        int i7 = a0Arr[0].f7124f | 16384;
        while (true) {
            A0[] a0Arr2 = this.f14107d;
            if (i6 < a0Arr2.length) {
                String str3 = a0Arr2[i6].f7123d;
                if (!str2.equals((str3 == null || str3.equals("und")) ? "" : str3)) {
                    A0[] a0Arr3 = this.f14107d;
                    a("languages", a0Arr3[0].f7123d, a0Arr3[i6].f7123d, i6);
                    return;
                } else {
                    A0[] a0Arr4 = this.f14107d;
                    if (i7 != (a0Arr4[i6].f7124f | 16384)) {
                        a("role flags", Integer.toBinaryString(a0Arr4[0].f7124f), Integer.toBinaryString(this.f14107d[i6].f7124f), i6);
                        return;
                    }
                    i6++;
                }
            } else {
                return;
            }
        }
    }

    public static void a(String str, String str2, String str3, int i6) {
        AbstractC0821jb.s("", new IllegalStateException("Different " + str + " combined in one TrackGroup: '" + str2 + "' (track 0) and '" + str3 + "' (track " + i6 + ")"));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1219se.class == obj.getClass()) {
            C1219se c1219se = (C1219se) obj;
            if (this.f14105b.equals(c1219se.f14105b) && Arrays.equals(this.f14107d, c1219se.f14107d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6 = this.e;
        if (i6 == 0) {
            int hashCode = Arrays.hashCode(this.f14107d) + ((this.f14105b.hashCode() + 527) * 31);
            this.e = hashCode;
            return hashCode;
        }
        return i6;
    }
}
