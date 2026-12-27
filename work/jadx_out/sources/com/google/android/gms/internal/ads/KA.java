package com.google.android.gms.internal.ads;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class KA extends AbstractC0945mA implements RandomAccess, NA, InterfaceC0728hB {

    /* renamed from: n, reason: collision with root package name */
    public static final KA f9044n = new KA(0, false, new int[0]);

    /* renamed from: l, reason: collision with root package name */
    public int[] f9045l;

    /* renamed from: m, reason: collision with root package name */
    public int f9046m;

    public KA(int i6, boolean z5, int[] iArr) {
        super(z5);
        this.f9045l = iArr;
        this.f9046m = i6;
    }

    @Override // com.google.android.gms.internal.ads.QA
    public final QA a(int i6) {
        if (i6 >= this.f9046m) {
            return new KA(this.f9046m, true, Arrays.copyOf(this.f9045l, i6));
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i6, Object obj) {
        int i7;
        int intValue = ((Integer) obj).intValue();
        c();
        if (i6 >= 0 && i6 <= (i7 = this.f9046m)) {
            int i8 = i6 + 1;
            int[] iArr = this.f9045l;
            if (i7 < iArr.length) {
                System.arraycopy(iArr, i6, iArr, i8, i7 - i6);
            } else {
                int[] iArr2 = new int[((i7 * 3) / 2) + 1];
                System.arraycopy(iArr, 0, iArr2, 0, i6);
                System.arraycopy(this.f9045l, i6, iArr2, i8, this.f9046m - i6);
                this.f9045l = iArr2;
            }
            this.f9045l[i6] = intValue;
            this.f9046m++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(Up.i(i6, this.f9046m, "Index:", ", Size:"));
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0945mA, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        c();
        Charset charset = RA.f9955a;
        collection.getClass();
        if (!(collection instanceof KA)) {
            return super.addAll(collection);
        }
        KA ka = (KA) collection;
        int i6 = ka.f9046m;
        if (i6 == 0) {
            return false;
        }
        int i7 = this.f9046m;
        if (Integer.MAX_VALUE - i7 >= i6) {
            int i8 = i7 + i6;
            int[] iArr = this.f9045l;
            if (i8 > iArr.length) {
                this.f9045l = Arrays.copyOf(iArr, i8);
            }
            System.arraycopy(ka.f9045l, 0, this.f9045l, this.f9046m, ka.f9046m);
            this.f9046m = i8;
            ((AbstractList) this).modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (indexOf(obj) != -1) {
            return true;
        }
        return false;
    }

    public final int d(int i6) {
        g(i6);
        return this.f9045l[i6];
    }

    public final void e(int i6) {
        c();
        int i7 = this.f9046m;
        int[] iArr = this.f9045l;
        if (i7 == iArr.length) {
            int[] iArr2 = new int[((i7 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i7);
            this.f9045l = iArr2;
        }
        int[] iArr3 = this.f9045l;
        int i8 = this.f9046m;
        this.f9046m = i8 + 1;
        iArr3[i8] = i6;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0945mA, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KA)) {
            return super.equals(obj);
        }
        KA ka = (KA) obj;
        if (this.f9046m != ka.f9046m) {
            return false;
        }
        int[] iArr = ka.f9045l;
        for (int i6 = 0; i6 < this.f9046m; i6++) {
            if (this.f9045l[i6] != iArr[i6]) {
                return false;
            }
        }
        return true;
    }

    public final void g(int i6) {
        if (i6 >= 0 && i6 < this.f9046m) {
        } else {
            throw new IndexOutOfBoundsException(Up.i(i6, this.f9046m, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i6) {
        g(i6);
        return Integer.valueOf(this.f9045l[i6]);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0945mA, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i6 = 1;
        for (int i7 = 0; i7 < this.f9046m; i7++) {
            i6 = (i6 * 31) + this.f9045l[i7];
        }
        return i6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Integer) obj).intValue();
        int i6 = this.f9046m;
        for (int i7 = 0; i7 < i6; i7++) {
            if (this.f9045l[i7] == intValue) {
                return i7;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0945mA, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i6) {
        c();
        g(i6);
        int[] iArr = this.f9045l;
        int i7 = iArr[i6];
        if (i6 < this.f9046m - 1) {
            System.arraycopy(iArr, i6 + 1, iArr, i6, (r2 - i6) - 1);
        }
        this.f9046m--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i7);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i6, int i7) {
        c();
        if (i7 >= i6) {
            int[] iArr = this.f9045l;
            System.arraycopy(iArr, i7, iArr, i6, this.f9046m - i7);
            this.f9046m -= i7 - i6;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i6, Object obj) {
        int intValue = ((Integer) obj).intValue();
        c();
        g(i6);
        int[] iArr = this.f9045l;
        int i7 = iArr[i6];
        iArr[i6] = intValue;
        return Integer.valueOf(i7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f9046m;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        e(((Integer) obj).intValue());
        return true;
    }
}
