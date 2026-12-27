package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.kF, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0862kF implements QF {

    /* renamed from: k, reason: collision with root package name */
    public final Iu f12779k;

    /* renamed from: l, reason: collision with root package name */
    public long f12780l;

    public C0862kF(List list, List list2) {
        boolean z5;
        Object[] objArr = new Object[4];
        int i6 = 0;
        if (list.size() == list2.size()) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.M(z5);
        int i7 = 0;
        while (i6 < list.size()) {
            C0818jF c0818jF = new C0818jF((QF) list.get(i6), (List) list2.get(i6));
            int i8 = i7 + 1;
            int length = objArr.length;
            if (length < i8) {
                objArr = Arrays.copyOf(objArr, AbstractC0928lu.d(length, i8));
            }
            objArr[i7] = c0818jF;
            i6++;
            i7 = i8;
        }
        this.f12779k = AbstractC1191ru.l(i7, objArr);
        this.f12780l = -9223372036854775807L;
    }

    @Override // com.google.android.gms.internal.ads.QF
    public final void b(long j6) {
        int i6 = 0;
        while (true) {
            Iu iu = this.f12779k;
            if (i6 < iu.f8797n) {
                ((C0818jF) iu.get(i6)).b(j6);
                i6++;
            } else {
                return;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.QF
    public final long e() {
        int i6 = 0;
        long j6 = Long.MAX_VALUE;
        long j7 = Long.MAX_VALUE;
        while (true) {
            Iu iu = this.f12779k;
            if (i6 >= iu.f8797n) {
                break;
            }
            C0818jF c0818jF = (C0818jF) iu.get(i6);
            long e = c0818jF.f12617k.e();
            AbstractC1191ru abstractC1191ru = c0818jF.f12618l;
            if ((abstractC1191ru.contains(1) || abstractC1191ru.contains(2) || abstractC1191ru.contains(4)) && e != Long.MIN_VALUE) {
                j6 = Math.min(j6, e);
            }
            if (e != Long.MIN_VALUE) {
                j7 = Math.min(j7, e);
            }
            i6++;
        }
        if (j6 != Long.MAX_VALUE) {
            this.f12780l = j6;
            return j6;
        }
        if (j7 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j8 = this.f12780l;
        if (j8 != -9223372036854775807L) {
            return j8;
        }
        return j7;
    }

    @Override // com.google.android.gms.internal.ads.QF
    public final long f() {
        int i6 = 0;
        long j6 = Long.MAX_VALUE;
        while (true) {
            Iu iu = this.f12779k;
            if (i6 >= iu.f8797n) {
                break;
            }
            long f6 = ((C0818jF) iu.get(i6)).f12617k.f();
            if (f6 != Long.MIN_VALUE) {
                j6 = Math.min(j6, f6);
            }
            i6++;
        }
        if (j6 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j6;
    }

    @Override // com.google.android.gms.internal.ads.QF
    public final boolean l(C0774iD c0774iD) {
        boolean z5;
        boolean z6;
        boolean z7 = false;
        do {
            long f6 = f();
            if (f6 == Long.MIN_VALUE) {
                break;
            }
            int i6 = 0;
            z5 = false;
            while (true) {
                Iu iu = this.f12779k;
                if (i6 >= iu.f8797n) {
                    break;
                }
                long f7 = ((C0818jF) iu.get(i6)).f12617k.f();
                if (f7 != Long.MIN_VALUE && f7 <= c0774iD.f12466a) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (f7 == f6 || z6) {
                    z5 |= ((C0818jF) iu.get(i6)).f12617k.l(c0774iD);
                }
                i6++;
            }
            z7 |= z5;
        } while (z5);
        return z7;
    }

    @Override // com.google.android.gms.internal.ads.QF
    public final boolean p() {
        int i6 = 0;
        while (true) {
            Iu iu = this.f12779k;
            if (i6 >= iu.f8797n) {
                return false;
            }
            if (((C0818jF) iu.get(i6)).f12617k.p()) {
                return true;
            }
            i6++;
        }
    }
}
