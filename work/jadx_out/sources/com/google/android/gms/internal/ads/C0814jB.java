package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* renamed from: com.google.android.gms.internal.ads.jB, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0814jB extends AbstractC0945mA implements RandomAccess {

    /* renamed from: n, reason: collision with root package name */
    public static final C0814jB f12612n = new C0814jB(new Object[0], 0, false);

    /* renamed from: l, reason: collision with root package name */
    public Object[] f12613l;

    /* renamed from: m, reason: collision with root package name */
    public int f12614m;

    public C0814jB(Object[] objArr, int i6, boolean z5) {
        super(z5);
        this.f12613l = objArr;
        this.f12614m = i6;
    }

    @Override // com.google.android.gms.internal.ads.QA
    public final /* bridge */ /* synthetic */ QA a(int i6) {
        if (i6 >= this.f12614m) {
            return new C0814jB(Arrays.copyOf(this.f12613l, i6), this.f12614m, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i6, Object obj) {
        int i7;
        c();
        if (i6 >= 0 && i6 <= (i7 = this.f12614m)) {
            int i8 = i6 + 1;
            Object[] objArr = this.f12613l;
            if (i7 < objArr.length) {
                System.arraycopy(objArr, i6, objArr, i8, i7 - i6);
            } else {
                Object[] objArr2 = new Object[((i7 * 3) / 2) + 1];
                System.arraycopy(objArr, 0, objArr2, 0, i6);
                System.arraycopy(this.f12613l, i6, objArr2, i8, this.f12614m - i6);
                this.f12613l = objArr2;
            }
            this.f12613l[i6] = obj;
            this.f12614m++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(Up.i(i6, this.f12614m, "Index:", ", Size:"));
    }

    public final void d(int i6) {
        if (i6 >= 0 && i6 < this.f12614m) {
        } else {
            throw new IndexOutOfBoundsException(Up.i(i6, this.f12614m, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i6) {
        d(i6);
        return this.f12613l[i6];
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0945mA, java.util.AbstractList, java.util.List
    public final Object remove(int i6) {
        c();
        d(i6);
        Object[] objArr = this.f12613l;
        Object obj = objArr[i6];
        if (i6 < this.f12614m - 1) {
            System.arraycopy(objArr, i6 + 1, objArr, i6, (r2 - i6) - 1);
        }
        this.f12614m--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i6, Object obj) {
        c();
        d(i6);
        Object[] objArr = this.f12613l;
        Object obj2 = objArr[i6];
        objArr[i6] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f12614m;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        c();
        int i6 = this.f12614m;
        Object[] objArr = this.f12613l;
        if (i6 == objArr.length) {
            this.f12613l = Arrays.copyOf(objArr, ((i6 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f12613l;
        int i7 = this.f12614m;
        this.f12614m = i7 + 1;
        objArr2[i7] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
