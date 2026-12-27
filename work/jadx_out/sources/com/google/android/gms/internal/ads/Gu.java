package com.google.android.gms.internal.ads;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class Gu extends Hu implements Serializable {

    /* renamed from: l, reason: collision with root package name */
    public static final Gu f8475l = new Gu(0);

    /* renamed from: m, reason: collision with root package name */
    public static final Gu f8476m = new Gu(1);

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f8477k;

    public /* synthetic */ Gu(int i6) {
        this.f8477k = i6;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        switch (this.f8477k) {
            case 0:
                Comparable comparable = (Comparable) obj;
                Comparable comparable2 = (Comparable) obj2;
                comparable.getClass();
                comparable2.getClass();
                return comparable.compareTo(comparable2);
            default:
                Comparable comparable3 = (Comparable) obj;
                Comparable comparable4 = (Comparable) obj2;
                comparable3.getClass();
                if (comparable3 == comparable4) {
                    return 0;
                }
                return comparable4.compareTo(comparable3);
        }
    }

    public final String toString() {
        switch (this.f8477k) {
            case 0:
                return "Ordering.natural()";
            default:
                return "Ordering.natural().reverse()";
        }
    }
}
