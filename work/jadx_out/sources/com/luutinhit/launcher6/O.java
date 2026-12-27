package com.luutinhit.launcher6;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class O {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f17190a;

    /* renamed from: b, reason: collision with root package name */
    public final K f17191b;

    /* renamed from: c, reason: collision with root package name */
    public final Rect f17192c = new Rect();

    /* renamed from: d, reason: collision with root package name */
    public final int[] f17193d;
    public final int[] e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f17194f;
    public final int[] g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f17195h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f17196i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f17197j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f17198k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f17199l;

    /* renamed from: m, reason: collision with root package name */
    public final N f17200m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ CellLayout f17201n;

    public O(CellLayout cellLayout, ArrayList arrayList, K k5) {
        this.f17201n = cellLayout;
        int i6 = cellLayout.f16658q;
        this.f17193d = new int[i6];
        this.e = new int[i6];
        int i7 = cellLayout.f16657p;
        this.f17194f = new int[i7];
        this.g = new int[i7];
        this.f17200m = new N(this);
        this.f17190a = (ArrayList) arrayList.clone();
        this.f17191b = k5;
        c();
    }

    public final void a(int[] iArr, int i6) {
        ArrayList arrayList = this.f17190a;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            I i8 = (I) this.f17191b.f17077a.get(arrayList.get(i7));
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 == 3) {
                            int i9 = i8.f17050b + i8.f17052d;
                            for (int i10 = i8.f17049a; i10 < i8.f17049a + i8.f17051c; i10++) {
                                if (i9 > iArr[i10]) {
                                    iArr[i10] = i9;
                                }
                            }
                        }
                    } else {
                        int i11 = i8.f17049a + i8.f17051c;
                        for (int i12 = i8.f17050b; i12 < i8.f17050b + i8.f17052d; i12++) {
                            if (i11 > iArr[i12]) {
                                iArr[i12] = i11;
                            }
                        }
                    }
                } else {
                    int i13 = i8.f17050b;
                    for (int i14 = i8.f17049a; i14 < i8.f17049a + i8.f17051c; i14++) {
                        int i15 = iArr[i14];
                        if (i13 < i15 || i15 < 0) {
                            iArr[i14] = i13;
                        }
                    }
                }
            } else {
                int i16 = i8.f17049a;
                for (int i17 = i8.f17050b; i17 < i8.f17050b + i8.f17052d; i17++) {
                    int i18 = iArr[i17];
                    if (i16 < i18 || i18 < 0) {
                        iArr[i17] = i16;
                    }
                }
            }
        }
    }

    public final Rect b() {
        boolean z5 = this.f17199l;
        Rect rect = this.f17192c;
        if (z5) {
            ArrayList arrayList = this.f17190a;
            int size = arrayList.size();
            boolean z6 = true;
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                I i7 = (I) this.f17191b.f17077a.get((View) obj);
                if (z6) {
                    int i8 = i7.f17049a;
                    int i9 = i7.f17050b;
                    rect.set(i8, i9, i7.f17051c + i8, i7.f17052d + i9);
                    z6 = false;
                } else {
                    int i10 = i7.f17049a;
                    int i11 = i7.f17050b;
                    rect.union(i10, i11, i7.f17051c + i10, i7.f17052d + i11);
                }
            }
        }
        return rect;
    }

    public final void c() {
        CellLayout cellLayout;
        int i6 = 0;
        while (true) {
            cellLayout = this.f17201n;
            if (i6 >= cellLayout.f16657p) {
                break;
            }
            this.f17194f[i6] = -1;
            this.g[i6] = -1;
            i6++;
        }
        for (int i7 = 0; i7 < cellLayout.f16658q; i7++) {
            this.f17193d[i7] = -1;
            this.e[i7] = -1;
        }
        this.f17195h = true;
        this.f17196i = true;
        this.f17198k = true;
        this.f17197j = true;
        this.f17199l = true;
    }
}
