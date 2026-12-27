package com.google.android.gms.internal.ads;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class YA extends AbstractC0945mA implements RandomAccess, PA, InterfaceC0728hB {

    /* renamed from: n, reason: collision with root package name */
    public static final YA f11027n = new YA(new long[0], 0, false);

    /* renamed from: l, reason: collision with root package name */
    public long[] f11028l;

    /* renamed from: m, reason: collision with root package name */
    public int f11029m;

    public YA(long[] jArr, int i6, boolean z5) {
        super(z5);
        this.f11028l = jArr;
        this.f11029m = i6;
    }

    @Override // com.google.android.gms.internal.ads.QA
    public final QA a(int i6) {
        if (i6 >= this.f11029m) {
            return new YA(Arrays.copyOf(this.f11028l, i6), this.f11029m, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i6, Object obj) {
        int i7;
        long longValue = ((Long) obj).longValue();
        c();
        if (i6 >= 0 && i6 <= (i7 = this.f11029m)) {
            int i8 = i6 + 1;
            long[] jArr = this.f11028l;
            if (i7 < jArr.length) {
                System.arraycopy(jArr, i6, jArr, i8, i7 - i6);
            } else {
                long[] jArr2 = new long[((i7 * 3) / 2) + 1];
                System.arraycopy(jArr, 0, jArr2, 0, i6);
                System.arraycopy(this.f11028l, i6, jArr2, i8, this.f11029m - i6);
                this.f11028l = jArr2;
            }
            this.f11028l[i6] = longValue;
            this.f11029m++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(Up.i(i6, this.f11029m, "Index:", ", Size:"));
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0945mA, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        c();
        Charset charset = RA.f9955a;
        collection.getClass();
        if (!(collection instanceof YA)) {
            return super.addAll(collection);
        }
        YA ya = (YA) collection;
        int i6 = ya.f11029m;
        if (i6 == 0) {
            return false;
        }
        int i7 = this.f11029m;
        if (Integer.MAX_VALUE - i7 >= i6) {
            int i8 = i7 + i6;
            long[] jArr = this.f11028l;
            if (i8 > jArr.length) {
                this.f11028l = Arrays.copyOf(jArr, i8);
            }
            System.arraycopy(ya.f11028l, 0, this.f11028l, this.f11029m, ya.f11029m);
            this.f11029m = i8;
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

    public final long d(int i6) {
        g(i6);
        return this.f11028l[i6];
    }

    public final void e(long j6) {
        c();
        int i6 = this.f11029m;
        long[] jArr = this.f11028l;
        if (i6 == jArr.length) {
            long[] jArr2 = new long[((i6 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i6);
            this.f11028l = jArr2;
        }
        long[] jArr3 = this.f11028l;
        int i7 = this.f11029m;
        this.f11029m = i7 + 1;
        jArr3[i7] = j6;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0945mA, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YA)) {
            return super.equals(obj);
        }
        YA ya = (YA) obj;
        if (this.f11029m != ya.f11029m) {
            return false;
        }
        long[] jArr = ya.f11028l;
        for (int i6 = 0; i6 < this.f11029m; i6++) {
            if (this.f11028l[i6] != jArr[i6]) {
                return false;
            }
        }
        return true;
    }

    public final void g(int i6) {
        if (i6 >= 0 && i6 < this.f11029m) {
        } else {
            throw new IndexOutOfBoundsException(Up.i(i6, this.f11029m, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i6) {
        g(i6);
        return Long.valueOf(this.f11028l[i6]);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0945mA, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i6 = 1;
        for (int i7 = 0; i7 < this.f11029m; i7++) {
            long j6 = this.f11028l[i7];
            Charset charset = RA.f9955a;
            i6 = (i6 * 31) + ((int) (j6 ^ (j6 >>> 32)));
        }
        return i6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long longValue = ((Long) obj).longValue();
        int i6 = this.f11029m;
        for (int i7 = 0; i7 < i6; i7++) {
            if (this.f11028l[i7] == longValue) {
                return i7;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0945mA, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i6) {
        c();
        g(i6);
        long[] jArr = this.f11028l;
        long j6 = jArr[i6];
        if (i6 < this.f11029m - 1) {
            System.arraycopy(jArr, i6 + 1, jArr, i6, (r3 - i6) - 1);
        }
        this.f11029m--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j6);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i6, int i7) {
        c();
        if (i7 >= i6) {
            long[] jArr = this.f11028l;
            System.arraycopy(jArr, i7, jArr, i6, this.f11029m - i7);
            this.f11029m -= i7 - i6;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i6, Object obj) {
        long longValue = ((Long) obj).longValue();
        c();
        g(i6);
        long[] jArr = this.f11028l;
        long j6 = jArr[i6];
        jArr[i6] = longValue;
        return Long.valueOf(j6);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f11029m;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        e(((Long) obj).longValue());
        return true;
    }
}
