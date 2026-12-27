package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.ads.tu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1279tu extends AbstractC0928lu {

    /* renamed from: d, reason: collision with root package name */
    public Object[] f14369d;
    public int e;

    @Override // com.google.android.gms.internal.ads.AbstractC0928lu
    public final /* bridge */ /* synthetic */ AbstractC0928lu b(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        if (this.f14369d != null) {
            int k5 = AbstractC1323uu.k(this.f13047b);
            Object[] objArr = this.f14369d;
            if (k5 <= objArr.length) {
                int length = objArr.length - 1;
                int hashCode = obj.hashCode();
                int a6 = At.a(hashCode);
                while (true) {
                    int i6 = a6 & length;
                    Object[] objArr2 = this.f14369d;
                    Object obj2 = objArr2[i6];
                    if (obj2 == null) {
                        objArr2[i6] = obj;
                        this.e += hashCode;
                        a(obj);
                        return;
                    } else if (!obj2.equals(obj)) {
                        a6 = i6 + 1;
                    } else {
                        return;
                    }
                }
            }
        }
        this.f14369d = null;
        a(obj);
    }

    public final void g(Iterable iterable) {
        iterable.getClass();
        if (this.f14369d != null) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                f(it.next());
            }
            return;
        }
        c(iterable);
    }

    public final AbstractC1323uu h() {
        AbstractC1323uu o5;
        int i6 = this.f13047b;
        if (i6 != 0) {
            if (i6 != 1) {
                if (this.f14369d != null && AbstractC1323uu.k(i6) == this.f14369d.length) {
                    int i7 = this.f13047b;
                    Object[] objArr = this.f13046a;
                    int length = objArr.length;
                    if (i7 < (length >> 1) + (length >> 2)) {
                        objArr = Arrays.copyOf(objArr, i7);
                    }
                    o5 = new Ou(this.e, r8.length - 1, this.f13047b, objArr, this.f14369d);
                } else {
                    o5 = AbstractC1323uu.o(this.f13047b, this.f13046a);
                    this.f13047b = o5.size();
                }
                this.f13048c = true;
                this.f14369d = null;
                return o5;
            }
            Object obj = this.f13046a[0];
            Objects.requireNonNull(obj);
            return new Uu(obj);
        }
        return Ou.f9669t;
    }
}
