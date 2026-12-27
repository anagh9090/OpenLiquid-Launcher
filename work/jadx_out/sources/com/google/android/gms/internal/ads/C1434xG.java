package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;

/* renamed from: com.google.android.gms.internal.ads.xG, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1434xG {
    public static final B2 g = new B2(13);

    /* renamed from: h, reason: collision with root package name */
    public static final B2 f15297h = new B2(14);

    /* renamed from: d, reason: collision with root package name */
    public int f15301d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f15302f;

    /* renamed from: b, reason: collision with root package name */
    public final C1390wG[] f15299b = new C1390wG[5];

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f15298a = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public int f15300c = -1;

    public final float a() {
        int i6 = this.f15300c;
        ArrayList arrayList = this.f15298a;
        if (i6 != 0) {
            Collections.sort(arrayList, f15297h);
            this.f15300c = 0;
        }
        float f6 = this.e;
        int i7 = 0;
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            float f7 = 0.5f * f6;
            C1390wG c1390wG = (C1390wG) arrayList.get(i8);
            i7 += c1390wG.f15149b;
            if (i7 >= f7) {
                return c1390wG.f15150c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((C1390wG) arrayList.get(arrayList.size() - 1)).f15150c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int i6, float f6) {
        C1390wG c1390wG;
        int i7 = this.f15300c;
        ArrayList arrayList = this.f15298a;
        if (i7 != 1) {
            Collections.sort(arrayList, g);
            this.f15300c = 1;
        }
        int i8 = this.f15302f;
        C1390wG[] c1390wGArr = this.f15299b;
        if (i8 > 0) {
            int i9 = i8 - 1;
            this.f15302f = i9;
            c1390wG = c1390wGArr[i9];
        } else {
            c1390wG = new Object();
        }
        int i10 = this.f15301d;
        this.f15301d = i10 + 1;
        c1390wG.f15148a = i10;
        c1390wG.f15149b = i6;
        c1390wG.f15150c = f6;
        arrayList.add(c1390wG);
        this.e += i6;
        while (true) {
            int i11 = this.e;
            if (i11 > 2000) {
                int i12 = i11 - 2000;
                C1390wG c1390wG2 = (C1390wG) arrayList.get(0);
                int i13 = c1390wG2.f15149b;
                if (i13 <= i12) {
                    this.e -= i13;
                    arrayList.remove(0);
                    int i14 = this.f15302f;
                    if (i14 < 5) {
                        this.f15302f = i14 + 1;
                        c1390wGArr[i14] = c1390wG2;
                    }
                } else {
                    c1390wG2.f15149b = i13 - i12;
                    this.e -= i12;
                }
            } else {
                return;
            }
        }
    }
}
