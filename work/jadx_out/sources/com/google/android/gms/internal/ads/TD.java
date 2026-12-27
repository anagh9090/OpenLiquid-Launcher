package com.google.android.gms.internal.ads;

import java.util.Set;
import java.util.SortedSet;

/* loaded from: classes.dex */
public final class TD {

    /* renamed from: d, reason: collision with root package name */
    public static final TD f10294d;

    /* renamed from: a, reason: collision with root package name */
    public final int f10295a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10296b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC1323uu f10297c;

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.android.gms.internal.ads.tu, com.google.android.gms.internal.ads.lu] */
    static {
        TD td;
        if (AbstractC1230sp.f14158a >= 33) {
            ?? abstractC0928lu = new AbstractC0928lu(4);
            for (int i6 = 1; i6 <= 10; i6++) {
                abstractC0928lu.f(Integer.valueOf(AbstractC1230sp.o(i6)));
            }
            td = new TD(2, abstractC0928lu.h());
        } else {
            td = new TD(2, 10);
        }
        f10294d = td;
    }

    public TD(int i6, int i7) {
        this.f10295a = i6;
        this.f10296b = i7;
        this.f10297c = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TD)) {
            return false;
        }
        TD td = (TD) obj;
        if (this.f10295a == td.f10295a && this.f10296b == td.f10296b && AbstractC1230sp.c(this.f10297c, td.f10297c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        AbstractC1323uu abstractC1323uu = this.f10297c;
        if (abstractC1323uu == null) {
            hashCode = 0;
        } else {
            hashCode = abstractC1323uu.hashCode();
        }
        return (((this.f10295a * 31) + this.f10296b) * 31) + hashCode;
    }

    public final String toString() {
        return "AudioProfile[format=" + this.f10295a + ", maxChannelCount=" + this.f10296b + ", channelMasks=" + String.valueOf(this.f10297c) + "]";
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (r2.i() == false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TD(int i6, Set set) {
        AbstractC1323uu o5;
        this.f10295a = i6;
        Set set2 = set;
        int i7 = AbstractC1323uu.f14908m;
        if ((set2 instanceof AbstractC1323uu) && !(set2 instanceof SortedSet)) {
            o5 = (AbstractC1323uu) set2;
        }
        Object[] array = set2.toArray();
        o5 = AbstractC1323uu.o(array.length, array);
        this.f10297c = o5;
        Wu h6 = o5.h();
        int i8 = 0;
        while (h6.hasNext()) {
            i8 = Math.max(i8, Integer.bitCount(((Integer) h6.next()).intValue()));
        }
        this.f10296b = i8;
    }
}
