package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: com.google.android.gms.internal.ads.fv, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0667fv extends AbstractList implements RandomAccess, Serializable {

    /* renamed from: k, reason: collision with root package name */
    public final int[] f12194k;

    /* renamed from: l, reason: collision with root package name */
    public final int f12195l;

    /* renamed from: m, reason: collision with root package name */
    public final int f12196m;

    public C0667fv(int i6, int i7, int[] iArr) {
        this.f12194k = iArr;
        this.f12195l = i6;
        this.f12196m = i7;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            int i6 = this.f12195l;
            while (true) {
                if (i6 < this.f12196m) {
                    if (this.f12194k[i6] == intValue) {
                        break;
                    }
                    i6++;
                } else {
                    i6 = -1;
                    break;
                }
            }
            if (i6 != -1) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0667fv) {
            C0667fv c0667fv = (C0667fv) obj;
            int i6 = c0667fv.f12196m;
            int i7 = c0667fv.f12195l;
            int i8 = i6 - i7;
            int i9 = this.f12196m;
            int i10 = this.f12195l;
            int i11 = i9 - i10;
            if (i8 != i11) {
                return false;
            }
            for (int i12 = 0; i12 < i11; i12++) {
                if (this.f12194k[i10 + i12] != c0667fv.f12194k[i7 + i12]) {
                    return false;
                }
            }
            return true;
        }
        return super.equals(obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i6) {
        int i7 = this.f12196m;
        int i8 = this.f12195l;
        Ct.k(i6, i7 - i8);
        return Integer.valueOf(this.f12194k[i8 + i6]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i6 = 1;
        for (int i7 = this.f12195l; i7 < this.f12196m; i7++) {
            i6 = (i6 * 31) + this.f12194k[i7];
        }
        return i6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            int i6 = this.f12195l;
            int i7 = i6;
            while (true) {
                if (i7 < this.f12196m) {
                    if (this.f12194k[i7] == intValue) {
                        break;
                    }
                    i7++;
                } else {
                    i7 = -1;
                    break;
                }
            }
            if (i7 >= 0) {
                return i7 - i6;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int i6;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            int i7 = this.f12196m - 1;
            while (true) {
                i6 = this.f12195l;
                if (i7 >= i6) {
                    if (this.f12194k[i7] == intValue) {
                        break;
                    }
                    i7--;
                } else {
                    i7 = -1;
                    break;
                }
            }
            if (i7 >= 0) {
                return i7 - i6;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i6, Object obj) {
        int i7 = this.f12196m;
        int i8 = this.f12195l;
        Integer num = (Integer) obj;
        Ct.k(i6, i7 - i8);
        int i9 = i8 + i6;
        int[] iArr = this.f12194k;
        int i10 = iArr[i9];
        num.getClass();
        iArr[i9] = num.intValue();
        return Integer.valueOf(i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f12196m - this.f12195l;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i6, int i7) {
        int i8 = this.f12196m;
        int i9 = this.f12195l;
        Ct.V(i6, i7, i8 - i9);
        if (i6 == i7) {
            return Collections.EMPTY_LIST;
        }
        return new C0667fv(i9 + i6, i7 + i9, this.f12194k);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        int i6 = this.f12196m;
        int i7 = this.f12195l;
        StringBuilder sb = new StringBuilder((i6 - i7) * 5);
        sb.append('[');
        int[] iArr = this.f12194k;
        sb.append(iArr[i7]);
        while (true) {
            i7++;
            if (i7 < i6) {
                sb.append(", ");
                sb.append(iArr[i7]);
            } else {
                sb.append(']');
                return sb.toString();
            }
        }
    }
}
