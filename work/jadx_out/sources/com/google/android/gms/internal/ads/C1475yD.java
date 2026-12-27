package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.yD, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1475yD extends AbstractC0519ce {

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f15523k = 0;

    /* renamed from: b, reason: collision with root package name */
    public final int f15524b;

    /* renamed from: c, reason: collision with root package name */
    public final RF f15525c;

    /* renamed from: d, reason: collision with root package name */
    public final int f15526d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f15527f;
    public final int[] g;

    /* renamed from: h, reason: collision with root package name */
    public final AbstractC0519ce[] f15528h;

    /* renamed from: i, reason: collision with root package name */
    public final Object[] f15529i;

    /* renamed from: j, reason: collision with root package name */
    public final HashMap f15530j;

    public C1475yD(AbstractC0519ce[] abstractC0519ceArr, Object[] objArr, RF rf) {
        this.f15525c = rf;
        this.f15524b = rf.f9976b.length;
        this.f15528h = abstractC0519ceArr;
        int length = abstractC0519ceArr.length;
        this.f15527f = new int[length];
        this.g = new int[length];
        this.f15529i = objArr;
        this.f15530j = new HashMap();
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i6 < abstractC0519ceArr.length) {
            AbstractC0519ce abstractC0519ce = abstractC0519ceArr[i6];
            this.f15528h[i9] = abstractC0519ce;
            this.g[i9] = i7;
            this.f15527f[i9] = i8;
            i7 += abstractC0519ce.c();
            i8 += this.f15528h[i9].b();
            this.f15530j.put(objArr[i9], Integer.valueOf(i9));
            i6++;
            i9++;
        }
        this.f15526d = i7;
        this.e = i8;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0519ce
    public final int a(Object obj) {
        int intValue;
        int a6;
        if (obj instanceof Pair) {
            Pair pair = (Pair) obj;
            Object obj2 = pair.first;
            Object obj3 = pair.second;
            Integer num = (Integer) this.f15530j.get(obj2);
            if (num == null) {
                intValue = -1;
            } else {
                intValue = num.intValue();
            }
            if (intValue != -1 && (a6 = this.f15528h[intValue].a(obj3)) != -1) {
                return this.f15527f[intValue] + a6;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0519ce
    public final int b() {
        return this.e;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0519ce
    public final int c() {
        return this.f15526d;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0519ce
    public final C0292Gd d(int i6, C0292Gd c0292Gd, boolean z5) {
        int[] iArr = this.f15527f;
        int k5 = AbstractC1230sp.k(iArr, i6 + 1, false, false);
        int i7 = this.g[k5];
        this.f15528h[k5].d(i6 - iArr[k5], c0292Gd, z5);
        c0292Gd.f8333c += i7;
        if (z5) {
            Object obj = this.f15529i[k5];
            Object obj2 = c0292Gd.f8332b;
            obj2.getClass();
            c0292Gd.f8332b = Pair.create(obj, obj2);
        }
        return c0292Gd;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0519ce
    public final C0353Qd e(int i6, C0353Qd c0353Qd, long j6) {
        int[] iArr = this.g;
        int k5 = AbstractC1230sp.k(iArr, i6 + 1, false, false);
        int i7 = iArr[k5];
        int i8 = this.f15527f[k5];
        this.f15528h[k5].e(i6 - i7, c0353Qd, j6);
        Object obj = this.f15529i[k5];
        if (!C0353Qd.f9838m.equals(c0353Qd.f9840a)) {
            obj = Pair.create(obj, c0353Qd.f9840a);
        }
        c0353Qd.f9840a = obj;
        c0353Qd.f9848k += i8;
        c0353Qd.f9849l += i8;
        return c0353Qd;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0519ce
    public final Object f(int i6) {
        int[] iArr = this.f15527f;
        int k5 = AbstractC1230sp.k(iArr, i6 + 1, false, false);
        return Pair.create(this.f15529i[k5], this.f15528h[k5].f(i6 - iArr[k5]));
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0519ce
    public final int g(boolean z5) {
        if (this.f15524b != 0) {
            int i6 = 0;
            if (z5) {
                int[] iArr = this.f15525c.f9976b;
                if (iArr.length > 0) {
                    i6 = iArr[0];
                } else {
                    i6 = -1;
                }
            }
            do {
                AbstractC0519ce[] abstractC0519ceArr = this.f15528h;
                if (abstractC0519ceArr[i6].o()) {
                    i6 = p(i6, z5);
                } else {
                    return abstractC0519ceArr[i6].g(z5) + this.g[i6];
                }
            } while (i6 != -1);
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0519ce
    public final int h(boolean z5) {
        int i6;
        int i7 = this.f15524b;
        if (i7 != 0) {
            if (z5) {
                int[] iArr = this.f15525c.f9976b;
                int length = iArr.length;
                if (length > 0) {
                    i6 = iArr[length - 1];
                } else {
                    i6 = -1;
                }
            } else {
                i6 = i7 - 1;
            }
            do {
                AbstractC0519ce[] abstractC0519ceArr = this.f15528h;
                if (abstractC0519ceArr[i6].o()) {
                    i6 = q(i6, z5);
                } else {
                    return abstractC0519ceArr[i6].h(z5) + this.g[i6];
                }
            } while (i6 != -1);
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0519ce
    public final int j(int i6, int i7, boolean z5) {
        int[] iArr = this.g;
        int i8 = 0;
        int k5 = AbstractC1230sp.k(iArr, i6 + 1, false, false);
        int i9 = iArr[k5];
        AbstractC0519ce[] abstractC0519ceArr = this.f15528h;
        AbstractC0519ce abstractC0519ce = abstractC0519ceArr[k5];
        int i10 = i6 - i9;
        if (i7 != 2) {
            i8 = i7;
        }
        int j6 = abstractC0519ce.j(i10, i8, z5);
        if (j6 != -1) {
            return i9 + j6;
        }
        int p5 = p(k5, z5);
        while (p5 != -1 && abstractC0519ceArr[p5].o()) {
            p5 = p(p5, z5);
        }
        if (p5 != -1) {
            return abstractC0519ceArr[p5].g(z5) + iArr[p5];
        }
        if (i7 != 2) {
            return -1;
        }
        return g(z5);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0519ce
    public final int k(int i6) {
        int[] iArr = this.g;
        int k5 = AbstractC1230sp.k(iArr, i6 + 1, false, false);
        int i7 = iArr[k5];
        AbstractC0519ce[] abstractC0519ceArr = this.f15528h;
        int k6 = abstractC0519ceArr[k5].k(i6 - i7);
        if (k6 != -1) {
            return i7 + k6;
        }
        int q5 = q(k5, false);
        while (q5 != -1 && abstractC0519ceArr[q5].o()) {
            q5 = q(q5, false);
        }
        if (q5 == -1) {
            return -1;
        }
        return abstractC0519ceArr[q5].h(false) + iArr[q5];
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0519ce
    public final C0292Gd n(Object obj, C0292Gd c0292Gd) {
        int intValue;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        Integer num = (Integer) this.f15530j.get(obj2);
        if (num == null) {
            intValue = -1;
        } else {
            intValue = num.intValue();
        }
        int i6 = this.g[intValue];
        this.f15528h[intValue].n(obj3, c0292Gd);
        c0292Gd.f8333c += i6;
        c0292Gd.f8332b = obj;
        return c0292Gd;
    }

    public final int p(int i6, boolean z5) {
        if (z5) {
            RF rf = this.f15525c;
            int i7 = rf.f9977c[i6] + 1;
            int[] iArr = rf.f9976b;
            if (i7 >= iArr.length) {
                return -1;
            }
            return iArr[i7];
        }
        if (i6 >= this.f15524b - 1) {
            return -1;
        }
        return i6 + 1;
    }

    public final int q(int i6, boolean z5) {
        if (z5) {
            RF rf = this.f15525c;
            int i7 = rf.f9977c[i6] - 1;
            if (i7 < 0) {
                return -1;
            }
            return rf.f9976b[i7];
        }
        if (i6 <= 0) {
            return -1;
        }
        return i6 - 1;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1475yD(List list, RF rf) {
        this(r0, r1, rf);
        AbstractC0519ce[] abstractC0519ceArr = new AbstractC0519ce[list.size()];
        Iterator it = list.iterator();
        int i6 = 0;
        int i7 = 0;
        while (it.hasNext()) {
            abstractC0519ceArr[i7] = ((InterfaceC0992nD) it.next()).b();
            i7++;
        }
        Object[] objArr = new Object[list.size()];
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            objArr[i6] = ((InterfaceC0992nD) it2.next()).e();
            i6++;
        }
    }
}
