package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class XF implements InterfaceC0951mG {

    /* renamed from: a, reason: collision with root package name */
    public final C1219se f10928a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10929b;

    /* renamed from: c, reason: collision with root package name */
    public final int[] f10930c;

    /* renamed from: d, reason: collision with root package name */
    public final A0[] f10931d;
    public int e;

    public XF(C1219se c1219se, int[] iArr) {
        boolean z5;
        A0[] a0Arr;
        int length = iArr.length;
        if (length > 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.W(z5);
        c1219se.getClass();
        this.f10928a = c1219se;
        this.f10929b = length;
        this.f10931d = new A0[length];
        int i6 = 0;
        while (true) {
            int length2 = iArr.length;
            a0Arr = c1219se.f14107d;
            if (i6 >= length2) {
                break;
            }
            this.f10931d[i6] = a0Arr[iArr[i6]];
            i6++;
        }
        Arrays.sort(this.f10931d, new B2(5));
        this.f10930c = new int[this.f10929b];
        for (int i7 = 0; i7 < this.f10929b; i7++) {
            int[] iArr2 = this.f10930c;
            A0 a02 = this.f10931d[i7];
            int i8 = 0;
            while (true) {
                if (i8 < a0Arr.length) {
                    if (a02 == a0Arr[i8]) {
                        break;
                    } else {
                        i8++;
                    }
                } else {
                    i8 = -1;
                    break;
                }
            }
            iArr2[i7] = i8;
        }
    }

    public static void d(ArrayList arrayList, long[] jArr) {
        long j6 = 0;
        for (int i6 = 0; i6 < 2; i6++) {
            j6 += jArr[i6];
        }
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            C1060ou c1060ou = (C1060ou) arrayList.get(i7);
            if (c1060ou != null) {
                c1060ou.a(new WF(j6, jArr[i7]));
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0951mG
    public final C1219se a() {
        return this.f10928a;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0951mG
    public final int b(int i6) {
        return this.f10930c[i6];
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0951mG
    public final A0 c(int i6) {
        return this.f10931d[i6];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            XF xf = (XF) obj;
            if (this.f10928a.equals(xf.f10928a) && Arrays.equals(this.f10930c, xf.f10930c)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0951mG
    public final int f() {
        return this.f10930c.length;
    }

    public final int hashCode() {
        int i6 = this.e;
        if (i6 == 0) {
            int hashCode = Arrays.hashCode(this.f10930c) + (System.identityHashCode(this.f10928a) * 31);
            this.e = hashCode;
            return hashCode;
        }
        return i6;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0951mG
    public final int v(int i6) {
        for (int i7 = 0; i7 < this.f10929b; i7++) {
            if (this.f10930c[i7] == i6) {
                return i7;
            }
        }
        return -1;
    }
}
