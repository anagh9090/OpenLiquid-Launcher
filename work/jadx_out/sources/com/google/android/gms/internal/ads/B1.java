package com.google.android.gms.internal.ads;

import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class B1 implements F, V {

    /* renamed from: a, reason: collision with root package name */
    public final W1 f7263a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7264b;

    /* renamed from: c, reason: collision with root package name */
    public final C0660fo f7265c;

    /* renamed from: d, reason: collision with root package name */
    public final C0660fo f7266d;
    public final C0660fo e;

    /* renamed from: f, reason: collision with root package name */
    public final C0660fo f7267f;
    public final ArrayDeque g;

    /* renamed from: h, reason: collision with root package name */
    public final D1 f7268h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f7269i;

    /* renamed from: j, reason: collision with root package name */
    public Iu f7270j;

    /* renamed from: k, reason: collision with root package name */
    public int f7271k;

    /* renamed from: l, reason: collision with root package name */
    public int f7272l;

    /* renamed from: m, reason: collision with root package name */
    public long f7273m;

    /* renamed from: n, reason: collision with root package name */
    public int f7274n;

    /* renamed from: o, reason: collision with root package name */
    public C0660fo f7275o;

    /* renamed from: p, reason: collision with root package name */
    public int f7276p;

    /* renamed from: q, reason: collision with root package name */
    public int f7277q;

    /* renamed from: r, reason: collision with root package name */
    public int f7278r;

    /* renamed from: s, reason: collision with root package name */
    public int f7279s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7280t;

    /* renamed from: u, reason: collision with root package name */
    public H f7281u;

    /* renamed from: v, reason: collision with root package name */
    public A1[] f7282v;

    /* renamed from: w, reason: collision with root package name */
    public long[][] f7283w;

    /* renamed from: x, reason: collision with root package name */
    public int f7284x;

    /* renamed from: y, reason: collision with root package name */
    public long f7285y;

    /* renamed from: z, reason: collision with root package name */
    public int f7286z;

    public B1() {
        this(W1.f10754h, 16);
    }

    @Override // com.google.android.gms.internal.ads.V
    public final long b() {
        return this.f7285y;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void c() {
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e5 A[EDGE_INSN: B:71:0x00e5->B:72:0x00e5 BREAK  A[LOOP:1: B:28:0x0069->B:60:0x00df], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00fa  */
    @Override // com.google.android.gms.internal.ads.V
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final U d(long j6) {
        long j7;
        long j8;
        long j9;
        long j10;
        int i6;
        A1[] a1Arr;
        long j11;
        int[] iArr;
        int i7;
        long j12;
        long min;
        int a6;
        A1[] a1Arr2 = this.f7282v;
        int length = a1Arr2.length;
        W w5 = W.f10748c;
        if (length == 0) {
            return new U(w5, w5);
        }
        int i8 = this.f7284x;
        boolean z5 = false;
        int i9 = -1;
        if (i8 != -1) {
            H1 h1 = a1Arr2[i8].f7145b;
            long[] jArr = h1.f8508f;
            int l2 = AbstractC1230sp.l(jArr, j6, false);
            while (true) {
                if (l2 >= 0) {
                    if ((h1.g[l2] & 1) != 0) {
                        break;
                    }
                    l2--;
                } else {
                    l2 = -1;
                    break;
                }
            }
            if (l2 == -1) {
                l2 = h1.a(j6);
            }
            if (l2 == -1) {
                return new U(w5, w5);
            }
            j8 = jArr[l2];
            long[] jArr2 = h1.f8506c;
            j7 = jArr2[l2];
            if (j8 < j6 && l2 < h1.f8505b - 1 && (a6 = h1.a(j6)) != -1 && a6 != l2) {
                j9 = jArr[a6];
                j10 = jArr2[a6];
                long j13 = j7;
                i6 = 0;
                while (true) {
                    a1Arr = this.f7282v;
                    if (i6 < a1Arr.length) {
                        break;
                    }
                    if (i6 != this.f7284x) {
                        H1 h12 = a1Arr[i6].f7145b;
                        long[] jArr3 = h12.f8508f;
                        int l5 = AbstractC1230sp.l(jArr3, j8, z5);
                        while (true) {
                            iArr = h12.g;
                            if (l5 >= 0) {
                                if ((iArr[l5] & 1) != 0) {
                                    i7 = l5;
                                    break;
                                }
                                l5--;
                            } else {
                                i7 = -1;
                                break;
                            }
                        }
                        if (i7 == i9) {
                            i7 = h12.a(j8);
                        }
                        long[] jArr4 = h12.f8506c;
                        if (i7 == i9) {
                            j12 = j10;
                        } else {
                            j12 = j10;
                            j13 = Math.min(jArr4[i7], j13);
                        }
                        if (j9 != -9223372036854775807L) {
                            int l6 = AbstractC1230sp.l(jArr3, j9, false);
                            while (true) {
                                if (l6 >= 0) {
                                    if ((iArr[l6] & 1) != 0) {
                                        break;
                                    }
                                    l6--;
                                } else {
                                    l6 = -1;
                                    break;
                                }
                            }
                            if (l6 == -1) {
                                l6 = h12.a(j9);
                            }
                            if (l6 == -1) {
                                min = j12;
                            } else {
                                min = Math.min(jArr4[l6], j12);
                            }
                            j11 = min;
                        } else {
                            j11 = j12;
                        }
                    } else {
                        j11 = j10;
                    }
                    i6++;
                    j10 = j11;
                    z5 = false;
                    i9 = -1;
                }
                long j14 = j10;
                W w6 = new W(j8, j13);
                if (j9 != -9223372036854775807L) {
                    return new U(w6, w6);
                }
                return new U(w6, new W(j9, j14));
            }
        } else {
            j7 = Long.MAX_VALUE;
            j8 = j6;
        }
        j9 = -9223372036854775807L;
        j10 = -1;
        long j132 = j7;
        i6 = 0;
        while (true) {
            a1Arr = this.f7282v;
            if (i6 < a1Arr.length) {
            }
            i6++;
            j10 = j11;
            z5 = false;
            i9 = -1;
        }
        long j142 = j10;
        W w62 = new W(j8, j132);
        if (j9 != -9223372036854775807L) {
        }
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void e(long j6, long j7) {
        this.g.clear();
        this.f7274n = 0;
        this.f7276p = -1;
        this.f7277q = 0;
        this.f7278r = 0;
        this.f7279s = 0;
        if (j6 == 0) {
            if (this.f7271k != 3) {
                l();
                return;
            }
            D1 d12 = this.f7268h;
            d12.f7585a.clear();
            d12.f7586b = 0;
            this.f7269i.clear();
            return;
        }
        for (A1 a12 : this.f7282v) {
            H1 h1 = a12.f7145b;
            int l2 = AbstractC1230sp.l(h1.f8508f, j7, false);
            while (true) {
                if (l2 >= 0) {
                    if ((h1.g[l2] & 1) != 0) {
                        break;
                    } else {
                        l2--;
                    }
                } else {
                    l2 = -1;
                    break;
                }
            }
            if (l2 == -1) {
                l2 = h1.a(j7);
            }
            a12.e = l2;
            C0498c0 c0498c0 = a12.f7147d;
            if (c0498c0 != null) {
                c0498c0.f11539b = false;
                c0498c0.f11540c = 0;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.F
    public final /* synthetic */ F f() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.V
    public final boolean g() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:341:0x02b0, code lost:
    
        if (r36 < r31) goto L136;
     */
    /* JADX WARN: Removed duplicated region for block: B:338:0x02bc  */
    @Override // com.google.android.gms.internal.ads.F
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int h(G g, J j6) {
        int i6;
        boolean z5;
        int i7;
        char c6;
        char c7;
        boolean z6;
        int i8;
        boolean z7;
        boolean z8;
        while (true) {
            int i9 = this.f7271k;
            ArrayDeque arrayDeque = this.g;
            C0660fo c0660fo = this.e;
            if (i9 != 0) {
                int i10 = 2;
                if (i9 != 1) {
                    if (i9 != 2) {
                        ArrayList arrayList = this.f7269i;
                        D1 d12 = this.f7268h;
                        int i11 = d12.f7586b;
                        if (i11 != 0) {
                            if (i11 != 1) {
                                ArrayList arrayList2 = d12.f7585a;
                                if (i11 != 2) {
                                    long c8 = g.c();
                                    int j7 = (int) ((g.j() - g.c()) - d12.f7587c);
                                    C0660fo c0660fo2 = new C0660fo(j7);
                                    g.A(c0660fo2.f12171a, 0, j7);
                                    for (int i12 = 0; i12 < arrayList2.size(); i12++) {
                                        C1 c12 = (C1) arrayList2.get(i12);
                                        c0660fo2.i((int) (c12.f7433a - c8));
                                        c0660fo2.j(4);
                                        int q5 = c0660fo2.q();
                                        Charset charset = AbstractC1498yt.f15670c;
                                        String a6 = c0660fo2.a(q5, charset);
                                        switch (a6.hashCode()) {
                                            case -1711564334:
                                                if (a6.equals("SlowMotion_Data")) {
                                                    c6 = 0;
                                                    break;
                                                }
                                                break;
                                            case -1332107749:
                                                if (a6.equals("Super_SlowMotion_Edit_Data")) {
                                                    c6 = 3;
                                                    break;
                                                }
                                                break;
                                            case -1251387154:
                                                if (a6.equals("Super_SlowMotion_Data")) {
                                                    c6 = 1;
                                                    break;
                                                }
                                                break;
                                            case -830665521:
                                                if (a6.equals("Super_SlowMotion_Deflickering_On")) {
                                                    c6 = 4;
                                                    break;
                                                }
                                                break;
                                            case 1760745220:
                                                if (a6.equals("Super_SlowMotion_BGM")) {
                                                    c6 = 2;
                                                    break;
                                                }
                                                break;
                                        }
                                        c6 = 65535;
                                        if (c6 != 0) {
                                            if (c6 != 1) {
                                                if (c6 != 2) {
                                                    if (c6 != 3) {
                                                        if (c6 == 4) {
                                                            c7 = 2820;
                                                        } else {
                                                            throw C1303ua.a(null, "Invalid SEF name");
                                                        }
                                                    } else {
                                                        c7 = 2819;
                                                    }
                                                } else {
                                                    c7 = 2817;
                                                }
                                            } else {
                                                c7 = 2816;
                                            }
                                        } else {
                                            c7 = 2192;
                                        }
                                        int i13 = c12.f7434b - (q5 + 8);
                                        if (c7 != 2192) {
                                            if (c7 != 2816 && c7 != 2817 && c7 != 2819 && c7 != 2820) {
                                                throw new IllegalStateException();
                                            }
                                        } else {
                                            ArrayList arrayList3 = new ArrayList();
                                            List v5 = D1.e.v(c0660fo2.a(i13, charset));
                                            for (int i14 = 0; i14 < v5.size(); i14++) {
                                                List v6 = D1.f7584d.v((CharSequence) v5.get(i14));
                                                if (v6.size() == 3) {
                                                    try {
                                                        arrayList3.add(new W0(1 << (Integer.parseInt((String) v6.get(2)) - 1), Long.parseLong((String) v6.get(0)), Long.parseLong((String) v6.get(1))));
                                                    } catch (NumberFormatException e) {
                                                        throw C1303ua.a(e, null);
                                                    }
                                                } else {
                                                    throw C1303ua.a(null, null);
                                                }
                                            }
                                            arrayList.add(new X0(arrayList3));
                                        }
                                    }
                                    j6.f8804k = 0L;
                                } else {
                                    long j8 = g.j();
                                    int i15 = d12.f7587c - 20;
                                    C0660fo c0660fo3 = new C0660fo(i15);
                                    g.A(c0660fo3.f12171a, 0, i15);
                                    int i16 = 0;
                                    while (i16 < i15 / 12) {
                                        c0660fo3.j(i10);
                                        byte[] bArr = c0660fo3.f12171a;
                                        int i17 = c0660fo3.f12172b;
                                        int i18 = i17 + 1;
                                        c0660fo3.f12172b = i18;
                                        int i19 = bArr[i17] & 255;
                                        c0660fo3.f12172b = i17 + i10;
                                        short s4 = (short) (i19 | ((bArr[i18] & 255) << 8));
                                        if (s4 != 2192 && s4 != 2816) {
                                            if (s4 != 2817) {
                                                if (s4 != 2819 && s4 != 2820) {
                                                    c0660fo3.j(8);
                                                    i16++;
                                                    i10 = 2;
                                                }
                                                arrayList2.add(new C1(c0660fo3.q(), (j8 - d12.f7587c) - c0660fo3.q()));
                                                i16++;
                                                i10 = 2;
                                            }
                                        }
                                        arrayList2.add(new C1(c0660fo3.q(), (j8 - d12.f7587c) - c0660fo3.q()));
                                        i16++;
                                        i10 = 2;
                                    }
                                    if (arrayList2.isEmpty()) {
                                        j6.f8804k = 0L;
                                    } else {
                                        d12.f7586b = 3;
                                        j6.f8804k = ((C1) arrayList2.get(0)).f7433a;
                                    }
                                }
                            } else {
                                C0660fo c0660fo4 = new C0660fo(8);
                                g.A(c0660fo4.f12171a, 0, 8);
                                d12.f7587c = c0660fo4.q() + 8;
                                if (c0660fo4.p() != 1397048916) {
                                    j6.f8804k = 0L;
                                } else {
                                    j6.f8804k = g.c() - (d12.f7587c - 12);
                                    d12.f7586b = 2;
                                }
                            }
                            i7 = 1;
                        } else {
                            long j9 = g.j();
                            j6.f8804k = (j9 == -1 || j9 < 8) ? 0L : j9 - 8;
                            i7 = 1;
                            d12.f7586b = 1;
                        }
                        if (j6.f8804k == 0) {
                            l();
                            return i7;
                        }
                        return 1;
                    }
                    long c9 = g.c();
                    int i20 = this.f7276p;
                    if (i20 == -1) {
                        i20 = -1;
                        int i21 = -1;
                        int i22 = 0;
                        boolean z9 = true;
                        boolean z10 = true;
                        long j10 = Long.MAX_VALUE;
                        long j11 = Long.MAX_VALUE;
                        long j12 = Long.MAX_VALUE;
                        while (true) {
                            A1[] a1Arr = this.f7282v;
                            if (i22 >= a1Arr.length) {
                                break;
                            }
                            A1 a12 = a1Arr[i22];
                            int i23 = a12.e;
                            H1 h1 = a12.f7145b;
                            if (i23 != h1.f8505b) {
                                long j13 = h1.f8506c[i23];
                                long[][] jArr = this.f7283w;
                                int i24 = AbstractC1230sp.f14158a;
                                long j14 = jArr[i22][i23];
                                long j15 = j13 - c9;
                                if (j15 < 0 || j15 >= 262144) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (!z5) {
                                    if (!z9) {
                                        z9 = false;
                                    }
                                    z9 = z5;
                                    j11 = j14;
                                    i21 = i22;
                                    j12 = j15;
                                    if (j14 < j10) {
                                        z10 = z5;
                                        j10 = j14;
                                        i20 = i22;
                                    }
                                }
                                if (z5 == z9) {
                                }
                                if (j14 < j10) {
                                }
                            }
                            i22++;
                        }
                        if (j10 == Long.MAX_VALUE || !z10 || j11 < j10 + 10485760) {
                            i20 = i21;
                        }
                        this.f7276p = i20;
                        if (i20 == -1) {
                            return -1;
                        }
                    }
                    A1 a13 = this.f7282v[i20];
                    InterfaceC0455b0 interfaceC0455b0 = a13.f7146c;
                    int i25 = a13.e;
                    H1 h12 = a13.f7145b;
                    long j16 = h12.f8506c[i25];
                    int i26 = h12.f8507d[i25];
                    int i27 = 4;
                    long j17 = (j16 - c9) + this.f7277q;
                    if (j17 >= 0 && j17 < 262144) {
                        E1 e12 = a13.f7144a;
                        if (e12.g == 1) {
                            j17 += 8;
                            i26 -= 8;
                        }
                        g.z((int) j17);
                        int i28 = e12.f7866j;
                        C0498c0 c0498c0 = a13.f7147d;
                        if (i28 != 0) {
                            C0660fo c0660fo5 = this.f7266d;
                            byte[] bArr2 = c0660fo5.f12171a;
                            boolean z11 = false;
                            bArr2[0] = 0;
                            bArr2[1] = 0;
                            bArr2[2] = 0;
                            int i29 = 4 - i28;
                            while (this.f7278r < i26) {
                                int i30 = this.f7279s;
                                if (i30 == 0) {
                                    g.A(bArr2, i29, i28);
                                    this.f7277q += i28;
                                    c0660fo5.i(z11 ? 1 : 0);
                                    int p5 = c0660fo5.p();
                                    if (p5 >= 0) {
                                        this.f7279s = p5;
                                        C0660fo c0660fo6 = this.f7265c;
                                        c0660fo6.i(z11 ? 1 : 0);
                                        interfaceC0455b0.f(i27, c0660fo6);
                                        this.f7278r += i27;
                                        i26 += i29;
                                    } else {
                                        throw C1303ua.a(null, "Invalid NAL length");
                                    }
                                } else {
                                    int d6 = interfaceC0455b0.d(g, i30, z11);
                                    this.f7277q += d6;
                                    this.f7278r += d6;
                                    this.f7279s -= d6;
                                    z11 = false;
                                }
                                i27 = 4;
                            }
                        } else {
                            if ("audio/ac4".equals(e12.f7863f.f7130m)) {
                                if (this.f7278r == 0) {
                                    AbstractC0821jb.i(i26, c0660fo);
                                    i6 = 7;
                                    interfaceC0455b0.f(7, c0660fo);
                                    this.f7278r += 7;
                                } else {
                                    i6 = 7;
                                }
                                i26 += i6;
                            } else if (c0498c0 != null) {
                                c0498c0.c(g);
                            }
                            while (true) {
                                int i31 = this.f7278r;
                                if (i31 >= i26) {
                                    break;
                                }
                                int d7 = interfaceC0455b0.d(g, i26 - i31, false);
                                this.f7277q += d7;
                                this.f7278r += d7;
                                this.f7279s -= d7;
                            }
                        }
                        int i32 = i26;
                        long j18 = h12.f8508f[i25];
                        int i33 = h12.g[i25];
                        if (c0498c0 != null) {
                            c0498c0.b(interfaceC0455b0, j18, i33, i32, 0, null);
                            if (i25 + 1 == h12.f8505b) {
                                c0498c0.a(interfaceC0455b0, null);
                            }
                        } else {
                            interfaceC0455b0.e(j18, i33, i32, 0, null);
                        }
                        a13.e++;
                        this.f7276p = -1;
                        this.f7277q = 0;
                        this.f7278r = 0;
                        this.f7279s = 0;
                        return 0;
                    }
                    j6.f8804k = j16;
                    return 1;
                }
                long j19 = this.f7273m - this.f7274n;
                long c10 = g.c() + j19;
                C0660fo c0660fo7 = this.f7275o;
                if (c0660fo7 != null) {
                    g.A(c0660fo7.f12171a, this.f7274n, (int) j19);
                    if (this.f7272l == 1718909296) {
                        this.f7280t = true;
                        c0660fo7.i(8);
                        int p6 = c0660fo7.p();
                        if (p6 != 1751476579) {
                            if (p6 != 1903435808) {
                                i8 = 0;
                            } else {
                                i8 = 1;
                            }
                        } else {
                            i8 = 2;
                        }
                        if (i8 == 0) {
                            c0660fo7.j(4);
                            while (true) {
                                if (c0660fo7.n() > 0) {
                                    int p7 = c0660fo7.p();
                                    if (p7 != 1751476579) {
                                        if (p7 != 1903435808) {
                                            i8 = 0;
                                        } else {
                                            i8 = 1;
                                        }
                                    } else {
                                        i8 = 2;
                                    }
                                    if (i8 != 0) {
                                        break;
                                    }
                                } else {
                                    i8 = 0;
                                    break;
                                }
                            }
                        }
                        this.f7286z = i8;
                    } else if (!arrayDeque.isEmpty()) {
                        ((C0936m1) arrayDeque.peek()).f13061d.add(new C0980n1(this.f7272l, c0660fo7));
                    }
                } else {
                    if (!this.f7280t && this.f7272l == 1835295092) {
                        this.f7286z = 1;
                    }
                    if (j19 < 262144) {
                        g.z((int) j19);
                    } else {
                        j6.f8804k = g.c() + j19;
                        z6 = true;
                        m(c10);
                        if (z6 && this.f7271k != 2) {
                            return 1;
                        }
                    }
                }
                z6 = false;
                m(c10);
                if (z6) {
                    return 1;
                }
                continue;
            } else {
                int i34 = this.f7274n;
                C0660fo c0660fo8 = this.f7267f;
                if (i34 == 0) {
                    if (!g.C(c0660fo8.f12171a, 0, 8, true)) {
                        return -1;
                    }
                    this.f7274n = 8;
                    c0660fo8.i(0);
                    this.f7273m = c0660fo8.C();
                    this.f7272l = c0660fo8.p();
                }
                long j20 = this.f7273m;
                if (j20 == 1) {
                    g.A(c0660fo8.f12171a, 8, 8);
                    this.f7274n += 8;
                    this.f7273m = c0660fo8.D();
                } else if (j20 == 0) {
                    long j21 = g.j();
                    if (j21 == -1) {
                        C0936m1 c0936m1 = (C0936m1) arrayDeque.peek();
                        if (c0936m1 != null) {
                            j21 = c0936m1.f13060c;
                        } else {
                            j21 = -1;
                        }
                    }
                    if (j21 != -1) {
                        this.f7273m = (j21 - g.c()) + this.f7274n;
                    }
                }
                long j22 = this.f7273m;
                int i35 = this.f7274n;
                if (j22 >= i35) {
                    int i36 = this.f7272l;
                    if (i36 != 1836019574 && i36 != 1953653099 && i36 != 1835297121 && i36 != 1835626086 && i36 != 1937007212 && i36 != 1701082227 && i36 != 1835365473) {
                        if (i36 != 1835296868 && i36 != 1836476516 && i36 != 1751411826 && i36 != 1937011556 && i36 != 1937011827 && i36 != 1937011571 && i36 != 1668576371 && i36 != 1701606260 && i36 != 1937011555 && i36 != 1937011578 && i36 != 1937013298 && i36 != 1937007471 && i36 != 1668232756 && i36 != 1953196132 && i36 != 1718909296 && i36 != 1969517665 && i36 != 1801812339 && i36 != 1768715124) {
                            long c11 = g.c();
                            long j23 = this.f7274n;
                            long j24 = c11 - j23;
                            if (this.f7272l == 1836086884) {
                                new V0(0L, j24, -9223372036854775807L, j24 + j23, this.f7273m - j23);
                            }
                            this.f7275o = null;
                            this.f7271k = 1;
                        } else {
                            if (i35 == 8) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            K.W(z7);
                            if (this.f7273m <= 2147483647L) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            K.W(z8);
                            C0660fo c0660fo9 = new C0660fo((int) this.f7273m);
                            System.arraycopy(c0660fo8.f12171a, 0, c0660fo9.f12171a, 0, 8);
                            this.f7275o = c0660fo9;
                            this.f7271k = 1;
                        }
                    } else {
                        long c13 = g.c();
                        long j25 = this.f7273m;
                        long j26 = c13 + j25;
                        long j27 = this.f7274n;
                        if (j25 != j27 && this.f7272l == 1835365473) {
                            c0660fo.f(8);
                            g.B(c0660fo.f12171a, 0, 8);
                            byte[] bArr3 = AbstractC1287u1.f14400a;
                            int i37 = c0660fo.f12172b;
                            c0660fo.j(4);
                            if (c0660fo.p() != 1751411826) {
                                i37 += 4;
                            }
                            c0660fo.i(i37);
                            g.z(c0660fo.f12172b);
                            g.i();
                        }
                        long j28 = j26 - j27;
                        arrayDeque.push(new C0936m1(this.f7272l, j28));
                        if (this.f7273m == this.f7274n) {
                            m(j28);
                        } else {
                            l();
                        }
                    }
                } else {
                    throw C1303ua.b("Atom size less than header length (unsupported).");
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void i(H h6) {
        if ((this.f7264b & 16) == 0) {
            h6 = new Qq(h6, this.f7263a);
        }
        this.f7281u = h6;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final /* synthetic */ List j() {
        return this.f7270j;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final boolean k(G g) {
        Iu iu;
        Z d6 = GA.d(g, false, false);
        if (d6 != null) {
            iu = AbstractC1191ru.o(d6);
        } else {
            C1104pu c1104pu = AbstractC1191ru.f14031l;
            iu = Iu.f8795o;
        }
        this.f7270j = iu;
        if (d6 != null) {
            return false;
        }
        return true;
    }

    public final void l() {
        this.f7271k = 0;
        this.f7274n = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x020c, code lost:
    
        r2 = null;
        r5 = null;
        r3 = -1;
        r8 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0210, code lost:
    
        r15 = r12.f12172b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0212, code lost:
    
        if (r15 >= r13) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0214, code lost:
    
        r23 = r12.p();
        r14 = r12.p();
        r32 = r8;
        r12.j(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0225, code lost:
    
        if (r14 != 1835360622) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0227, code lost:
    
        r5 = r12.H(r23 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x022d, code lost:
    
        r8 = r32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0231, code lost:
    
        r8 = r23 - 12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0238, code lost:
    
        if (r14 != 1851878757) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x023a, code lost:
    
        r2 = r12.H(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0242, code lost:
    
        if (r14 != 1684108385) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0244, code lost:
    
        r32 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0246, code lost:
    
        if (r14 != 1684108385) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0248, code lost:
    
        r3 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x024a, code lost:
    
        r12.j(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x024e, code lost:
    
        r32 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0250, code lost:
    
        if (r5 == null) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0252, code lost:
    
        if (r2 == null) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0255, code lost:
    
        if (r3 != (-1)) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0259, code lost:
    
        r12.i(r3);
        r12.j(16);
        r3 = new com.google.android.gms.internal.ads.Q0(r5, r2, r12.H(r32 - 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0311, code lost:
    
        com.google.android.gms.internal.ads.AbstractC0821jb.l("Skipped unknown metadata entry: " + com.google.android.gms.internal.ads.AbstractC1024o1.i(r15));
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x00cc, code lost:
    
        r2 = com.google.android.gms.internal.ads.P0.a(com.google.android.gms.internal.ads.K.r(r12) - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x00d6, code lost:
    
        if (r2 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x00d8, code lost:
    
        r3 = new com.google.android.gms.internal.ads.T0("TCON", null, com.google.android.gms.internal.ads.AbstractC1191ru.o(r2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x00e7, code lost:
    
        com.google.android.gms.internal.ads.AbstractC0821jb.x("Failed to parse standard genre code");
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x00e4, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x034a, code lost:
    
        r12.i(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x034d, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x026f, code lost:
    
        r2 = r15 & 16777215;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0274, code lost:
    
        if (r2 != 6516084) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0276, code lost:
    
        r2 = r12.p();
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0281, code lost:
    
        if (r12.p() != 1684108385) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0283, code lost:
    
        r12.j(8);
        r2 = r12.H(r2 - 16);
        r3 = new com.google.android.gms.internal.ads.L0("und", r2, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0297, code lost:
    
        com.google.android.gms.internal.ads.AbstractC0821jb.x("Failed to parse comment attribute: ".concat(com.google.android.gms.internal.ads.AbstractC1024o1.i(r15)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x02a9, code lost:
    
        if (r2 == 7233901) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x02ae, code lost:
    
        if (r2 != 7631467) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x02b5, code lost:
    
        if (r2 == 6516589) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x02ba, code lost:
    
        if (r2 != 7828084) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x02c1, code lost:
    
        if (r2 != 6578553) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x02c3, code lost:
    
        r3 = com.google.android.gms.internal.ads.K.O(r15, "TDRC", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x02ce, code lost:
    
        if (r2 != 4280916) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x02d0, code lost:
    
        r3 = com.google.android.gms.internal.ads.K.O(r15, "TPE1", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x02da, code lost:
    
        if (r2 != 7630703) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x02dc, code lost:
    
        r3 = com.google.android.gms.internal.ads.K.O(r15, "TSSE", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x02e6, code lost:
    
        if (r2 != 6384738) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x02e8, code lost:
    
        r3 = com.google.android.gms.internal.ads.K.O(r15, "TALB", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x02f2, code lost:
    
        if (r2 != 7108978) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x02f4, code lost:
    
        r3 = com.google.android.gms.internal.ads.K.O(r15, "USLT", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x02fe, code lost:
    
        if (r2 != 6776174) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0300, code lost:
    
        r3 = com.google.android.gms.internal.ads.K.O(r15, "TCON", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0308, code lost:
    
        if (r2 != 6779504) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x030a, code lost:
    
        r3 = com.google.android.gms.internal.ads.K.O(r15, "TIT1", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0326, code lost:
    
        r3 = com.google.android.gms.internal.ads.K.O(r15, "TCOM", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x032d, code lost:
    
        r3 = com.google.android.gms.internal.ads.K.O(r15, "TIT2", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x034e, code lost:
    
        r33 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0354, code lost:
    
        if (r0.isEmpty() == false) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0358, code lost:
    
        r5 = new com.google.android.gms.internal.ads.C1471y9(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0095, code lost:
    
        r12.i(r0);
        r12.j(r15);
        r0 = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a0, code lost:
    
        r13 = r12.f12172b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a2, code lost:
    
        if (r13 >= r7) goto L386;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a4, code lost:
    
        r13 = r12.p() + r13;
        r15 = r12.p();
        r2 = (r15 >> 24) & 255;
        r33 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00bf, code lost:
    
        if (r2 == 169) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c3, code lost:
    
        if (r2 != 253) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ca, code lost:
    
        if (r15 != 1735291493) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00f2, code lost:
    
        if (r15 != 1684632427) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00f4, code lost:
    
        r3 = com.google.android.gms.internal.ads.K.I(1684632427, "TPOS", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0336, code lost:
    
        if (r3 == null) goto L388;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0338, code lost:
    
        r0.add(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x033b, code lost:
    
        r8 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ff, code lost:
    
        if (r15 != 1953655662) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0101, code lost:
    
        r3 = com.google.android.gms.internal.ads.K.I(1953655662, "TRCK", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x010c, code lost:
    
        if (r15 != 1953329263) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x010e, code lost:
    
        r3 = com.google.android.gms.internal.ads.K.A(1953329263, "TBPM", r12, true, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x011c, code lost:
    
        if (r15 != 1668311404) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x011e, code lost:
    
        r3 = com.google.android.gms.internal.ads.K.A(1668311404, "TCMP", r12, true, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0129, code lost:
    
        if (r15 != 1668249202) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x012b, code lost:
    
        r2 = r12.p();
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0136, code lost:
    
        if (r12.p() != 1684108385) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0138, code lost:
    
        r3 = r12.p() & 16777215;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0140, code lost:
    
        if (r3 != 13) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0142, code lost:
    
        r5 = "image/jpeg";
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0150, code lost:
    
        if (r5 != null) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0152, code lost:
    
        com.google.android.gms.internal.ads.AbstractC0821jb.x("Unrecognized cover art flags: " + r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ec, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0162, code lost:
    
        r12.j(4);
        r2 = r2 - 16;
        r3 = new byte[r2];
        r12.e(r3, 0, r2);
        r3 = new com.google.android.gms.internal.ads.H0(r5, null, 3, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0147, code lost:
    
        if (r3 != 14) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0149, code lost:
    
        r5 = "image/png";
        r3 = 14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x014f, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0178, code lost:
    
        com.google.android.gms.internal.ads.AbstractC0821jb.x("Failed to parse cover art attribute");
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0185, code lost:
    
        if (r15 != 1631670868) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0187, code lost:
    
        r3 = com.google.android.gms.internal.ads.K.O(1631670868, "TPE2", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0192, code lost:
    
        if (r15 != 1936682605) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0194, code lost:
    
        r3 = com.google.android.gms.internal.ads.K.O(1936682605, "TSOT", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x019f, code lost:
    
        if (r15 != 1936679276) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01a1, code lost:
    
        r3 = com.google.android.gms.internal.ads.K.O(1936679276, "TSOA", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01ac, code lost:
    
        if (r15 != 1936679282) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01ae, code lost:
    
        r3 = com.google.android.gms.internal.ads.K.O(1936679282, "TSOP", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01b9, code lost:
    
        if (r15 != 1936679265) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01bb, code lost:
    
        r3 = com.google.android.gms.internal.ads.K.O(1936679265, "TSO2", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01c6, code lost:
    
        if (r15 != 1936679791) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01c8, code lost:
    
        r3 = com.google.android.gms.internal.ads.K.O(1936679791, "TSOC", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01d3, code lost:
    
        if (r15 != 1920233063) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01d5, code lost:
    
        r3 = com.google.android.gms.internal.ads.K.A(1920233063, "ITUNESADVISORY", r12, false, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01e2, code lost:
    
        if (r15 != 1885823344) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01e4, code lost:
    
        r3 = com.google.android.gms.internal.ads.K.A(1885823344, "ITUNESGAPLESS", r12, false, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01f0, code lost:
    
        if (r15 != 1936683886) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01f2, code lost:
    
        r3 = com.google.android.gms.internal.ads.K.O(1936683886, "TVSHOWSORT", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01fd, code lost:
    
        if (r15 != 1953919848) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01ff, code lost:
    
        r3 = com.google.android.gms.internal.ads.K.O(1953919848, "TVSHOW", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x020a, code lost:
    
        if (r15 != 757935405) goto L160;
     */
    /* JADX WARN: Removed duplicated region for block: B:290:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x05cc  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0736 A[LOOP:13: B:366:0x0733->B:368:0x0736, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0759  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x0591  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(long j6) {
        ArrayList arrayList;
        C1471y9 c1471y9;
        C1471y9 c1471y92;
        boolean z5;
        ArrayList b2;
        int i6;
        A1[] a1Arr;
        int i7;
        int i8;
        C1471y9 c1471y93;
        ArrayList arrayList2;
        int i9;
        C1471y9 c1471y94;
        int i10;
        C1471y9 c1471y95;
        ArrayList arrayList3;
        int i11;
        C1471y9 b6;
        int i12;
        int i13;
        int i14;
        int i15;
        Pp pp;
        ArrayList arrayList4;
        C1471y9 c1471y96;
        C1471y9 c6;
        C1471y9 c1471y97;
        int v5;
        int i16;
        while (true) {
            int i17 = 4;
            ArrayDeque arrayDeque = this.g;
            if (arrayDeque.isEmpty() || ((C0936m1) arrayDeque.peek()).f13060c != j6) {
                break;
            }
            C0936m1 c0936m1 = (C0936m1) arrayDeque.pop();
            if (c0936m1.f13330b == 1836019574) {
                ArrayList arrayList5 = new ArrayList();
                int i18 = this.f7286z;
                P p5 = new P();
                C0980n1 k5 = c0936m1.k(1969517665);
                int i19 = 1751411826;
                int i20 = 8;
                int i21 = 1768715124;
                int i22 = 1835365473;
                if (k5 != null) {
                    byte[] bArr = AbstractC1287u1.f14400a;
                    C0660fo c0660fo = k5.f13214c;
                    c0660fo.i(8);
                    c1471y9 = new C1471y9(-9223372036854775807L, new InterfaceC1032o9[0]);
                    while (c0660fo.n() >= i20) {
                        int i23 = c0660fo.f12172b;
                        int p6 = c0660fo.p() + i23;
                        int p7 = c0660fo.p();
                        if (p7 == i22) {
                            c0660fo.i(i23);
                            c0660fo.j(i20);
                            int i24 = c0660fo.f12172b;
                            c0660fo.j(i17);
                            if (c0660fo.p() != i19) {
                                i24 += i17;
                            }
                            c0660fo.i(i24);
                            while (true) {
                                int i25 = c0660fo.f12172b;
                                if (i25 < p6) {
                                    int p8 = c0660fo.p() + i25;
                                    if (c0660fo.p() == i21) {
                                        break;
                                    }
                                    c0660fo.i(p8);
                                    i21 = 1768715124;
                                    i20 = 8;
                                } else {
                                    arrayList4 = arrayList5;
                                    break;
                                }
                            }
                            C1471y9 c1471y98 = null;
                            c6 = c1471y9.c(c1471y98);
                        } else {
                            arrayList4 = arrayList5;
                            if (p7 == 1936553057) {
                                c0660fo.i(i23);
                                c0660fo.j(12);
                                while (true) {
                                    int i26 = c0660fo.f12172b;
                                    if (i26 >= p6) {
                                        break;
                                    }
                                    int p9 = c0660fo.p();
                                    if (c0660fo.p() == 1935766900) {
                                        if (p9 >= 16) {
                                            c0660fo.j(4);
                                            int i27 = -1;
                                            int i28 = 0;
                                            int i29 = 0;
                                            while (i28 < 2) {
                                                int u4 = c0660fo.u();
                                                int u5 = c0660fo.u();
                                                if (u4 == 0) {
                                                    i27 = u5;
                                                    i16 = 1;
                                                } else {
                                                    i16 = 1;
                                                    if (u4 == 1) {
                                                        i29 = u5;
                                                    }
                                                }
                                                i28 += i16;
                                            }
                                            if (i27 == 12) {
                                                v5 = 240;
                                            } else if (i27 == 13) {
                                                v5 = 120;
                                            } else {
                                                if (i27 == 21 && c0660fo.n() >= 8 && c0660fo.f12172b + 8 <= p6) {
                                                    int p10 = c0660fo.p();
                                                    int p11 = c0660fo.p();
                                                    if (p10 >= 12 && p11 == 1936877170) {
                                                        v5 = c0660fo.v();
                                                    }
                                                }
                                                v5 = -2147483647;
                                            }
                                            if (v5 != -2147483647) {
                                                c1471y97 = new C1471y9(-9223372036854775807L, new Y0(i29, v5));
                                            }
                                        }
                                    } else {
                                        c0660fo.i(i26 + p9);
                                    }
                                }
                                c1471y97 = null;
                                c6 = c1471y9.c(c1471y97);
                            } else if (p7 == -1451722374) {
                                short c7 = c0660fo.c();
                                c0660fo.j(2);
                                String a6 = c0660fo.a(c7, AbstractC1498yt.f15670c);
                                int max = Math.max(a6.lastIndexOf(43), a6.lastIndexOf(45));
                                try {
                                    c1471y96 = new C1471y9(-9223372036854775807L, new Tp(Float.parseFloat(a6.substring(0, max)), Float.parseFloat(a6.substring(max, a6.length() - 1))));
                                } catch (IndexOutOfBoundsException | NumberFormatException unused) {
                                    c1471y96 = null;
                                }
                                c6 = c1471y9.c(c1471y96);
                            } else {
                                c0660fo.i(p6);
                                arrayList5 = arrayList4;
                                i17 = 4;
                                i21 = 1768715124;
                                i19 = 1751411826;
                                i22 = 1835365473;
                                i20 = 8;
                            }
                        }
                        c1471y9 = c6;
                        c0660fo.i(p6);
                        arrayList5 = arrayList4;
                        i17 = 4;
                        i21 = 1768715124;
                        i19 = 1751411826;
                        i22 = 1835365473;
                        i20 = 8;
                    }
                    arrayList = arrayList5;
                    p5.a(c1471y9);
                } else {
                    arrayList = arrayList5;
                    c1471y9 = null;
                }
                C0936m1 j7 = c0936m1.j(1835365473);
                if (j7 != null) {
                    byte[] bArr2 = AbstractC1287u1.f14400a;
                    C0980n1 k6 = j7.k(1751411826);
                    C0980n1 k7 = j7.k(1801812339);
                    C0980n1 k8 = j7.k(1768715124);
                    if (k6 != null && k7 != null && k8 != null) {
                        C0660fo c0660fo2 = k6.f13214c;
                        c0660fo2.i(16);
                        if (c0660fo2.p() == 1835299937) {
                            C0660fo c0660fo3 = k7.f13214c;
                            c0660fo3.i(12);
                            int p12 = c0660fo3.p();
                            String[] strArr = new String[p12];
                            for (int i30 = 0; i30 < p12; i30++) {
                                int p13 = c0660fo3.p();
                                c0660fo3.j(4);
                                strArr[i30] = c0660fo3.a(p13 - 8, AbstractC1498yt.f15670c);
                            }
                            C0660fo c0660fo4 = k8.f13214c;
                            c0660fo4.i(8);
                            ArrayList arrayList6 = new ArrayList();
                            for (int i31 = 8; c0660fo4.n() > i31; i31 = 8) {
                                int p14 = c0660fo4.p() + c0660fo4.f12172b;
                                int p15 = c0660fo4.p() - 1;
                                if (p15 >= 0 && p15 < p12) {
                                    String str = strArr[p15];
                                    while (true) {
                                        int i32 = c0660fo4.f12172b;
                                        if (i32 < p14) {
                                            int p16 = c0660fo4.p();
                                            if (c0660fo4.p() == 1684108385) {
                                                int p17 = c0660fo4.p();
                                                int p18 = c0660fo4.p();
                                                int i33 = p16 - 16;
                                                byte[] bArr3 = new byte[i33];
                                                c0660fo4.e(bArr3, 0, i33);
                                                pp = new Pp(str, bArr3, p18, p17);
                                                break;
                                            }
                                            c0660fo4.i(i32 + p16);
                                        } else {
                                            pp = null;
                                            break;
                                        }
                                    }
                                    if (pp != null) {
                                        arrayList6.add(pp);
                                    }
                                } else {
                                    AbstractC1854a.t("Skipped metadata with unknown key index: ", p15);
                                }
                                c0660fo4.i(p14);
                            }
                            if (!arrayList6.isEmpty()) {
                                c1471y92 = new C1471y9(arrayList6);
                                C0980n1 k9 = c0936m1.k(1836476516);
                                k9.getClass();
                                int i34 = 1;
                                if (i18 == 1) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                C1471y9 c1471y99 = new C1471y9(-9223372036854775807L, AbstractC1287u1.a(k9.f13214c));
                                i6 = 0;
                                long j8 = -9223372036854775807L;
                                int i35 = 0;
                                int i36 = -1;
                                for (b2 = AbstractC1287u1.b(c0936m1, p5, -9223372036854775807L, null, false, z5, new C1375w1(i34)); i6 < b2.size(); b2 = arrayList2) {
                                    H1 h1 = (H1) b2.get(i6);
                                    if (h1.f8505b == 0) {
                                        c1471y93 = c1471y99;
                                        arrayList2 = b2;
                                        i10 = i6;
                                        c1471y95 = c1471y9;
                                        arrayList3 = arrayList;
                                    } else {
                                        E1 e12 = h1.f8504a;
                                        long j9 = e12.e;
                                        if (j9 == -9223372036854775807L) {
                                            j9 = h1.f8509h;
                                        }
                                        j8 = Math.max(j8, j9);
                                        c1471y93 = c1471y99;
                                        H h6 = this.f7281u;
                                        int i37 = i35 + 1;
                                        arrayList2 = b2;
                                        int i38 = e12.f7860b;
                                        A1 a12 = new A1(e12, h1, h6.r(i35, i38));
                                        A0 a02 = e12.f7863f;
                                        boolean equals = "audio/true-hd".equals(a02.f7130m);
                                        int i39 = h1.e;
                                        if (equals) {
                                            i9 = i39 * 16;
                                        } else {
                                            i9 = i39 + 30;
                                        }
                                        S s4 = new S(a02);
                                        s4.f10053m = i9;
                                        if (i38 == 2) {
                                            if ((this.f7264b & 8) != 0) {
                                                if (i36 == -1) {
                                                    i15 = 1;
                                                } else {
                                                    i15 = 2;
                                                }
                                                s4.f10047f = a02.f7124f | i15;
                                            }
                                            if (j9 > 0 && (i14 = h1.f8505b) > 0) {
                                                s4.f10059s = i14 / (((float) j9) / 1000000.0f);
                                            }
                                        }
                                        if (i38 == 1 && (i12 = p5.f9680a) != -1 && (i13 = p5.f9681b) != -1) {
                                            s4.f10038B = i12;
                                            s4.f10039C = i13;
                                        }
                                        ArrayList arrayList7 = this.f7269i;
                                        if (arrayList7.isEmpty()) {
                                            c1471y94 = null;
                                        } else {
                                            c1471y94 = new C1471y9(arrayList7);
                                        }
                                        C1471y9[] c1471y9Arr = {c1471y94, c1471y9, c1471y93};
                                        i10 = i6;
                                        c1471y95 = c1471y9;
                                        C1471y9 c1471y910 = new C1471y9(-9223372036854775807L, new InterfaceC1032o9[0]);
                                        if (c1471y92 != null) {
                                            int i40 = 0;
                                            while (true) {
                                                InterfaceC1032o9[] interfaceC1032o9Arr = c1471y92.f15512k;
                                                if (i40 >= interfaceC1032o9Arr.length) {
                                                    break;
                                                }
                                                InterfaceC1032o9 interfaceC1032o9 = interfaceC1032o9Arr[i40];
                                                if (interfaceC1032o9 instanceof Pp) {
                                                    Pp pp2 = (Pp) interfaceC1032o9;
                                                    if (pp2.f9781k.equals("com.android.capture.fps")) {
                                                        if (i38 == 2) {
                                                            i11 = 1;
                                                            b6 = c1471y910.b(pp2);
                                                        }
                                                    } else {
                                                        i11 = 1;
                                                        b6 = c1471y910.b(pp2);
                                                    }
                                                    c1471y910 = b6;
                                                    i40 += i11;
                                                }
                                                i11 = 1;
                                                i40 += i11;
                                            }
                                        }
                                        for (int i41 = 0; i41 < 3; i41++) {
                                            c1471y910 = c1471y910.c(c1471y9Arr[i41]);
                                        }
                                        if (c1471y910.f15512k.length > 0) {
                                            s4.f10050j = c1471y910;
                                        }
                                        a12.f7146c.c(new A0(s4));
                                        if (i38 == 2 && i36 == -1) {
                                            i36 = arrayList.size();
                                        }
                                        arrayList3 = arrayList;
                                        arrayList3.add(a12);
                                        i35 = i37;
                                    }
                                    arrayList = arrayList3;
                                    i6 = i10 + 1;
                                    c1471y9 = c1471y95;
                                    c1471y99 = c1471y93;
                                }
                                this.f7284x = i36;
                                this.f7285y = j8;
                                a1Arr = (A1[]) arrayList.toArray(new A1[0]);
                                this.f7282v = a1Arr;
                                int length = a1Arr.length;
                                long[][] jArr = new long[length];
                                int[] iArr = new int[length];
                                long[] jArr2 = new long[length];
                                boolean[] zArr = new boolean[length];
                                for (i7 = 0; i7 < a1Arr.length; i7++) {
                                    jArr[i7] = new long[a1Arr[i7].f7145b.f8505b];
                                    jArr2[i7] = a1Arr[i7].f7145b.f8508f[0];
                                }
                                long j10 = 0;
                                i8 = 0;
                                while (i8 < a1Arr.length) {
                                    long j11 = Long.MAX_VALUE;
                                    int i42 = -1;
                                    for (int i43 = 0; i43 < a1Arr.length; i43++) {
                                        if (!zArr[i43]) {
                                            long j12 = jArr2[i43];
                                            if (j12 <= j11) {
                                                i42 = i43;
                                                j11 = j12;
                                            }
                                        }
                                    }
                                    int i44 = iArr[i42];
                                    long[] jArr3 = jArr[i42];
                                    jArr3[i44] = j10;
                                    H1 h12 = a1Arr[i42].f7145b;
                                    boolean[] zArr2 = zArr;
                                    j10 += h12.f8507d[i44];
                                    int i45 = i44 + 1;
                                    iArr[i42] = i45;
                                    if (i45 < jArr3.length) {
                                        jArr2[i42] = h12.f8508f[i45];
                                    } else {
                                        zArr2[i42] = true;
                                        i8++;
                                    }
                                    zArr = zArr2;
                                }
                                this.f7283w = jArr;
                                this.f7281u.q();
                                this.f7281u.t(this);
                                arrayDeque.clear();
                                this.f7271k = 2;
                            }
                            c1471y92 = null;
                            C0980n1 k92 = c0936m1.k(1836476516);
                            k92.getClass();
                            int i342 = 1;
                            if (i18 == 1) {
                            }
                            C1471y9 c1471y992 = new C1471y9(-9223372036854775807L, AbstractC1287u1.a(k92.f13214c));
                            i6 = 0;
                            long j82 = -9223372036854775807L;
                            int i352 = 0;
                            int i362 = -1;
                            while (i6 < b2.size()) {
                            }
                            this.f7284x = i362;
                            this.f7285y = j82;
                            a1Arr = (A1[]) arrayList.toArray(new A1[0]);
                            this.f7282v = a1Arr;
                            int length2 = a1Arr.length;
                            long[][] jArr4 = new long[length2];
                            int[] iArr2 = new int[length2];
                            long[] jArr22 = new long[length2];
                            boolean[] zArr3 = new boolean[length2];
                            while (i7 < a1Arr.length) {
                            }
                            long j102 = 0;
                            i8 = 0;
                            while (i8 < a1Arr.length) {
                            }
                            this.f7283w = jArr4;
                            this.f7281u.q();
                            this.f7281u.t(this);
                            arrayDeque.clear();
                            this.f7271k = 2;
                        }
                    }
                }
                c1471y92 = null;
                C0980n1 k922 = c0936m1.k(1836476516);
                k922.getClass();
                int i3422 = 1;
                if (i18 == 1) {
                }
                C1471y9 c1471y9922 = new C1471y9(-9223372036854775807L, AbstractC1287u1.a(k922.f13214c));
                i6 = 0;
                long j822 = -9223372036854775807L;
                int i3522 = 0;
                int i3622 = -1;
                while (i6 < b2.size()) {
                }
                this.f7284x = i3622;
                this.f7285y = j822;
                a1Arr = (A1[]) arrayList.toArray(new A1[0]);
                this.f7282v = a1Arr;
                int length22 = a1Arr.length;
                long[][] jArr42 = new long[length22];
                int[] iArr22 = new int[length22];
                long[] jArr222 = new long[length22];
                boolean[] zArr32 = new boolean[length22];
                while (i7 < a1Arr.length) {
                }
                long j1022 = 0;
                i8 = 0;
                while (i8 < a1Arr.length) {
                }
                this.f7283w = jArr42;
                this.f7281u.q();
                this.f7281u.t(this);
                arrayDeque.clear();
                this.f7271k = 2;
            } else if (!arrayDeque.isEmpty()) {
                ((C0936m1) arrayDeque.peek()).e.add(c0936m1);
            }
        }
        if (this.f7271k != 2) {
            l();
        }
    }

    public B1(W1 w1, int i6) {
        this.f7263a = w1;
        this.f7264b = i6;
        C1104pu c1104pu = AbstractC1191ru.f14031l;
        this.f7270j = Iu.f8795o;
        this.f7271k = 0;
        this.f7268h = new D1();
        this.f7269i = new ArrayList();
        this.f7267f = new C0660fo(16);
        this.g = new ArrayDeque();
        this.f7265c = new C0660fo(AbstractC0821jb.f12643I);
        this.f7266d = new C0660fo(4);
        this.e = new C0660fo();
        this.f7276p = -1;
        this.f7281u = H.g;
        this.f7282v = new A1[0];
    }
}
