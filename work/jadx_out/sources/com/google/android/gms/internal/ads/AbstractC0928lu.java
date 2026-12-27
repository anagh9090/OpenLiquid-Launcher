package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.ads.lu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0928lu {

    /* renamed from: a, reason: collision with root package name */
    public Object[] f13046a;

    /* renamed from: b, reason: collision with root package name */
    public int f13047b = 0;

    /* renamed from: c, reason: collision with root package name */
    public boolean f13048c;

    public AbstractC0928lu(int i6) {
        this.f13046a = new Object[i6];
    }

    public static int d(int i6, int i7) {
        int i8 = i6 + (i6 >> 1) + 1;
        if (i8 < i7) {
            int highestOneBit = Integer.highestOneBit(i7 - 1);
            i8 = highestOneBit + highestOneBit;
        }
        if (i8 < 0) {
            return Integer.MAX_VALUE;
        }
        return i8;
    }

    public final void a(Object obj) {
        obj.getClass();
        e(this.f13047b + 1);
        Object[] objArr = this.f13046a;
        int i6 = this.f13047b;
        this.f13047b = i6 + 1;
        objArr[i6] = obj;
    }

    public abstract AbstractC0928lu b(Object obj);

    public final void c(Iterable iterable) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            e(collection.size() + this.f13047b);
            if (collection instanceof AbstractC0972mu) {
                this.f13047b = ((AbstractC0972mu) collection).c(this.f13047b, this.f13046a);
                return;
            }
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            b(it.next());
        }
    }

    public final void e(int i6) {
        Object[] objArr = this.f13046a;
        int length = objArr.length;
        if (length < i6) {
            this.f13046a = Arrays.copyOf(objArr, d(length, i6));
            this.f13048c = false;
        } else if (this.f13048c) {
            this.f13046a = (Object[]) objArr.clone();
            this.f13048c = false;
        }
    }
}
