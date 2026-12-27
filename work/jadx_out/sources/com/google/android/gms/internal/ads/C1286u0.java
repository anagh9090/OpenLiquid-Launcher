package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.u0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1286u0 implements F {

    /* renamed from: a, reason: collision with root package name */
    public final C0660fo f14386a = new C0660fo(4);

    /* renamed from: b, reason: collision with root package name */
    public final C0660fo f14387b = new C0660fo(9);

    /* renamed from: c, reason: collision with root package name */
    public final C0660fo f14388c = new C0660fo(11);

    /* renamed from: d, reason: collision with root package name */
    public final C0660fo f14389d = new C0660fo();
    public final C1330v0 e;

    /* renamed from: f, reason: collision with root package name */
    public H f14390f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f14391h;

    /* renamed from: i, reason: collision with root package name */
    public long f14392i;

    /* renamed from: j, reason: collision with root package name */
    public int f14393j;

    /* renamed from: k, reason: collision with root package name */
    public int f14394k;

    /* renamed from: l, reason: collision with root package name */
    public int f14395l;

    /* renamed from: m, reason: collision with root package name */
    public long f14396m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f14397n;

    /* renamed from: o, reason: collision with root package name */
    public C1242t0 f14398o;

    /* renamed from: p, reason: collision with root package name */
    public C1418x0 f14399p;

    /* JADX WARN: Type inference failed for: r0v4, types: [com.google.android.gms.internal.ads.xB, com.google.android.gms.internal.ads.v0] */
    public C1286u0() {
        ?? abstractC1429xB = new AbstractC1429xB(new E());
        abstractC1429xB.f14923m = -9223372036854775807L;
        abstractC1429xB.f14924n = new long[0];
        abstractC1429xB.f14925o = new long[0];
        this.e = abstractC1429xB;
        this.g = 1;
    }

    public final C0660fo a(B b2) {
        int i6 = this.f14395l;
        C0660fo c0660fo = this.f14389d;
        byte[] bArr = c0660fo.f12171a;
        if (i6 > bArr.length) {
            int length = bArr.length;
            c0660fo.g(0, new byte[Math.max(length + length, i6)]);
        } else {
            c0660fo.i(0);
        }
        c0660fo.h(this.f14395l);
        b2.C(c0660fo.f12171a, 0, this.f14395l, false);
        return c0660fo;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void c() {
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void e(long j6, long j7) {
        if (j6 == 0) {
            this.g = 1;
            this.f14391h = false;
        } else {
            this.g = 3;
        }
        this.f14393j = 0;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final /* synthetic */ F f() {
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0389 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x03a2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v48, types: [com.google.android.gms.internal.ads.t0, com.google.android.gms.internal.ads.xB] */
    @Override // com.google.android.gms.internal.ads.F
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int h(G g, J j6) {
        long j7;
        int i6;
        long j8;
        boolean z5;
        boolean z6;
        boolean z7;
        int i7;
        int i8;
        long j9;
        String str;
        K.w(this.f14390f);
        while (true) {
            int i9 = this.g;
            int i10 = 8;
            if (i9 != 1) {
                if (i9 != 2) {
                    if (i9 != 3) {
                        if (i9 == 4) {
                            boolean z8 = this.f14391h;
                            C1330v0 c1330v0 = this.e;
                            if (z8) {
                                j7 = this.f14392i + this.f14396m;
                            } else if (c1330v0.f14923m == -9223372036854775807L) {
                                j7 = 0;
                            } else {
                                j7 = this.f14396m;
                            }
                            long j10 = j7;
                            int i11 = this.f14394k;
                            if (i11 == 8) {
                                if (this.f14398o != null) {
                                    if (!this.f14397n) {
                                        this.f14390f.t(new M(-9223372036854775807L, 0L));
                                        this.f14397n = true;
                                    }
                                    C1242t0 c1242t0 = this.f14398o;
                                    C0660fo a6 = a((B) g);
                                    if (!c1242t0.f14184m) {
                                        int u4 = a6.u();
                                        int i12 = u4 >> 4;
                                        c1242t0.f14186o = i12;
                                        InterfaceC0455b0 interfaceC0455b0 = (InterfaceC0455b0) c1242t0.f15282k;
                                        if (i12 == 2) {
                                            int i13 = C1242t0.f14183p[(u4 >> 2) & 3];
                                            S s4 = new S();
                                            s4.b("audio/mpeg");
                                            s4.f10065y = 1;
                                            s4.f10066z = i13;
                                            interfaceC0455b0.c(new A0(s4));
                                            c1242t0.f14185n = true;
                                        } else if (i12 != 7 && i12 != 8) {
                                            if (i12 != 10) {
                                                throw new C1374w0(Up.j(i12, "Audio format not supported: "));
                                            }
                                        } else {
                                            S s5 = new S();
                                            if (i12 == 7) {
                                                str = "audio/g711-alaw";
                                            } else {
                                                str = "audio/g711-mlaw";
                                            }
                                            s5.b(str);
                                            s5.f10065y = 1;
                                            s5.f10066z = 8000;
                                            interfaceC0455b0.c(new A0(s5));
                                            c1242t0.f14185n = true;
                                        }
                                        c1242t0.f14184m = true;
                                    } else {
                                        a6.j(1);
                                    }
                                    int i14 = c1242t0.f14186o;
                                    InterfaceC0455b0 interfaceC0455b02 = (InterfaceC0455b0) c1242t0.f15282k;
                                    if (i14 == 2) {
                                        int n2 = a6.n();
                                        interfaceC0455b02.f(n2, a6);
                                        ((InterfaceC0455b0) c1242t0.f15282k).e(j10, 1, n2, 0, null);
                                        z5 = true;
                                        i6 = 0;
                                    } else {
                                        int u5 = a6.u();
                                        if (u5 != 0 || c1242t0.f14185n) {
                                            i6 = 0;
                                            if (c1242t0.f14186o != 10 || u5 == 1) {
                                                int n5 = a6.n();
                                                interfaceC0455b02.f(n5, a6);
                                                ((InterfaceC0455b0) c1242t0.f15282k).e(j10, 1, n5, 0, null);
                                                z5 = true;
                                            }
                                        } else {
                                            int n6 = a6.n();
                                            byte[] bArr = new byte[n6];
                                            a6.e(bArr, 0, n6);
                                            C1241t g5 = AbstractC0821jb.g(new C0542d0(n6, bArr), false);
                                            S s6 = new S();
                                            i6 = 0;
                                            s6.b("audio/mp4a-latm");
                                            s6.f10049i = g5.f14180a;
                                            s6.f10065y = g5.f14182c;
                                            s6.f10066z = g5.f14181b;
                                            s6.f10054n = Collections.singletonList(bArr);
                                            interfaceC0455b02.c(new A0(s6));
                                            c1242t0.f14185n = true;
                                        }
                                        z5 = false;
                                    }
                                    j8 = -9223372036854775807L;
                                    z6 = true;
                                    if (!this.f14391h && z5) {
                                        this.f14391h = true;
                                        if (c1330v0.f14923m != j8) {
                                            j9 = -this.f14396m;
                                        } else {
                                            j9 = 0;
                                        }
                                        this.f14392i = j9;
                                    }
                                    this.f14393j = 4;
                                    this.g = 2;
                                    if (!z6) {
                                        return i6;
                                    }
                                }
                            } else {
                                i10 = i11;
                            }
                            i6 = 0;
                            if (i10 == 9) {
                                if (this.f14399p != null) {
                                    if (!this.f14397n) {
                                        this.f14390f.t(new M(-9223372036854775807L, 0L));
                                        this.f14397n = true;
                                    }
                                    C1418x0 c1418x0 = this.f14399p;
                                    C0660fo a7 = a((B) g);
                                    c1418x0.getClass();
                                    int u6 = a7.u();
                                    int i15 = u6 >> 4;
                                    int i16 = u6 & 15;
                                    if (i16 == 7) {
                                        c1418x0.f15255r = i15;
                                        if (i15 != 5) {
                                            z7 = true;
                                        } else {
                                            z7 = false;
                                        }
                                        if (z7) {
                                            int u7 = a7.u();
                                            byte[] bArr2 = a7.f12171a;
                                            int i17 = a7.f12172b;
                                            int i18 = i17 + 1;
                                            a7.f12172b = i18;
                                            int i19 = bArr2[i17] & 255;
                                            int i20 = i17 + 2;
                                            a7.f12172b = i20;
                                            int i21 = bArr2[i18] & 255;
                                            a7.f12172b = i17 + 3;
                                            long j11 = (bArr2[i20] & 255) | ((i19 << 24) >> 8) | (i21 << 8);
                                            boolean z9 = true;
                                            InterfaceC0455b0 interfaceC0455b03 = (InterfaceC0455b0) c1418x0.f15282k;
                                            if (u7 == 0) {
                                                if (!c1418x0.f15253p) {
                                                    byte[] bArr3 = new byte[a7.n()];
                                                    C0660fo c0660fo = new C0660fo(bArr3);
                                                    a7.e(bArr3, 0, a7.n());
                                                    C1285u a8 = C1285u.a(c0660fo);
                                                    c1418x0.f15252o = a8.f14378b;
                                                    S s7 = new S();
                                                    s7.b("video/avc");
                                                    s7.f10049i = a8.f14385k;
                                                    s7.f10057q = a8.f14379c;
                                                    s7.f10058r = a8.f14380d;
                                                    s7.f10061u = a8.f14384j;
                                                    s7.f10054n = a8.f14377a;
                                                    interfaceC0455b03.c(new A0(s7));
                                                    c1418x0.f15253p = true;
                                                }
                                            } else if (u7 == 1 && c1418x0.f15253p) {
                                                if (c1418x0.f15255r == 1) {
                                                    i7 = 1;
                                                } else {
                                                    i7 = 0;
                                                }
                                                j8 = -9223372036854775807L;
                                                if (!c1418x0.f15254q) {
                                                    if (i7 != 0) {
                                                        i8 = 1;
                                                    }
                                                    z9 = false;
                                                    if (z9) {
                                                        z5 = true;
                                                        z6 = true;
                                                        if (!this.f14391h) {
                                                            this.f14391h = true;
                                                            if (c1330v0.f14923m != j8) {
                                                            }
                                                            this.f14392i = j9;
                                                        }
                                                        this.f14393j = 4;
                                                        this.g = 2;
                                                        if (!z6) {
                                                        }
                                                    }
                                                } else {
                                                    i8 = i7;
                                                }
                                                C0660fo c0660fo2 = c1418x0.f15251n;
                                                byte[] bArr4 = c0660fo2.f12171a;
                                                bArr4[0] = 0;
                                                bArr4[1] = 0;
                                                bArr4[2] = 0;
                                                int i22 = 4 - c1418x0.f15252o;
                                                int i23 = 0;
                                                while (a7.n() > 0) {
                                                    a7.e(c0660fo2.f12171a, i22, c1418x0.f15252o);
                                                    c0660fo2.i(0);
                                                    int x2 = c0660fo2.x();
                                                    C0660fo c0660fo3 = c1418x0.f15250m;
                                                    c0660fo3.i(0);
                                                    interfaceC0455b03.f(4, c0660fo3);
                                                    interfaceC0455b03.f(x2, a7);
                                                    i23 = i23 + 4 + x2;
                                                }
                                                ((InterfaceC0455b0) c1418x0.f15282k).e((j11 * 1000) + j10, i8, i23, 0, null);
                                                c1418x0.f15254q = true;
                                                if (z9) {
                                                }
                                            }
                                            j8 = -9223372036854775807L;
                                            z9 = false;
                                            if (z9) {
                                            }
                                        } else {
                                            j8 = -9223372036854775807L;
                                        }
                                        z5 = false;
                                        z6 = true;
                                        if (!this.f14391h) {
                                        }
                                        this.f14393j = 4;
                                        this.g = 2;
                                        if (!z6) {
                                        }
                                    } else {
                                        throw new C1374w0(Up.j(i16, "Video format not supported: "));
                                    }
                                } else {
                                    j8 = -9223372036854775807L;
                                    ((B) g).h(this.f14395l);
                                    z5 = false;
                                    z6 = false;
                                    if (!this.f14391h) {
                                    }
                                    this.f14393j = 4;
                                    this.g = 2;
                                    if (!z6) {
                                    }
                                }
                            } else {
                                j8 = -9223372036854775807L;
                                if (i10 == 18 && !this.f14397n) {
                                    C0660fo a9 = a((B) g);
                                    c1330v0.getClass();
                                    c1330v0.getClass();
                                    if (a9.u() == 2 && "onMetaData".equals(C1330v0.j1(a9)) && a9.n() != 0 && a9.u() == 8) {
                                        HashMap k12 = C1330v0.k1(a9);
                                        Object obj = k12.get("duration");
                                        if (obj instanceof Double) {
                                            double doubleValue = ((Double) obj).doubleValue();
                                            if (doubleValue > 0.0d) {
                                                c1330v0.f14923m = (long) (doubleValue * 1000000.0d);
                                            }
                                        }
                                        Object obj2 = k12.get("keyframes");
                                        if (obj2 instanceof Map) {
                                            Map map = (Map) obj2;
                                            Object obj3 = map.get("filepositions");
                                            Object obj4 = map.get("times");
                                            if ((obj3 instanceof List) && (obj4 instanceof List)) {
                                                List list = (List) obj3;
                                                List list2 = (List) obj4;
                                                int size = list2.size();
                                                c1330v0.f14924n = new long[size];
                                                c1330v0.f14925o = new long[size];
                                                for (int i24 = 0; i24 < size; i24++) {
                                                    Object obj5 = list.get(i24);
                                                    Object obj6 = list2.get(i24);
                                                    if ((obj6 instanceof Double) && (obj5 instanceof Double)) {
                                                        c1330v0.f14924n[i24] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                                                        c1330v0.f14925o[i24] = ((Double) obj5).longValue();
                                                    } else {
                                                        c1330v0.f14924n = new long[0];
                                                        c1330v0.f14925o = new long[0];
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    long j12 = c1330v0.f14923m;
                                    if (j12 != -9223372036854775807L) {
                                        this.f14390f.t(new T(j12, c1330v0.f14925o, c1330v0.f14924n));
                                        this.f14397n = true;
                                    }
                                    z5 = false;
                                    z6 = true;
                                    if (!this.f14391h) {
                                    }
                                    this.f14393j = 4;
                                    this.g = 2;
                                    if (!z6) {
                                    }
                                }
                                ((B) g).h(this.f14395l);
                                z5 = false;
                                z6 = false;
                                if (!this.f14391h) {
                                }
                                this.f14393j = 4;
                                this.g = 2;
                                if (!z6) {
                                }
                            }
                        } else {
                            throw new IllegalStateException();
                        }
                    } else {
                        C0660fo c0660fo4 = this.f14388c;
                        if (((B) g).C(c0660fo4.f12171a, 0, 11, true)) {
                            c0660fo4.i(0);
                            this.f14394k = c0660fo4.u();
                            this.f14395l = c0660fo4.w();
                            this.f14396m = c0660fo4.w();
                            this.f14396m = (this.f14396m | (c0660fo4.u() << 24)) * 1000;
                            c0660fo4.j(3);
                            this.g = 4;
                        } else {
                            return -1;
                        }
                    }
                } else {
                    ((B) g).h(this.f14393j);
                    this.f14393j = 0;
                    this.g = 3;
                }
            } else {
                C0660fo c0660fo5 = this.f14387b;
                if (!((B) g).C(c0660fo5.f12171a, 0, 9, true)) {
                    return -1;
                }
                c0660fo5.i(0);
                c0660fo5.j(4);
                int u8 = c0660fo5.u();
                int i25 = u8 & 4;
                int i26 = u8 & 1;
                if (i25 != 0 && this.f14398o == null) {
                    this.f14398o = new AbstractC1429xB(this.f14390f.r(8, 1));
                }
                if (i26 != 0 && this.f14399p == null) {
                    this.f14399p = new C1418x0(this.f14390f.r(9, 2));
                }
                this.f14390f.q();
                this.f14393j = c0660fo5.p() - 5;
                this.g = 2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void i(H h6) {
        this.f14390f = h6;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final List j() {
        C1104pu c1104pu = AbstractC1191ru.f14031l;
        return Iu.f8795o;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final boolean k(G g) {
        C0660fo c0660fo = this.f14386a;
        B b2 = (B) g;
        b2.D(c0660fo.f12171a, 0, 3, false);
        c0660fo.i(0);
        if (c0660fo.w() == 4607062) {
            b2.D(c0660fo.f12171a, 0, 2, false);
            c0660fo.i(0);
            if ((c0660fo.y() & 250) == 0) {
                b2.D(c0660fo.f12171a, 0, 4, false);
                c0660fo.i(0);
                int p5 = c0660fo.p();
                ((B) g).f7259p = 0;
                b2.g(p5, false);
                b2.D(c0660fo.f12171a, 0, 4, false);
                c0660fo.i(0);
                if (c0660fo.p() == 0) {
                    return true;
                }
            }
        }
        return false;
    }
}
