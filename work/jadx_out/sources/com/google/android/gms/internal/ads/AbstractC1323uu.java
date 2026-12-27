package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Objects;
import java.util.Set;

/* renamed from: com.google.android.gms.internal.ads.uu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1323uu extends AbstractC0972mu implements Set {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f14908m = 0;

    /* renamed from: l, reason: collision with root package name */
    public transient AbstractC1191ru f14909l;

    public static int k(int i6) {
        boolean z5;
        int max = Math.max(i6, 2);
        if (max < 751619276) {
            int highestOneBit = Integer.highestOneBit(max - 1);
            do {
                highestOneBit += highestOneBit;
            } while (highestOneBit * 0.7d < max);
            return highestOneBit;
        }
        if (max < 1073741824) {
            z5 = true;
        } else {
            z5 = false;
        }
        Ct.Q("collection too large", z5);
        return 1073741824;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.tu, com.google.android.gms.internal.ads.lu] */
    public static C1279tu m(int i6) {
        ?? abstractC0928lu = new AbstractC0928lu(i6);
        abstractC0928lu.f14369d = new Object[k(i6)];
        return abstractC0928lu;
    }

    public static AbstractC1323uu n(C1318up c1318up, C1318up c1318up2, C1318up c1318up3, C1318up c1318up4, C1274tp c1274tp, C0967mp c0967mp, Object... objArr) {
        Object[] objArr2 = new Object[11];
        objArr2[0] = c1318up;
        objArr2[1] = c1318up2;
        objArr2[2] = c1318up3;
        objArr2[3] = c1318up4;
        objArr2[4] = c1274tp;
        objArr2[5] = c0967mp;
        System.arraycopy(objArr, 0, objArr2, 6, 5);
        return o(11, objArr2);
    }

    public static AbstractC1323uu o(int i6, Object... objArr) {
        if (i6 != 0) {
            if (i6 != 1) {
                int k5 = k(i6);
                Object[] objArr2 = new Object[k5];
                int i7 = k5 - 1;
                int i8 = 0;
                int i9 = 0;
                for (int i10 = 0; i10 < i6; i10++) {
                    Object obj = objArr[i10];
                    if (obj != null) {
                        int hashCode = obj.hashCode();
                        int a6 = At.a(hashCode);
                        while (true) {
                            int i11 = a6 & i7;
                            Object obj2 = objArr2[i11];
                            if (obj2 == null) {
                                objArr[i9] = obj;
                                objArr2[i11] = obj;
                                i8 += hashCode;
                                i9++;
                                break;
                            }
                            if (!obj2.equals(obj)) {
                                a6++;
                            }
                        }
                    } else {
                        throw new NullPointerException(Up.j(i10, "at index "));
                    }
                }
                Arrays.fill(objArr, i9, i6, (Object) null);
                if (i9 == 1) {
                    Object obj3 = objArr[0];
                    Objects.requireNonNull(obj3);
                    return new Uu(obj3);
                }
                if (k(i9) < k5 / 2) {
                    return o(i9, objArr);
                }
                int length = objArr.length;
                if (i9 < (length >> 1) + (length >> 2)) {
                    objArr = Arrays.copyOf(objArr, i9);
                }
                return new Ou(i8, i7, i9, objArr, objArr2);
            }
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new Uu(obj4);
        }
        return Ou.f9669t;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AbstractC1323uu) && (this instanceof Ou)) {
            AbstractC1323uu abstractC1323uu = (AbstractC1323uu) obj;
            abstractC1323uu.getClass();
            if ((abstractC1323uu instanceof Ou) && hashCode() != obj.hashCode()) {
                return false;
            }
        }
        return At.F(this, obj);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0972mu
    public AbstractC1191ru g() {
        AbstractC1191ru abstractC1191ru = this.f14909l;
        if (abstractC1191ru == null) {
            AbstractC1191ru l2 = l();
            this.f14909l = l2;
            return l2;
        }
        return abstractC1191ru;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return At.b(this);
    }

    public AbstractC1191ru l() {
        Object[] array = toArray(AbstractC0972mu.f13175k);
        C1104pu c1104pu = AbstractC1191ru.f14031l;
        return AbstractC1191ru.l(array.length, array);
    }
}
