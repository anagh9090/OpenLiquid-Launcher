package s3;

import java.util.ArrayList;
import java.util.Collections;

/* renamed from: s3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2115d {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f24036a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean[][] f24037b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f24038c;

    /* renamed from: d, reason: collision with root package name */
    public float f24039d = Float.MAX_VALUE;
    public float e = Float.MAX_VALUE;

    /* renamed from: f, reason: collision with root package name */
    public ArrayList f24040f;
    public final /* synthetic */ C2116e g;

    public C2115d(C2116e c2116e, boolean[][] zArr, ArrayList arrayList, boolean z5) {
        this.g = c2116e;
        this.f24037b = zArr;
        this.f24036a = arrayList;
        this.f24038c = z5;
        Collections.sort(arrayList);
    }

    public final void a(int i6, float f6, float f7, ArrayList arrayList) {
        float f8;
        float f9;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z5;
        int i11;
        float f10;
        int i12;
        int i13;
        float f11 = f6;
        float f12 = this.f24039d;
        if (f11 < f12) {
            if (f11 != f12 || f7 < this.e) {
                ArrayList arrayList2 = this.f24036a;
                if (i6 >= arrayList2.size()) {
                    this.f24039d = f11;
                    this.e = f7;
                    this.f24040f = C2116e.c(arrayList);
                    return;
                }
                C2114c c2114c = (C2114c) arrayList2.get(i6);
                int i14 = c2114c.f18361o;
                int i15 = c2114c.f18362p;
                ArrayList arrayList3 = new ArrayList(arrayList.size() + 1);
                arrayList3.addAll(arrayList);
                arrayList3.add(c2114c);
                int i16 = c2114c.f18363q;
                C2116e c2116e = this.g;
                boolean z6 = this.f24038c;
                boolean[][] zArr = this.f24037b;
                if (i16 <= 1 && c2114c.f18364r <= 1) {
                    int i17 = Integer.MAX_VALUE;
                    int i18 = 0;
                    int i19 = Integer.MAX_VALUE;
                    int i20 = Integer.MAX_VALUE;
                    while (true) {
                        i10 = c2116e.f24050k;
                        z5 = z6;
                        i11 = c2116e.f24049j;
                        if (i18 >= i10) {
                            break;
                        }
                        int i21 = i20;
                        int i22 = i17;
                        int i23 = 0;
                        while (i23 < i11) {
                            if (!zArr[i23][i18]) {
                                if (z5) {
                                    i12 = i23;
                                    i13 = 0;
                                } else {
                                    i12 = i23;
                                    int i24 = c2114c.f18361o - i12;
                                    int i25 = i24 * i24;
                                    int i26 = c2114c.f18362p - i18;
                                    i13 = (i26 * i26) + i25;
                                }
                                if (i13 < i21) {
                                    i21 = i13;
                                    i19 = i18;
                                    i22 = i12;
                                }
                            } else {
                                i12 = i23;
                            }
                            i23 = i12 + 1;
                        }
                        i18++;
                        i17 = i22;
                        z6 = z5;
                        i20 = i21;
                    }
                    if (i17 < i11 && i19 < i10) {
                        if (i17 != i14) {
                            c2114c.f18361o = i17;
                            f10 = f7 + 1.0f;
                        } else {
                            f10 = f7;
                        }
                        if (i19 != i15) {
                            c2114c.f18362p = i19;
                            f10 += 1.0f;
                        }
                        if (z5) {
                            f10 = f7;
                        }
                        C2116e.f(zArr, c2114c, true);
                        int i27 = i6 + 1;
                        a(i27, f11, f10, arrayList3);
                        C2116e.f(zArr, c2114c, false);
                        c2114c.f18361o = i14;
                        c2114c.f18362p = i15;
                        if (i27 < arrayList2.size()) {
                            float f13 = ((C2114c) arrayList2.get(i27)).f24035B;
                            float f14 = c2114c.f24035B;
                            if (f13 >= f14 && !z5) {
                                a(i27, f11 + f14, f7, arrayList);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    for (int i28 = i6 + 1; i28 < arrayList2.size(); i28++) {
                        f11 += ((C2114c) arrayList2.get(i28)).f24035B;
                    }
                    a(arrayList2.size(), f11 + c2114c.f24035B, f7, arrayList);
                    return;
                }
                int i29 = c2114c.f18364r;
                int i30 = 0;
                while (i30 < c2116e.f24050k) {
                    int i31 = 0;
                    while (i31 < c2116e.f24049j) {
                        if (i31 != i14) {
                            c2114c.f18361o = i31;
                            f8 = f7 + 1.0f;
                        } else {
                            f8 = f7;
                        }
                        if (i30 != i15) {
                            c2114c.f18362p = i30;
                            f8 += 1.0f;
                        }
                        if (z6) {
                            f8 = f7;
                        }
                        int i32 = i30;
                        int i33 = i29;
                        int i34 = i16;
                        boolean[][] zArr2 = zArr;
                        C2116e c2116e2 = c2116e;
                        if (C2116e.a(c2116e, this.f24037b, i31, i32, i34, i33)) {
                            C2116e.f(zArr2, c2114c, true);
                            a(i6 + 1, f11, f8, arrayList3);
                            C2116e.f(zArr2, c2114c, false);
                        }
                        if (i34 > c2114c.f18365s) {
                            int i35 = i34 - 1;
                            int i36 = i31;
                            i7 = i34;
                            f9 = f8;
                            i31 = i36;
                            i8 = i33;
                            if (C2116e.a(this.g, this.f24037b, i36, i32, i35, i33)) {
                                c2114c.f18363q--;
                                C2116e.f(zArr2, c2114c, true);
                                a(i6 + 1, f11, f9 + 1.0f, arrayList3);
                                C2116e.f(zArr2, c2114c, false);
                                c2114c.f18363q++;
                            }
                        } else {
                            f9 = f8;
                            i7 = i34;
                            i8 = i33;
                        }
                        if (i8 > c2114c.f18366t) {
                            i9 = i7;
                            if (C2116e.a(this.g, this.f24037b, i31, i32, i7, i8 - 1)) {
                                c2114c.f18364r--;
                                C2116e.f(zArr2, c2114c, true);
                                a(i6 + 1, f11, f9 + 1.0f, arrayList3);
                                C2116e.f(zArr2, c2114c, false);
                                c2114c.f18364r++;
                            }
                        } else {
                            i9 = i7;
                        }
                        if (i8 > c2114c.f18366t && i9 > c2114c.f18365s) {
                            if (C2116e.a(this.g, this.f24037b, i31, i32, i9 - 1, i8 - 1)) {
                                c2114c.f18363q--;
                                c2114c.f18364r--;
                                C2116e.f(zArr2, c2114c, true);
                                a(i6 + 1, f11, f9 + 2.0f, arrayList3);
                                C2116e.f(zArr2, c2114c, false);
                                c2114c.f18363q++;
                                c2114c.f18364r++;
                            }
                        }
                        c2114c.f18361o = i14;
                        c2114c.f18362p = i15;
                        i31++;
                        zArr = zArr2;
                        i29 = i8;
                        i16 = i9;
                        i30 = i32;
                        c2116e = c2116e2;
                    }
                    i30++;
                    i29 = i29;
                    c2116e = c2116e;
                }
                a(i6 + 1, f11 + c2114c.f24035B, f7, arrayList);
            }
        }
    }
}
