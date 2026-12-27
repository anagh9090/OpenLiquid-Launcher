package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.jG, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0819jG extends AbstractC0777iG {

    /* renamed from: A, reason: collision with root package name */
    public final boolean f12619A;

    /* renamed from: B, reason: collision with root package name */
    public final int f12620B;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f12621o;

    /* renamed from: p, reason: collision with root package name */
    public final C0601eG f12622p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f12623q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f12624r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f12625s;

    /* renamed from: t, reason: collision with root package name */
    public final int f12626t;

    /* renamed from: u, reason: collision with root package name */
    public final int f12627u;

    /* renamed from: v, reason: collision with root package name */
    public final int f12628v;

    /* renamed from: w, reason: collision with root package name */
    public final int f12629w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f12630x;

    /* renamed from: y, reason: collision with root package name */
    public final int f12631y;

    /* renamed from: z, reason: collision with root package name */
    public final boolean f12632z;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00bb A[EDGE_INSN: B:118:0x00bb->B:55:0x00bb BREAK  A[LOOP:0: B:47:0x00a0->B:116:0x00b8], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0085 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0819jG(int i6, C1219se c1219se, int i7, C0601eG c0601eG, int i8, boolean z5) {
        super(i6, c1219se, i7);
        int i9;
        boolean z6;
        boolean z7;
        float f6;
        boolean z8;
        int i10;
        int i11;
        int i12;
        int bitCount;
        int i13;
        boolean z9;
        int i14;
        Iu iu;
        boolean z10;
        boolean z11;
        A0 a02;
        String str;
        int i15;
        char c6;
        boolean z12;
        int i16;
        A0 a03;
        int i17;
        int i18;
        float f7;
        int i19;
        this.f12622p = c0601eG;
        int i20 = 1;
        if (true != c0601eG.f12007l) {
            i9 = 16;
        } else {
            i9 = 24;
        }
        if (z5) {
            A0 a04 = this.f12505n;
            int i21 = a04.f7135r;
            float f8 = a04.f7137t;
            if (f8 == -1.0f || f8 <= 2.1474836E9f) {
                z6 = true;
                this.f12621o = z6;
                if (z5 && (((i17 = (a03 = this.f12505n).f7135r) == -1 || i17 >= 0) && ((i18 = a03.f7136s) == -1 || i18 >= 0))) {
                    f7 = a03.f7137t;
                    if ((f7 != -1.0f || f7 >= 0.0f) && ((i19 = a03.f7126i) == -1 || i19 >= 0)) {
                        z7 = true;
                        this.f12623q = z7;
                        this.f12624r = Ct.t(i8, false);
                        A0 a05 = this.f12505n;
                        f6 = a05.f7137t;
                        if (f6 == -1.0f && f6 >= 10.0f) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        this.f12625s = z8;
                        this.f12626t = a05.f7126i;
                        i10 = a05.f7135r;
                        if (i10 == -1 && (i16 = a05.f7136s) != -1) {
                            i11 = i10 * i16;
                        } else {
                            i11 = -1;
                        }
                        this.f12627u = i11;
                        i12 = a05.f7124f;
                        int i22 = Integer.MAX_VALUE;
                        if (i12 == 0 && i12 == 0) {
                            bitCount = Integer.MAX_VALUE;
                        } else {
                            bitCount = Integer.bitCount(0);
                        }
                        this.f12629w = bitCount;
                        i13 = this.f12505n.f7124f;
                        if (i13 != 0 || (i13 & 1) != 0) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        this.f12630x = z9;
                        i14 = 0;
                        while (true) {
                            iu = c0601eG.f14110c;
                            if (i14 < iu.f8797n) {
                                String str2 = this.f12505n.f7130m;
                                if (str2 != null && str2.equals(iu.get(i14))) {
                                    i22 = i14;
                                    break;
                                }
                                i14++;
                            } else {
                                break;
                            }
                        }
                        this.f12628v = i22;
                        if ((i8 & 384) != 128) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        this.f12632z = z10;
                        if ((i8 & 64) != 64) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        this.f12619A = z11;
                        a02 = this.f12505n;
                        str = a02.f7130m;
                        if (str != null) {
                            i15 = 4;
                            switch (str.hashCode()) {
                                case -1851077871:
                                    if (str.equals("video/dolby-vision")) {
                                        c6 = 0;
                                        break;
                                    }
                                    c6 = 65535;
                                    break;
                                case -1662735862:
                                    if (str.equals("video/av01")) {
                                        c6 = 1;
                                        break;
                                    }
                                    c6 = 65535;
                                    break;
                                case -1662541442:
                                    if (str.equals("video/hevc")) {
                                        c6 = 2;
                                        break;
                                    }
                                    c6 = 65535;
                                    break;
                                case 1331836730:
                                    if (str.equals("video/avc")) {
                                        c6 = 4;
                                        break;
                                    }
                                    c6 = 65535;
                                    break;
                                case 1599127257:
                                    if (str.equals("video/x-vnd.on2.vp9")) {
                                        c6 = 3;
                                        break;
                                    }
                                    c6 = 65535;
                                    break;
                                default:
                                    c6 = 65535;
                                    break;
                            }
                            if (c6 != 0) {
                                if (c6 != 1) {
                                    if (c6 != 2) {
                                        if (c6 != 3) {
                                            if (c6 == 4) {
                                                i15 = 1;
                                            }
                                        } else {
                                            i15 = 2;
                                        }
                                    } else {
                                        i15 = 3;
                                    }
                                }
                            } else {
                                i15 = 5;
                            }
                            this.f12620B = i15;
                            if ((a02.f7124f & 16384) == 0) {
                                C0601eG c0601eG2 = this.f12622p;
                                if (Ct.t(i8, c0601eG2.f12011p) && ((z12 = this.f12621o) || c0601eG2.f12006k)) {
                                    if (Ct.t(i8, false) && this.f12623q && z12 && a02.f7126i != -1 && (i9 & i8) != 0) {
                                        i20 = 2;
                                    }
                                    this.f12631y = i20;
                                }
                            }
                            i20 = 0;
                            this.f12631y = i20;
                        }
                        i15 = 0;
                        this.f12620B = i15;
                        if ((a02.f7124f & 16384) == 0) {
                        }
                        i20 = 0;
                        this.f12631y = i20;
                    }
                }
                z7 = false;
                this.f12623q = z7;
                this.f12624r = Ct.t(i8, false);
                A0 a052 = this.f12505n;
                f6 = a052.f7137t;
                if (f6 == -1.0f) {
                }
                z8 = false;
                this.f12625s = z8;
                this.f12626t = a052.f7126i;
                i10 = a052.f7135r;
                if (i10 == -1) {
                }
                i11 = -1;
                this.f12627u = i11;
                i12 = a052.f7124f;
                int i222 = Integer.MAX_VALUE;
                if (i12 == 0) {
                }
                bitCount = Integer.bitCount(0);
                this.f12629w = bitCount;
                i13 = this.f12505n.f7124f;
                if (i13 != 0) {
                }
                z9 = true;
                this.f12630x = z9;
                i14 = 0;
                while (true) {
                    iu = c0601eG.f14110c;
                    if (i14 < iu.f8797n) {
                    }
                    i14++;
                }
                this.f12628v = i222;
                if ((i8 & 384) != 128) {
                }
                this.f12632z = z10;
                if ((i8 & 64) != 64) {
                }
                this.f12619A = z11;
                a02 = this.f12505n;
                str = a02.f7130m;
                if (str != null) {
                }
                i15 = 0;
                this.f12620B = i15;
                if ((a02.f7124f & 16384) == 0) {
                }
                i20 = 0;
                this.f12631y = i20;
            }
        }
        z6 = false;
        this.f12621o = z6;
        if (z5) {
            f7 = a03.f7137t;
            if (f7 != -1.0f) {
            }
            z7 = true;
            this.f12623q = z7;
            this.f12624r = Ct.t(i8, false);
            A0 a0522 = this.f12505n;
            f6 = a0522.f7137t;
            if (f6 == -1.0f) {
            }
            z8 = false;
            this.f12625s = z8;
            this.f12626t = a0522.f7126i;
            i10 = a0522.f7135r;
            if (i10 == -1) {
            }
            i11 = -1;
            this.f12627u = i11;
            i12 = a0522.f7124f;
            int i2222 = Integer.MAX_VALUE;
            if (i12 == 0) {
            }
            bitCount = Integer.bitCount(0);
            this.f12629w = bitCount;
            i13 = this.f12505n.f7124f;
            if (i13 != 0) {
            }
            z9 = true;
            this.f12630x = z9;
            i14 = 0;
            while (true) {
                iu = c0601eG.f14110c;
                if (i14 < iu.f8797n) {
                }
                i14++;
            }
            this.f12628v = i2222;
            if ((i8 & 384) != 128) {
            }
            this.f12632z = z10;
            if ((i8 & 64) != 64) {
            }
            this.f12619A = z11;
            a02 = this.f12505n;
            str = a02.f7130m;
            if (str != null) {
            }
            i15 = 0;
            this.f12620B = i15;
            if ((a02.f7124f & 16384) == 0) {
            }
            i20 = 0;
            this.f12631y = i20;
        }
        z7 = false;
        this.f12623q = z7;
        this.f12624r = Ct.t(i8, false);
        A0 a05222 = this.f12505n;
        f6 = a05222.f7137t;
        if (f6 == -1.0f) {
        }
        z8 = false;
        this.f12625s = z8;
        this.f12626t = a05222.f7126i;
        i10 = a05222.f7135r;
        if (i10 == -1) {
        }
        i11 = -1;
        this.f12627u = i11;
        i12 = a05222.f7124f;
        int i22222 = Integer.MAX_VALUE;
        if (i12 == 0) {
        }
        bitCount = Integer.bitCount(0);
        this.f12629w = bitCount;
        i13 = this.f12505n.f7124f;
        if (i13 != 0) {
        }
        z9 = true;
        this.f12630x = z9;
        i14 = 0;
        while (true) {
            iu = c0601eG.f14110c;
            if (i14 < iu.f8797n) {
            }
            i14++;
        }
        this.f12628v = i22222;
        if ((i8 & 384) != 128) {
        }
        this.f12632z = z10;
        if ((i8 & 64) != 64) {
        }
        this.f12619A = z11;
        a02 = this.f12505n;
        str = a02.f7130m;
        if (str != null) {
        }
        i15 = 0;
        this.f12620B = i15;
        if ((a02.f7124f & 16384) == 0) {
        }
        i20 = 0;
        this.f12631y = i20;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0777iG
    public final int a() {
        return this.f12631y;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0777iG
    public final /* bridge */ /* synthetic */ boolean b(AbstractC0777iG abstractC0777iG) {
        C0819jG c0819jG = (C0819jG) abstractC0777iG;
        if (AbstractC1230sp.c(this.f12505n.f7130m, c0819jG.f12505n.f7130m)) {
            this.f12622p.getClass();
            if (this.f12632z == c0819jG.f12632z && this.f12619A == c0819jG.f12619A) {
                return true;
            }
            return false;
        }
        return false;
    }
}
