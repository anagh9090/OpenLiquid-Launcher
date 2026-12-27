package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.ads.tB, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1253tB {

    /* renamed from: f, reason: collision with root package name */
    public static final C1253tB f14231f = new C1253tB(0, new int[0], new Object[0], false);

    /* renamed from: a, reason: collision with root package name */
    public int f14232a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f14233b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f14234c;

    /* renamed from: d, reason: collision with root package name */
    public int f14235d = -1;
    public boolean e;

    public C1253tB(int i6, int[] iArr, Object[] objArr, boolean z5) {
        this.f14232a = i6;
        this.f14233b = iArr;
        this.f14234c = objArr;
        this.e = z5;
    }

    public static C1253tB b() {
        return new C1253tB(0, new int[8], new Object[8], true);
    }

    public final int a() {
        int Z5;
        int a02;
        int Z6;
        int i6 = this.f14235d;
        if (i6 == -1) {
            int i7 = 0;
            for (int i8 = 0; i8 < this.f14232a; i8++) {
                int i9 = this.f14233b[i8];
                int i10 = i9 >>> 3;
                int i11 = i9 & 7;
                if (i11 != 0) {
                    if (i11 != 1) {
                        if (i11 != 2) {
                            if (i11 != 3) {
                                if (i11 == 5) {
                                    ((Integer) this.f14234c[i8]).getClass();
                                    Z6 = AA.Z(i10 << 3) + 4;
                                } else {
                                    throw new IllegalStateException(TA.a());
                                }
                            } else {
                                int Z7 = AA.Z(i10 << 3);
                                Z5 = Z7 + Z7;
                                a02 = ((C1253tB) this.f14234c[i8]).a();
                            }
                        } else {
                            int i12 = i10 << 3;
                            AbstractC1296uA abstractC1296uA = (AbstractC1296uA) this.f14234c[i8];
                            int Z8 = AA.Z(i12);
                            int h6 = abstractC1296uA.h();
                            i7 = Up.f(h6, h6, Z8, i7);
                        }
                    } else {
                        ((Long) this.f14234c[i8]).getClass();
                        Z6 = AA.Z(i10 << 3) + 8;
                    }
                    i7 = Z6 + i7;
                } else {
                    int i13 = i10 << 3;
                    long longValue = ((Long) this.f14234c[i8]).longValue();
                    Z5 = AA.Z(i13);
                    a02 = AA.a0(longValue);
                }
                i7 = a02 + Z5 + i7;
            }
            this.f14235d = i7;
            return i7;
        }
        return i6;
    }

    public final void c(int i6, Object obj) {
        if (this.e) {
            e(this.f14232a + 1);
            int[] iArr = this.f14233b;
            int i7 = this.f14232a;
            iArr[i7] = i6;
            this.f14234c[i7] = obj;
            this.f14232a = i7 + 1;
            return;
        }
        throw new UnsupportedOperationException();
    }

    public final void d(Cl cl) {
        if (this.f14232a != 0) {
            for (int i6 = 0; i6 < this.f14232a; i6++) {
                int i7 = this.f14233b[i6];
                Object obj = this.f14234c[i6];
                int i8 = i7 & 7;
                int i9 = i7 >>> 3;
                if (i8 != 0) {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            if (i8 != 3) {
                                if (i8 == 5) {
                                    ((AA) cl.f7545l).f0(i9, ((Integer) obj).intValue());
                                } else {
                                    throw new RuntimeException(TA.a());
                                }
                            } else {
                                ((AA) cl.f7545l).n0(i9, 3);
                                ((C1253tB) obj).d(cl);
                                ((AA) cl.f7545l).n0(i9, 4);
                            }
                        } else {
                            ((AA) cl.f7545l).e0(i9, (AbstractC1296uA) obj);
                        }
                    } else {
                        ((AA) cl.f7545l).h0(i9, ((Long) obj).longValue());
                    }
                } else {
                    ((AA) cl.f7545l).q0(i9, ((Long) obj).longValue());
                }
            }
        }
    }

    public final void e(int i6) {
        int[] iArr = this.f14233b;
        if (i6 > iArr.length) {
            int i7 = this.f14232a;
            int i8 = (i7 / 2) + i7;
            if (i8 >= i6) {
                i6 = i8;
            }
            if (i6 < 8) {
                i6 = 8;
            }
            this.f14233b = Arrays.copyOf(iArr, i6);
            this.f14234c = Arrays.copyOf(this.f14234c, i6);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C1253tB)) {
            return false;
        }
        C1253tB c1253tB = (C1253tB) obj;
        int i6 = this.f14232a;
        if (i6 == c1253tB.f14232a) {
            int[] iArr = this.f14233b;
            int[] iArr2 = c1253tB.f14233b;
            int i7 = 0;
            while (true) {
                if (i7 < i6) {
                    if (iArr[i7] != iArr2[i7]) {
                        break;
                    }
                    i7++;
                } else {
                    Object[] objArr = this.f14234c;
                    Object[] objArr2 = c1253tB.f14234c;
                    int i8 = this.f14232a;
                    for (int i9 = 0; i9 < i8; i9++) {
                        if (objArr[i9].equals(objArr2[i9])) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6 = this.f14232a;
        int i7 = i6 + 527;
        int[] iArr = this.f14233b;
        int i8 = 17;
        int i9 = 17;
        for (int i10 = 0; i10 < i6; i10++) {
            i9 = (i9 * 31) + iArr[i10];
        }
        int i11 = ((i7 * 31) + i9) * 31;
        Object[] objArr = this.f14234c;
        int i12 = this.f14232a;
        for (int i13 = 0; i13 < i12; i13++) {
            i8 = (i8 * 31) + objArr[i13].hashCode();
        }
        return i11 + i8;
    }
}
