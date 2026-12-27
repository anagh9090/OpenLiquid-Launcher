package com.google.android.gms.internal.ads;

import O.C0083p;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.i0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0761i0 implements F {

    /* renamed from: d, reason: collision with root package name */
    public final C1110q f12426d;
    public int e;
    public C0803j0 g;

    /* renamed from: j, reason: collision with root package name */
    public long f12430j;

    /* renamed from: k, reason: collision with root package name */
    public C0891l0 f12431k;

    /* renamed from: o, reason: collision with root package name */
    public int f12435o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f12436p;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f12425c = true;

    /* renamed from: a, reason: collision with root package name */
    public final C0660fo f12423a = new C0660fo(12);

    /* renamed from: b, reason: collision with root package name */
    public final C0083p f12424b = new Object();

    /* renamed from: f, reason: collision with root package name */
    public H f12427f = new C1110q(13);

    /* renamed from: i, reason: collision with root package name */
    public C0891l0[] f12429i = new C0891l0[0];

    /* renamed from: m, reason: collision with root package name */
    public long f12433m = -1;

    /* renamed from: n, reason: collision with root package name */
    public long f12434n = -1;

    /* renamed from: l, reason: collision with root package name */
    public int f12432l = -1;

    /* renamed from: h, reason: collision with root package name */
    public long f12428h = -9223372036854775807L;

    /* JADX WARN: Type inference failed for: r3v3, types: [O.p, java.lang.Object] */
    public C0761i0(C1110q c1110q) {
        this.f12426d = c1110q;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void c() {
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void e(long j6, long j7) {
        this.f12430j = -1L;
        this.f12431k = null;
        int i6 = 0;
        for (C0891l0 c0891l0 : this.f12429i) {
            if (c0891l0.f12872j == 0) {
                c0891l0.f12870h = 0;
            } else {
                c0891l0.f12870h = c0891l0.f12874l[AbstractC1230sp.l(c0891l0.f12873k, j6, true)];
            }
        }
        if (j6 == 0) {
            if (this.f12429i.length != 0) {
                i6 = 3;
            }
            this.e = i6;
            return;
        }
        this.e = 6;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final /* synthetic */ F f() {
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0033 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x039f  */
    @Override // com.google.android.gms.internal.ads.F
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int h(G g, J j6) {
        boolean z5;
        int i6;
        C0891l0 c0891l0;
        C0891l0 c0891l02;
        boolean z6;
        int i7;
        long j7 = this.f12430j;
        if (j7 != -1) {
            long j8 = ((B) g).f7257n;
            if (j7 >= j8 && j7 <= 262144 + j8) {
                ((B) g).h((int) (j7 - j8));
            } else {
                j6.f8804k = j7;
                z5 = true;
                this.f12430j = -1L;
                if (!z5) {
                    return 1;
                }
                int i8 = this.e;
                C0891l0 c0891l03 = null;
                int i9 = 12;
                if (i8 != 0) {
                    C0083p c0083p = this.f12424b;
                    C0660fo c0660fo = this.f12423a;
                    if (i8 != 1) {
                        if (i8 != 2) {
                            long j9 = 0;
                            if (i8 != 3) {
                                if (i8 != 4) {
                                    if (i8 != 5) {
                                        if (((B) g).f7257n >= this.f12434n) {
                                            return -1;
                                        }
                                        C0891l0 c0891l04 = this.f12431k;
                                        if (c0891l04 != null) {
                                            int i10 = c0891l04.g;
                                            InterfaceC0455b0 interfaceC0455b0 = c0891l04.f12865a;
                                            int d6 = i10 - interfaceC0455b0.d(g, i10, false);
                                            c0891l04.g = d6;
                                            if (d6 == 0) {
                                                z6 = true;
                                            } else {
                                                z6 = false;
                                            }
                                            if (z6) {
                                                if (c0891l04.f12869f > 0) {
                                                    int i11 = c0891l04.f12870h;
                                                    long j10 = (c0891l04.f12868d * i11) / c0891l04.e;
                                                    if (Arrays.binarySearch(c0891l04.f12874l, i11) >= 0) {
                                                        i7 = 1;
                                                    } else {
                                                        i7 = 0;
                                                    }
                                                    interfaceC0455b0.e(j10, i7, c0891l04.f12869f, 0, null);
                                                }
                                                c0891l04.f12870h++;
                                            }
                                            if (!z6) {
                                                return 0;
                                            }
                                            this.f12431k = null;
                                            return 0;
                                        }
                                        B b2 = (B) g;
                                        if ((b2.f7257n & 1) == 1) {
                                            ((B) g).h(1);
                                        }
                                        B b6 = (B) g;
                                        b6.D(c0660fo.f12171a, 0, 12, false);
                                        c0660fo.i(0);
                                        int q5 = c0660fo.q();
                                        if (q5 == 1414744396) {
                                            c0660fo.i(8);
                                            if (c0660fo.q() != 1769369453) {
                                                i9 = 8;
                                            }
                                            b6.h(i9);
                                            b2.f7259p = 0;
                                            return 0;
                                        }
                                        int q6 = c0660fo.q();
                                        if (q5 == 1263424842) {
                                            this.f12430j = b2.f7257n + q6 + 8;
                                            return 0;
                                        }
                                        b6.h(8);
                                        b2.f7259p = 0;
                                        for (C0891l0 c0891l05 : this.f12429i) {
                                            if (c0891l05.f12866b == q5 || c0891l05.f12867c == q5) {
                                                c0891l03 = c0891l05;
                                                break;
                                            }
                                        }
                                        if (c0891l03 == null) {
                                            this.f12430j = b2.f7257n + q6;
                                            return 0;
                                        }
                                        c0891l03.f12869f = q6;
                                        c0891l03.g = q6;
                                        this.f12431k = c0891l03;
                                        return 0;
                                    }
                                    C0660fo c0660fo2 = new C0660fo(this.f12435o);
                                    ((B) g).C(c0660fo2.f12171a, 0, this.f12435o, false);
                                    if (c0660fo2.n() >= 16) {
                                        int i12 = c0660fo2.f12172b;
                                        c0660fo2.j(8);
                                        long q7 = c0660fo2.q();
                                        long j11 = this.f12433m;
                                        if (q7 <= j11) {
                                            j9 = j11 + 8;
                                        }
                                        c0660fo2.i(i12);
                                    }
                                    while (c0660fo2.n() >= 16) {
                                        int q8 = c0660fo2.q();
                                        int q9 = c0660fo2.q();
                                        long q10 = c0660fo2.q() + j9;
                                        c0660fo2.q();
                                        C0891l0[] c0891l0Arr = this.f12429i;
                                        int length = c0891l0Arr.length;
                                        int i13 = 0;
                                        while (true) {
                                            if (i13 < length) {
                                                c0891l02 = c0891l0Arr[i13];
                                                if (c0891l02.f12866b == q8 || c0891l02.f12867c == q8) {
                                                    break;
                                                }
                                                i13++;
                                            } else {
                                                c0891l02 = null;
                                                break;
                                            }
                                        }
                                        if (c0891l02 != null) {
                                            if ((q9 & 16) == 16) {
                                                if (c0891l02.f12872j == c0891l02.f12874l.length) {
                                                    long[] jArr = c0891l02.f12873k;
                                                    c0891l02.f12873k = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                                                    int[] iArr = c0891l02.f12874l;
                                                    c0891l02.f12874l = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
                                                }
                                                long[] jArr2 = c0891l02.f12873k;
                                                int i14 = c0891l02.f12872j;
                                                jArr2[i14] = q10;
                                                c0891l02.f12874l[i14] = c0891l02.f12871i;
                                                c0891l02.f12872j = i14 + 1;
                                            }
                                            c0891l02.f12871i++;
                                        }
                                    }
                                    for (C0891l0 c0891l06 : this.f12429i) {
                                        c0891l06.f12873k = Arrays.copyOf(c0891l06.f12873k, c0891l06.f12872j);
                                        c0891l06.f12874l = Arrays.copyOf(c0891l06.f12874l, c0891l06.f12872j);
                                    }
                                    this.f12436p = true;
                                    this.f12427f.t(new M(this, this.f12428h, 2));
                                    this.e = 6;
                                    this.f12430j = this.f12433m;
                                    return 0;
                                }
                                ((B) g).C(c0660fo.f12171a, 0, 8, false);
                                c0660fo.i(0);
                                int q11 = c0660fo.q();
                                int q12 = c0660fo.q();
                                if (q11 == 829973609) {
                                    this.e = 5;
                                    this.f12435o = q12;
                                    return 0;
                                }
                                this.f12430j = ((B) g).f7257n + q12;
                                return 0;
                            }
                            long j12 = this.f12433m;
                            if (j12 != -1 && ((B) g).f7257n != j12) {
                                this.f12430j = j12;
                                return 0;
                            }
                            ((B) g).D(c0660fo.f12171a, 0, 12, false);
                            ((B) g).f7259p = 0;
                            c0660fo.i(0);
                            c0083p.getClass();
                            c0083p.f2280a = c0660fo.q();
                            c0083p.f2281b = c0660fo.q();
                            int q13 = c0660fo.q();
                            int i15 = c0083p.f2280a;
                            if (i15 == 1179011410) {
                                ((B) g).h(12);
                                return 0;
                            }
                            if (i15 == 1414744396 && q13 == 1769369453) {
                                B b7 = (B) g;
                                long j13 = b7.f7257n;
                                this.f12433m = j13;
                                long j14 = j13 + c0083p.f2281b + 8;
                                this.f12434n = j14;
                                if (!this.f12436p) {
                                    C0803j0 c0803j0 = this.g;
                                    c0803j0.getClass();
                                    if ((c0803j0.f12577b & 16) != 16) {
                                        this.f12427f.t(new M(this.f12428h, 0L));
                                        this.f12436p = true;
                                    } else {
                                        this.e = 4;
                                        this.f12430j = j14;
                                        return 0;
                                    }
                                }
                                this.f12430j = b7.f7257n + 12;
                                this.e = 6;
                                return 0;
                            }
                            this.f12430j = ((B) g).f7257n + c0083p.f2281b + 8;
                            return 0;
                        }
                        int i16 = this.f12432l - 4;
                        C0660fo c0660fo3 = new C0660fo(i16);
                        ((B) g).C(c0660fo3.f12171a, 0, i16, false);
                        C0935m0 c6 = C0935m0.c(1819436136, c0660fo3);
                        int i17 = c6.f13059b;
                        if (i17 == 1819436136) {
                            C0803j0 c0803j02 = (C0803j0) c6.a(C0803j0.class);
                            if (c0803j02 != null) {
                                this.g = c0803j02;
                                this.f12428h = c0803j02.f12578c * c0803j02.f12576a;
                                ArrayList arrayList = new ArrayList();
                                Iu iu = c6.f13058a;
                                int i18 = iu.f8797n;
                                int i19 = 0;
                                for (int i20 = 0; i20 < i18; i20++) {
                                    InterfaceC0717h0 interfaceC0717h0 = (InterfaceC0717h0) iu.get(i20);
                                    if (interfaceC0717h0.b() == 1819440243) {
                                        C0935m0 c0935m0 = (C0935m0) interfaceC0717h0;
                                        int i21 = i19 + 1;
                                        C0847k0 c0847k0 = (C0847k0) c0935m0.a(C0847k0.class);
                                        C0979n0 c0979n0 = (C0979n0) c0935m0.a(C0979n0.class);
                                        if (c0847k0 == null) {
                                            AbstractC0821jb.x("Missing Stream Header");
                                        } else if (c0979n0 == null) {
                                            AbstractC0821jb.x("Missing Stream Format");
                                        } else {
                                            i6 = i21;
                                            long w5 = AbstractC1230sp.w(c0847k0.f12738d, c0847k0.f12736b * 1000000, c0847k0.f12737c, RoundingMode.FLOOR);
                                            A0 a02 = c0979n0.f13213a;
                                            S s4 = new S(a02);
                                            s4.a(i19);
                                            int i22 = c0847k0.e;
                                            if (i22 != 0) {
                                                s4.f10053m = i22;
                                            }
                                            C1023o0 c1023o0 = (C1023o0) c0935m0.a(C1023o0.class);
                                            if (c1023o0 != null) {
                                                s4.f10044b = c1023o0.f13328a;
                                            }
                                            int b8 = AbstractC0734ha.b(a02.f7130m);
                                            if (b8 != 1) {
                                                if (b8 == 2) {
                                                    b8 = 2;
                                                }
                                                c0891l0 = null;
                                                if (c0891l0 != null) {
                                                    arrayList.add(c0891l0);
                                                }
                                                i19 = i6;
                                            }
                                            InterfaceC0455b0 r5 = this.f12427f.r(i19, b8);
                                            r5.c(new A0(s4));
                                            c0891l0 = new C0891l0(i19, b8, w5, c0847k0.f12738d, r5);
                                            this.f12428h = w5;
                                            if (c0891l0 != null) {
                                            }
                                            i19 = i6;
                                        }
                                        i6 = i21;
                                        c0891l0 = null;
                                        if (c0891l0 != null) {
                                        }
                                        i19 = i6;
                                    }
                                }
                                this.f12429i = (C0891l0[]) arrayList.toArray(new C0891l0[0]);
                                this.f12427f.q();
                                this.e = 3;
                                return 0;
                            }
                            throw C1303ua.a(null, "AviHeader not found");
                        }
                        throw C1303ua.a(null, "Unexpected header list type " + i17);
                    }
                    ((B) g).C(c0660fo.f12171a, 0, 12, false);
                    c0660fo.i(0);
                    c0083p.getClass();
                    c0083p.f2280a = c0660fo.q();
                    c0083p.f2281b = c0660fo.q();
                    int i23 = c0083p.f2280a;
                    if (i23 == 1414744396) {
                        int q14 = c0660fo.q();
                        if (q14 == 1819436136) {
                            this.f12432l = c0083p.f2281b;
                            this.e = 2;
                            return 0;
                        }
                        throw C1303ua.a(null, "hdrl expected, found: " + q14);
                    }
                    throw C1303ua.a(null, "LIST expected, found: " + i23);
                }
                if (k(g)) {
                    ((B) g).h(12);
                    this.e = 1;
                    return 0;
                }
                throw C1303ua.a(null, "AVI Header List not found");
            }
        }
        z5 = false;
        this.f12430j = -1L;
        if (!z5) {
        }
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void i(H h6) {
        this.e = 0;
        if (this.f12425c) {
            h6 = new Qq(h6, this.f12426d);
        }
        this.f12427f = h6;
        this.f12430j = -1L;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final List j() {
        C1104pu c1104pu = AbstractC1191ru.f14031l;
        return Iu.f8795o;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final boolean k(G g) {
        C0660fo c0660fo = this.f12423a;
        ((B) g).D(c0660fo.f12171a, 0, 12, false);
        c0660fo.i(0);
        if (c0660fo.q() == 1179011410) {
            c0660fo.j(4);
            if (c0660fo.q() == 541677121) {
                return true;
            }
        }
        return false;
    }
}
