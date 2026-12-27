package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class S1 extends R1 {

    /* renamed from: n, reason: collision with root package name */
    public C1039oG f10069n;

    /* renamed from: o, reason: collision with root package name */
    public int f10070o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f10071p;

    /* renamed from: q, reason: collision with root package name */
    public C0629f0 f10072q;

    /* renamed from: r, reason: collision with root package name */
    public C0922lo f10073r;

    @Override // com.google.android.gms.internal.ads.R1
    public final long a(C0660fo c0660fo) {
        int i6;
        int i7 = 0;
        byte b2 = c0660fo.f12171a[0];
        if ((b2 & 1) == 1) {
            return -1L;
        }
        C1039oG c1039oG = this.f10069n;
        K.w(c1039oG);
        boolean z5 = ((C0585e0[]) c1039oG.f13370o)[(b2 >> 1) & (255 >>> (8 - c1039oG.f13366k))].f11932l;
        C0629f0 c0629f0 = (C0629f0) c1039oG.f13367l;
        if (!z5) {
            i6 = c0629f0.f12089f;
        } else {
            i6 = c0629f0.g;
        }
        if (this.f10071p) {
            i7 = (this.f10070o + i6) / 4;
        }
        byte[] bArr = c0660fo.f12171a;
        int length = bArr.length;
        int i8 = c0660fo.f12173c + 4;
        if (length < i8) {
            byte[] copyOf = Arrays.copyOf(bArr, i8);
            c0660fo.g(copyOf.length, copyOf);
        } else {
            c0660fo.h(i8);
        }
        long j6 = i7;
        byte[] bArr2 = c0660fo.f12171a;
        int i9 = c0660fo.f12173c;
        bArr2[i9 - 4] = (byte) (j6 & 255);
        bArr2[i9 - 3] = (byte) ((j6 >>> 8) & 255);
        bArr2[i9 - 2] = (byte) ((j6 >>> 16) & 255);
        bArr2[i9 - 1] = (byte) ((j6 >>> 24) & 255);
        this.f10071p = true;
        this.f10070o = i6;
        return j6;
    }

    @Override // com.google.android.gms.internal.ads.R1
    public final void b(boolean z5) {
        super.b(z5);
        if (z5) {
            this.f10069n = null;
            this.f10072q = null;
            this.f10073r = null;
        }
        this.f10070o = 0;
        this.f10071p = false;
    }

    /* JADX WARN: Type inference failed for: r1v48, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r9v32, types: [java.lang.Object, com.google.android.gms.internal.ads.f0] */
    @Override // com.google.android.gms.internal.ads.R1
    public final boolean c(C0660fo c0660fo, long j6, C0339Ob c0339Ob) {
        C1039oG c1039oG;
        int i6;
        C0629f0 c0629f0;
        int i7;
        int i8;
        C0629f0 c0629f02;
        long j7;
        int i9;
        if (this.f10069n != null) {
            ((A0) c0339Ob.f9613l).getClass();
            return false;
        }
        C0629f0 c0629f03 = this.f10072q;
        int i10 = 1;
        int i11 = 4;
        if (c0629f03 == null) {
            L.V(1, c0660fo, false);
            c0660fo.r();
            int u4 = c0660fo.u();
            int r5 = c0660fo.r();
            int q5 = c0660fo.q();
            if (q5 <= 0) {
                q5 = -1;
            }
            int q6 = c0660fo.q();
            if (q6 <= 0) {
                i9 = -1;
            } else {
                i9 = q6;
            }
            c0660fo.q();
            int u5 = c0660fo.u();
            int pow = (int) Math.pow(2.0d, u5 & 15);
            int pow2 = (int) Math.pow(2.0d, (u5 & 240) >> 4);
            c0660fo.u();
            ?? copyOf = Arrays.copyOf(c0660fo.f12171a, c0660fo.f12173c);
            ?? obj = new Object();
            obj.f12086b = u4;
            obj.f12087c = r5;
            obj.f12088d = q5;
            obj.e = i9;
            obj.f12089f = pow;
            obj.g = pow2;
            obj.f12085a = copyOf;
            this.f10072q = obj;
        } else {
            C0922lo c0922lo = this.f10073r;
            if (c0922lo == null) {
                this.f10073r = L.N(c0660fo, true, true);
            } else {
                int i12 = c0660fo.f12173c;
                byte[] bArr = new byte[i12];
                System.arraycopy(c0660fo.f12171a, 0, bArr, 0, i12);
                int i13 = 5;
                L.V(5, c0660fo, false);
                int u6 = c0660fo.u() + 1;
                C0542d0 c0542d0 = new C0542d0(c0660fo.f12171a);
                c0542d0.e(c0660fo.f12172b * 8);
                int i14 = 0;
                while (true) {
                    int i15 = 2;
                    int i16 = 16;
                    if (i14 < u6) {
                        if (c0542d0.d(24) == 5653314) {
                            int d6 = c0542d0.d(16);
                            int d7 = c0542d0.d(24);
                            if (!c0542d0.h()) {
                                boolean h6 = c0542d0.h();
                                for (int i17 = 0; i17 < d7; i17++) {
                                    if (h6) {
                                        if (c0542d0.h()) {
                                            c0542d0.e(5);
                                        }
                                    } else {
                                        c0542d0.e(5);
                                    }
                                }
                            } else {
                                c0542d0.e(5);
                                for (int i18 = 0; i18 < d7; i18 += c0542d0.d(L.c(d7 - i18))) {
                                }
                            }
                            int d8 = c0542d0.d(i11);
                            if (d8 <= 2) {
                                if (d8 != 1) {
                                    if (d8 != 2) {
                                        c0629f02 = c0629f03;
                                        i14++;
                                        c0629f03 = c0629f02;
                                        i11 = 4;
                                    }
                                } else {
                                    i15 = d8;
                                }
                                c0542d0.e(32);
                                c0542d0.e(32);
                                int d9 = c0542d0.d(i11) + 1;
                                c0542d0.e(1);
                                if (i15 == 1) {
                                    if (d6 != 0) {
                                        c0629f02 = c0629f03;
                                        j7 = (long) Math.floor(Math.pow(d7, 1.0d / d6));
                                    } else {
                                        c0629f02 = c0629f03;
                                        j7 = 0;
                                    }
                                } else {
                                    c0629f02 = c0629f03;
                                    j7 = d6 * d7;
                                }
                                c0542d0.e((int) (j7 * d9));
                                i14++;
                                c0629f03 = c0629f02;
                                i11 = 4;
                            } else {
                                throw C1303ua.a(null, "lookup type greater than 2 not decodable: " + d8);
                            }
                        } else {
                            throw C1303ua.a(null, "expected code book to start with [0x56, 0x43, 0x42] at " + ((c0542d0.f11682d * 8) + c0542d0.e));
                        }
                    } else {
                        C0629f0 c0629f04 = c0629f03;
                        int i19 = 6;
                        int d10 = c0542d0.d(6) + 1;
                        for (int i20 = 0; i20 < d10; i20++) {
                            if (c0542d0.d(16) != 0) {
                                throw C1303ua.a(null, "placeholder of time domain transforms not zeroed out");
                            }
                        }
                        int d11 = c0542d0.d(6) + 1;
                        int i21 = 0;
                        while (true) {
                            int i22 = 3;
                            if (i21 < d11) {
                                int d12 = c0542d0.d(i16);
                                if (d12 != 0) {
                                    if (d12 == i10) {
                                        int d13 = c0542d0.d(i13);
                                        int[] iArr = new int[d13];
                                        int i23 = -1;
                                        for (int i24 = 0; i24 < d13; i24++) {
                                            int d14 = c0542d0.d(4);
                                            iArr[i24] = d14;
                                            if (d14 > i23) {
                                                i23 = d14;
                                            }
                                        }
                                        int i25 = i23 + 1;
                                        int[] iArr2 = new int[i25];
                                        int i26 = 0;
                                        while (i26 < i25) {
                                            iArr2[i26] = c0542d0.d(i22) + 1;
                                            int d15 = c0542d0.d(i15);
                                            if (d15 > 0) {
                                                i8 = 8;
                                                c0542d0.e(8);
                                            } else {
                                                i8 = 8;
                                            }
                                            int i27 = 0;
                                            while (i27 < (1 << d15)) {
                                                c0542d0.e(i8);
                                                i27++;
                                                i8 = 8;
                                            }
                                            i26++;
                                            i15 = 2;
                                            i22 = 3;
                                        }
                                        c0542d0.e(i15);
                                        int d16 = c0542d0.d(4);
                                        int i28 = 0;
                                        int i29 = 0;
                                        for (int i30 = 0; i30 < d13; i30++) {
                                            i28 += iArr2[iArr[i30]];
                                            while (i29 < i28) {
                                                c0542d0.e(d16);
                                                i29++;
                                            }
                                        }
                                    } else {
                                        throw C1303ua.a(null, "floor type greater than 1 not decodable: " + d12);
                                    }
                                } else {
                                    int i31 = 8;
                                    c0542d0.e(8);
                                    c0542d0.e(16);
                                    c0542d0.e(16);
                                    c0542d0.e(6);
                                    c0542d0.e(8);
                                    int d17 = c0542d0.d(4) + 1;
                                    int i32 = 0;
                                    while (i32 < d17) {
                                        c0542d0.e(i31);
                                        i32++;
                                        i31 = 8;
                                    }
                                }
                                i21++;
                                i19 = 6;
                                i15 = 2;
                                i16 = 16;
                                i13 = 5;
                                i10 = 1;
                            } else {
                                int d18 = c0542d0.d(i19) + 1;
                                int i33 = 0;
                                while (i33 < d18) {
                                    if (c0542d0.d(16) <= 2) {
                                        c0542d0.e(24);
                                        c0542d0.e(24);
                                        c0542d0.e(24);
                                        int d19 = c0542d0.d(i19) + 1;
                                        int i34 = 8;
                                        c0542d0.e(8);
                                        int[] iArr3 = new int[d19];
                                        for (int i35 = 0; i35 < d19; i35++) {
                                            int d20 = c0542d0.d(3);
                                            if (c0542d0.h()) {
                                                i7 = c0542d0.d(5);
                                            } else {
                                                i7 = 0;
                                            }
                                            iArr3[i35] = (i7 * 8) + d20;
                                        }
                                        int i36 = 0;
                                        while (i36 < d19) {
                                            int i37 = 0;
                                            while (i37 < i34) {
                                                if ((iArr3[i36] & (1 << i37)) != 0) {
                                                    c0542d0.e(i34);
                                                }
                                                i37++;
                                                i34 = 8;
                                            }
                                            i36++;
                                            i34 = 8;
                                        }
                                        i33++;
                                        i19 = 6;
                                    } else {
                                        throw C1303ua.a(null, "residueType greater than 2 is not decodable");
                                    }
                                }
                                int d21 = c0542d0.d(i19) + 1;
                                int i38 = 0;
                                while (i38 < d21) {
                                    int d22 = c0542d0.d(16);
                                    if (d22 != 0) {
                                        AbstractC0821jb.p("mapping type other than 0 not supported: " + d22);
                                        c0629f0 = c0629f04;
                                    } else {
                                        if (c0542d0.h()) {
                                            i6 = c0542d0.d(4) + 1;
                                        } else {
                                            i6 = 1;
                                        }
                                        boolean h7 = c0542d0.h();
                                        c0629f0 = c0629f04;
                                        int i39 = c0629f0.f12086b;
                                        if (h7) {
                                            int d23 = c0542d0.d(8) + 1;
                                            for (int i40 = 0; i40 < d23; i40++) {
                                                int i41 = i39 - 1;
                                                c0542d0.e(L.c(i41));
                                                c0542d0.e(L.c(i41));
                                            }
                                        }
                                        if (c0542d0.d(2) == 0) {
                                            if (i6 > 1) {
                                                for (int i42 = 0; i42 < i39; i42++) {
                                                    c0542d0.e(4);
                                                }
                                            }
                                            for (int i43 = 0; i43 < i6; i43++) {
                                                c0542d0.e(8);
                                                c0542d0.e(8);
                                                c0542d0.e(8);
                                            }
                                        } else {
                                            throw C1303ua.a(null, "to reserved bits must be zero after mapping coupling steps");
                                        }
                                    }
                                    i38++;
                                    c0629f04 = c0629f0;
                                }
                                C0629f0 c0629f05 = c0629f04;
                                int d24 = c0542d0.d(6);
                                int i44 = d24 + 1;
                                C0585e0[] c0585e0Arr = new C0585e0[i44];
                                for (int i45 = 0; i45 < i44; i45++) {
                                    boolean h8 = c0542d0.h();
                                    c0542d0.d(16);
                                    c0542d0.d(16);
                                    c0542d0.d(8);
                                    c0585e0Arr[i45] = new C0585e0(0, h8);
                                }
                                if (c0542d0.h()) {
                                    c1039oG = new C1039oG(c0629f05, c0922lo, bArr, c0585e0Arr, L.c(d24));
                                } else {
                                    throw C1303ua.a(null, "framing bit after modes not set as expected");
                                }
                            }
                        }
                    }
                }
            }
        }
        c1039oG = null;
        this.f10069n = c1039oG;
        if (c1039oG == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        C0629f0 c0629f06 = (C0629f0) c1039oG.f13367l;
        arrayList.add((byte[]) c0629f06.f12085a);
        arrayList.add((byte[]) c1039oG.f13369n);
        C1471y9 B5 = L.B(AbstractC1191ru.n((String[]) ((C0922lo) c1039oG.f13368m).f13024l));
        S s4 = new S();
        s4.b("audio/vorbis");
        s4.g = c0629f06.e;
        s4.f10048h = c0629f06.f12088d;
        s4.f10065y = c0629f06.f12086b;
        s4.f10066z = c0629f06.f12087c;
        s4.f10054n = arrayList;
        s4.f10050j = B5;
        c0339Ob.f9613l = new A0(s4);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.R1
    public final void d(long j6) {
        boolean z5;
        this.g = j6;
        int i6 = 0;
        if (j6 != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.f10071p = z5;
        C0629f0 c0629f0 = this.f10072q;
        if (c0629f0 != null) {
            i6 = c0629f0.f12089f;
        }
        this.f10070o = i6;
    }
}
