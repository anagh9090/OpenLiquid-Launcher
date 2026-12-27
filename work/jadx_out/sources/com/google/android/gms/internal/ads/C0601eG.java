package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.eG, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0601eG extends C1220sf {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f12005t = 0;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f12006k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f12007l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f12008m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f12009n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f12010o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f12011p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f12012q;

    /* renamed from: r, reason: collision with root package name */
    public final SparseArray f12013r;

    /* renamed from: s, reason: collision with root package name */
    public final SparseBooleanArray f12014s;

    static {
        new C0601eG(new C0558dG());
        Integer.toString(1000, 36);
        Integer.toString(1001, 36);
        Integer.toString(1002, 36);
        Integer.toString(1003, 36);
        Integer.toString(1004, 36);
        Integer.toString(1005, 36);
        Integer.toString(1006, 36);
        Integer.toString(1007, 36);
        Integer.toString(1008, 36);
        Integer.toString(1009, 36);
        Integer.toString(1010, 36);
        Integer.toString(1011, 36);
        Integer.toString(1012, 36);
        Integer.toString(1013, 36);
        Integer.toString(1014, 36);
        Integer.toString(1015, 36);
        Integer.toString(1016, 36);
        Integer.toString(1017, 36);
        Integer.toString(1018, 36);
    }

    public C0601eG(C0558dG c0558dG) {
        super(c0558dG);
        this.f12006k = c0558dG.f11828k;
        this.f12007l = c0558dG.f11829l;
        this.f12008m = c0558dG.f11830m;
        this.f12009n = c0558dG.f11831n;
        this.f12010o = c0558dG.f11832o;
        this.f12011p = c0558dG.f11833p;
        this.f12012q = c0558dG.f11834q;
        this.f12013r = c0558dG.f11835r;
        this.f12014s = c0558dG.f11836s;
    }

    @Override // com.google.android.gms.internal.ads.C1220sf
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C0601eG.class == obj.getClass()) {
                C0601eG c0601eG = (C0601eG) obj;
                if (super.equals(c0601eG) && this.f12006k == c0601eG.f12006k && this.f12007l == c0601eG.f12007l && this.f12008m == c0601eG.f12008m && this.f12009n == c0601eG.f12009n && this.f12010o == c0601eG.f12010o && this.f12011p == c0601eG.f12011p && this.f12012q == c0601eG.f12012q) {
                    SparseBooleanArray sparseBooleanArray = this.f12014s;
                    int size = sparseBooleanArray.size();
                    SparseBooleanArray sparseBooleanArray2 = c0601eG.f12014s;
                    if (sparseBooleanArray2.size() == size) {
                        int i6 = 0;
                        while (true) {
                            if (i6 < size) {
                                if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i6)) < 0) {
                                    break;
                                }
                                i6++;
                            } else {
                                SparseArray sparseArray = this.f12013r;
                                int size2 = sparseArray.size();
                                SparseArray sparseArray2 = c0601eG.f12013r;
                                if (sparseArray2.size() == size2) {
                                    for (int i7 = 0; i7 < size2; i7++) {
                                        int indexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i7));
                                        if (indexOfKey >= 0) {
                                            Map map = (Map) sparseArray.valueAt(i7);
                                            Map map2 = (Map) sparseArray2.valueAt(indexOfKey);
                                            if (map2.size() == map.size()) {
                                                for (Map.Entry entry : map.entrySet()) {
                                                    VF vf = (VF) entry.getKey();
                                                    if (map2.containsKey(vf) && AbstractC1230sp.c(entry.getValue(), map2.get(vf))) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.C1220sf
    public final int hashCode() {
        return (((((((((((((((super.hashCode() + 31) * 31) + (this.f12006k ? 1 : 0)) * 961) + (this.f12007l ? 1 : 0)) * 961) + (this.f12008m ? 1 : 0)) * 28629151) + (this.f12009n ? 1 : 0)) * 31) + (this.f12010o ? 1 : 0)) * 31) + (this.f12011p ? 1 : 0)) * 961) + (this.f12012q ? 1 : 0)) * 31;
    }
}
