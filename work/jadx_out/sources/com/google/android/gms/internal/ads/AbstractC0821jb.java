package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import k0.AbstractC1854a;

/* renamed from: com.google.android.gms.internal.ads.jb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0821jb {

    /* renamed from: F, reason: collision with root package name */
    public static r2.l f12640F;

    /* renamed from: G, reason: collision with root package name */
    public static g2.g f12641G;

    /* renamed from: N, reason: collision with root package name */
    public static final Pq f12648N;

    /* renamed from: v, reason: collision with root package name */
    public static final Lj f12669v;

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f12650a = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f12651b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f12652c = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f12653d = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};
    public static final int[] e = {44100, 48000, 32000};

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f12654f = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};
    public static final int[] g = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};

    /* renamed from: h, reason: collision with root package name */
    public static final int[] f12655h = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};

    /* renamed from: i, reason: collision with root package name */
    public static final int[] f12656i = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};

    /* renamed from: j, reason: collision with root package name */
    public static final int[] f12657j = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    /* renamed from: k, reason: collision with root package name */
    public static final C1110q f12658k = new C1110q(15);

    /* renamed from: l, reason: collision with root package name */
    public static final H5 f12659l = new H5(0);

    /* renamed from: m, reason: collision with root package name */
    public static final H5 f12660m = new H5(10);

    /* renamed from: n, reason: collision with root package name */
    public static final H5 f12661n = new H5(12);

    /* renamed from: o, reason: collision with root package name */
    public static final H5 f12662o = new H5(14);

    /* renamed from: p, reason: collision with root package name */
    public static final H5 f12663p = new H5(16);

    /* renamed from: q, reason: collision with root package name */
    public static final H5 f12664q = new H5(25);

    /* renamed from: r, reason: collision with root package name */
    public static final H5 f12665r = new H5(27);

    /* renamed from: s, reason: collision with root package name */
    public static final H5 f12666s = new H5(29);

    /* renamed from: t, reason: collision with root package name */
    public static final byte[] f12667t = {0, 0, 0, 1};

    /* renamed from: u, reason: collision with root package name */
    public static final String[] f12668u = {"", "A", "B", "C"};

    /* renamed from: w, reason: collision with root package name */
    public static final Lj f12670w = new Lj(9);

    /* renamed from: x, reason: collision with root package name */
    public static final Lj f12671x = new Lj(11);

    /* renamed from: y, reason: collision with root package name */
    public static final Lj f12672y = new Lj(13);

    /* renamed from: z, reason: collision with root package name */
    public static final Lj f12673z = new Lj(15);

    /* renamed from: A, reason: collision with root package name */
    public static final Lj f12635A = new Lj(17);

    /* renamed from: B, reason: collision with root package name */
    public static final Object f12636B = new Object();

    /* renamed from: C, reason: collision with root package name */
    public static final Lj f12637C = new Lj(21);

    /* renamed from: D, reason: collision with root package name */
    public static final Lj f12638D = new Lj(27);

    /* renamed from: E, reason: collision with root package name */
    public static final Lj f12639E = new Lj(29);

    /* renamed from: H, reason: collision with root package name */
    public static final Object f12642H = new Object();

    /* renamed from: I, reason: collision with root package name */
    public static final byte[] f12643I = {0, 0, 0, 1};

    /* renamed from: J, reason: collision with root package name */
    public static final float[] f12644J = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* renamed from: K, reason: collision with root package name */
    public static final Object f12645K = new Object();

    /* renamed from: L, reason: collision with root package name */
    public static int[] f12646L = new int[10];

    /* renamed from: M, reason: collision with root package name */
    public static final Pq f12647M = new Pq(4);

    /* renamed from: O, reason: collision with root package name */
    public static final C0585e0 f12649O = new C0585e0(4);

    static {
        int i6 = 6;
        f12669v = new Lj(i6);
        f12648N = new Pq(i6);
    }

    public static void A(String str, Throwable th) {
        synchronized (f12636B) {
            d(str, th);
        }
    }

    public static String B(int i6, int i7, int i8, int i9, int i10) {
        if (i6 == 2) {
            return String.format(Locale.US, "%c%c%c", Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9));
        }
        return String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(i10));
    }

    public static Charset C(int i6) {
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    return AbstractC1498yt.f15669b;
                }
                return AbstractC1498yt.f15670c;
            }
            return AbstractC1498yt.f15671d;
        }
        return AbstractC1498yt.f15672f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0046, code lost:
    
        r4 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean D(C0660fo c0660fo, int i6, int i7, boolean z5) {
        boolean z6;
        int w5;
        long w6;
        int i8;
        int i9;
        int i10 = c0660fo.f12172b;
        while (true) {
            try {
                z6 = true;
                z6 = true;
                int i11 = 1;
                int i12 = 1;
                if (c0660fo.n() < i7) {
                    break;
                }
                if (i6 >= 3) {
                    w5 = c0660fo.p();
                    w6 = c0660fo.C();
                    i8 = c0660fo.y();
                } else {
                    w5 = c0660fo.w();
                    w6 = c0660fo.w();
                    i8 = 0;
                }
                if (w5 != 0 || w6 != 0 || i8 != 0) {
                    if (i6 == 4 && !z5) {
                        if ((8421504 & w6) != 0) {
                            break;
                        }
                        long j6 = ((w6 >> 16) & 255) << 14;
                        w6 = ((w6 >> 24) << 21) | j6 | (w6 & 255) | (((w6 >> 8) & 255) << 7);
                    }
                    if (i6 == 4) {
                        if ((i8 & 64) == 0) {
                            i11 = 0;
                        }
                        int i13 = i11;
                        i12 = i8 & 1;
                        i9 = i13;
                    } else {
                        if (i6 == 3) {
                            if ((i8 & 32) != 0) {
                                i9 = 1;
                            } else {
                                i9 = 0;
                            }
                            if ((i8 & 128) != 0) {
                            }
                        } else {
                            i9 = 0;
                        }
                        i12 = 0;
                    }
                    if (i12 != 0) {
                        i9 += 4;
                    }
                    if (w6 >= i9 && c0660fo.n() >= w6) {
                        c0660fo.j((int) w6);
                    }
                }
            } finally {
                c0660fo.i(i10);
            }
        }
        return z6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:215:0x0262, code lost:
    
        if (r8 == 67) goto L149;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x04d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static O0 E(int i6, C0660fo c0660fo, boolean z5, C1110q c1110q) {
        int i7;
        int w5;
        int i8;
        int i9;
        int i10;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        int i11;
        int i12;
        O0 o02;
        int i13;
        O0 i02;
        O0 r02;
        boolean z10;
        boolean z11;
        long j6;
        long j7;
        int q5;
        String j8;
        byte[] copyOfRange;
        byte[] copyOfRange2;
        byte[] copyOfRange3;
        boolean z12;
        boolean z13;
        int u4 = c0660fo.u();
        int u5 = c0660fo.u();
        int u6 = c0660fo.u();
        if (i6 >= 3) {
            i7 = c0660fo.u();
        } else {
            i7 = 0;
        }
        if (i6 == 4) {
            w5 = c0660fo.x();
            if (!z5) {
                w5 = ((w5 >> 24) << 21) | (w5 & 255) | (((w5 >> 8) & 255) << 7) | (((w5 >> 16) & 255) << 14);
            }
        } else if (i6 == 3) {
            w5 = c0660fo.x();
        } else {
            w5 = c0660fo.w();
        }
        if (i6 >= 3) {
            i8 = c0660fo.y();
        } else {
            i8 = 0;
        }
        if (u4 == 0 && u5 == 0 && u6 == 0 && i7 == 0 && w5 == 0 && i8 == 0) {
            c0660fo.i(c0660fo.f12173c);
            return null;
        }
        int o5 = c0660fo.o() + w5;
        if (o5 > c0660fo.f12173c) {
            x("Frame size exceeds remaining tag data");
            c0660fo.i(c0660fo.f12173c);
            return null;
        }
        if (c1110q == null) {
            if (i6 == 3) {
                int i14 = i8 & 64;
                if ((i8 & 128) != 0) {
                    i9 = 1;
                } else {
                    i9 = 0;
                }
                if (i14 != 0) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if ((i8 & 32) != 0) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z7 = z12;
                z8 = false;
                z6 = z13;
                i10 = i9;
            } else if (i6 == 4) {
                if ((i8 & 64) != 0) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if ((i8 & 8) != 0) {
                    i11 = 1;
                } else {
                    i11 = 0;
                }
                if ((i8 & 4) != 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if ((i8 & 2) != 0) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                i10 = i8 & 1;
                int i15 = i11;
                z6 = z9;
                i9 = i15;
            } else {
                i9 = 0;
                i10 = 0;
                z6 = false;
                z7 = false;
                z8 = false;
            }
            if (i9 == 0 && !z7) {
                if (z6) {
                    c0660fo.j(1);
                    w5--;
                }
                if (i10 != 0) {
                    c0660fo.j(4);
                    w5 -= 4;
                }
                if (z8) {
                    w5 = t(w5, c0660fo);
                }
                try {
                    try {
                    } catch (Throwable th) {
                        c0660fo.i(o5);
                        throw th;
                    }
                } catch (Exception e4) {
                    e = e4;
                    i12 = u4;
                    c0660fo.i(o5);
                    o02 = null;
                    if (o02 == null) {
                    }
                    return o02;
                } catch (OutOfMemoryError e6) {
                    e = e6;
                    i12 = u4;
                    c0660fo.i(o5);
                    o02 = null;
                    if (o02 == null) {
                    }
                    return o02;
                }
                if (u4 == 84 && u5 == 88 && u6 == 88 && (i6 == 2 || i7 == 88)) {
                    if (w5 > 0) {
                        int u7 = c0660fo.u();
                        int i16 = w5 - 1;
                        byte[] bArr = new byte[i16];
                        c0660fo.e(bArr, 0, i16);
                        int n2 = n(bArr, 0, u7);
                        i02 = new T0("TXXX", new String(bArr, 0, n2, C(u7)), w(bArr, u7, n2 + m(u7)));
                        i12 = u4;
                    }
                    i12 = u4;
                    i02 = null;
                } else {
                    if (u4 == 84) {
                        String B5 = B(i6, 84, u5, u6, i7);
                        if (w5 <= 0) {
                            i12 = u4;
                            i02 = null;
                        } else {
                            int u8 = c0660fo.u();
                            int i17 = w5 - 1;
                            byte[] bArr2 = new byte[i17];
                            c0660fo.e(bArr2, 0, i17);
                            i12 = u4;
                            i02 = new T0(B5, null, w(bArr2, u8, 0));
                        }
                    } else {
                        if (u4 == 87) {
                            if (u5 != 88 || u6 != 88 || (i6 != 2 && i7 != 88)) {
                                i13 = 87;
                            }
                            int u9 = c0660fo.u();
                            int i18 = w5 - 1;
                            byte[] bArr3 = new byte[i18];
                            c0660fo.e(bArr3, 0, i18);
                            int n5 = n(bArr3, 0, u9);
                            String str = new String(bArr3, 0, n5, C(u9));
                            int m5 = n5 + m(u9);
                            i02 = new U0("WXXX", str, z(bArr3, m5, q(m5, bArr3), AbstractC1498yt.f15669b));
                            i12 = u4;
                        } else {
                            i13 = u4;
                        }
                        if (i13 == 87) {
                            String B6 = B(i6, 87, u5, u6, i7);
                            byte[] bArr4 = new byte[w5];
                            c0660fo.e(bArr4, 0, w5);
                            i02 = new U0(B6, null, new String(bArr4, 0, q(0, bArr4), AbstractC1498yt.f15669b));
                        } else {
                            if (i13 == 80) {
                                if (u5 == 82 && u6 == 73 && i7 == 86) {
                                    byte[] bArr5 = new byte[w5];
                                    c0660fo.e(bArr5, 0, w5);
                                    int q6 = q(0, bArr5);
                                    String str2 = new String(bArr5, 0, q6, AbstractC1498yt.f15669b);
                                    int i19 = q6 + 1;
                                    if (w5 <= i19) {
                                        copyOfRange3 = AbstractC1230sp.f14162f;
                                    } else {
                                        copyOfRange3 = Arrays.copyOfRange(bArr5, i19, w5);
                                    }
                                    i02 = new S0(str2, copyOfRange3);
                                } else {
                                    i13 = 80;
                                }
                            }
                            if (i13 == 71) {
                                if (u5 != 69 || u6 != 79 || (i7 != 66 && i6 != 2)) {
                                    i13 = 71;
                                }
                                int u10 = c0660fo.u();
                                Charset C2 = C(u10);
                                int i20 = w5 - 1;
                                byte[] bArr6 = new byte[i20];
                                c0660fo.e(bArr6, 0, i20);
                                int q7 = q(0, bArr6);
                                String e7 = AbstractC0734ha.e(new String(bArr6, 0, q7, AbstractC1498yt.f15669b));
                                int i21 = q7 + 1;
                                int n6 = n(bArr6, i21, u10);
                                String z14 = z(bArr6, i21, n6, C2);
                                int m6 = n6 + m(u10);
                                int n7 = n(bArr6, m6, u10);
                                String z15 = z(bArr6, m6, n7, C2);
                                int m7 = n7 + m(u10);
                                if (i20 <= m7) {
                                    copyOfRange2 = AbstractC1230sp.f14162f;
                                } else {
                                    copyOfRange2 = Arrays.copyOfRange(bArr6, m7, i20);
                                }
                                i12 = u4;
                                i02 = new M0(e7, z14, z15, copyOfRange2);
                            }
                            try {
                                if (i6 == 2) {
                                    if (i13 == 80 && u5 == 73 && u6 == 67) {
                                        int u11 = c0660fo.u();
                                        Charset C5 = C(u11);
                                        int i22 = w5 - 1;
                                        byte[] bArr7 = new byte[i22];
                                        c0660fo.e(bArr7, 0, i22);
                                        if (i6 == 2) {
                                            i12 = u4;
                                            String concat = "image/".concat(String.valueOf(L.j(new String(bArr7, 0, 3, AbstractC1498yt.f15669b))));
                                            if ("image/jpg".equals(concat)) {
                                                concat = "image/jpeg";
                                            }
                                            j8 = concat;
                                            q5 = 2;
                                        } else {
                                            i12 = u4;
                                            q5 = q(0, bArr7);
                                            j8 = L.j(new String(bArr7, 0, q5, AbstractC1498yt.f15669b));
                                            if (j8.indexOf(47) == -1) {
                                                j8 = "image/".concat(j8);
                                            }
                                        }
                                        int i23 = bArr7[q5 + 1] & 255;
                                        int i24 = q5 + 2;
                                        int n8 = n(bArr7, i24, u11);
                                        String str3 = new String(bArr7, i24, n8 - i24, C5);
                                        int m8 = n8 + m(u11);
                                        if (i22 <= m8) {
                                            copyOfRange = AbstractC1230sp.f14162f;
                                        } else {
                                            copyOfRange = Arrays.copyOfRange(bArr7, m8, i22);
                                        }
                                        i02 = new H0(j8, str3, i23, copyOfRange);
                                    }
                                    i12 = u4;
                                    if (i13 != 67 && u5 == 79 && u6 == 77 && (i7 == 77 || i6 == 2)) {
                                        if (w5 < 4) {
                                            i02 = null;
                                        } else {
                                            int u12 = c0660fo.u();
                                            Charset C6 = C(u12);
                                            byte[] bArr8 = new byte[3];
                                            c0660fo.e(bArr8, 0, 3);
                                            String str4 = new String(bArr8, 0, 3);
                                            int i25 = w5 - 4;
                                            byte[] bArr9 = new byte[i25];
                                            c0660fo.e(bArr9, 0, i25);
                                            int n9 = n(bArr9, 0, u12);
                                            String str5 = new String(bArr9, 0, n9, C6);
                                            int m9 = n9 + m(u12);
                                            i02 = new L0(str4, str5, z(bArr9, m9, n(bArr9, m9, u12), C6));
                                        }
                                    } else {
                                        if (i13 != 67 && u5 == 72 && u6 == 65 && i7 == 80) {
                                            int o6 = c0660fo.o();
                                            int q8 = q(o6, c0660fo.k());
                                            String str6 = new String(c0660fo.k(), o6, q8 - o6, AbstractC1498yt.f15669b);
                                            c0660fo.i(q8 + 1);
                                            int p5 = c0660fo.p();
                                            int p6 = c0660fo.p();
                                            long C7 = c0660fo.C();
                                            if (C7 == 4294967295L) {
                                                j6 = -1;
                                            } else {
                                                j6 = C7;
                                            }
                                            long C8 = c0660fo.C();
                                            if (C8 == 4294967295L) {
                                                j7 = -1;
                                            } else {
                                                j7 = C8;
                                            }
                                            ArrayList arrayList = new ArrayList();
                                            int i26 = o6 + w5;
                                            while (c0660fo.o() < i26) {
                                                O0 E5 = E(i6, c0660fo, z5, null);
                                                if (E5 != null) {
                                                    arrayList.add(E5);
                                                }
                                            }
                                            r02 = new J0(str6, p5, p6, j6, j7, (O0[]) arrayList.toArray(new O0[0]));
                                        } else if (i13 != 67 && u5 == 84 && u6 == 79 && i7 == 67) {
                                            int o7 = c0660fo.o();
                                            int q9 = q(o7, c0660fo.k());
                                            String str7 = new String(c0660fo.k(), o7, q9 - o7, AbstractC1498yt.f15669b);
                                            c0660fo.i(q9 + 1);
                                            int u13 = c0660fo.u();
                                            if ((u13 & 2) != 0) {
                                                z10 = true;
                                            } else {
                                                z10 = false;
                                            }
                                            int i27 = u13 & 1;
                                            int u14 = c0660fo.u();
                                            String[] strArr = new String[u14];
                                            int i28 = 0;
                                            while (i28 < u14) {
                                                int o8 = c0660fo.o();
                                                int q10 = q(o8, c0660fo.k());
                                                strArr[i28] = new String(c0660fo.k(), o8, q10 - o8, AbstractC1498yt.f15669b);
                                                c0660fo.i(q10 + 1);
                                                i28++;
                                                o7 = o7;
                                                u14 = u14;
                                                str7 = str7;
                                            }
                                            int i29 = o7;
                                            String str8 = str7;
                                            ArrayList arrayList2 = new ArrayList();
                                            int i30 = i29 + w5;
                                            while (c0660fo.o() < i30) {
                                                O0 E6 = E(i6, c0660fo, z5, null);
                                                if (E6 != null) {
                                                    arrayList2.add(E6);
                                                }
                                            }
                                            O0[] o0Arr = (O0[]) arrayList2.toArray(new O0[0]);
                                            if (1 != i27) {
                                                z11 = false;
                                            } else {
                                                z11 = true;
                                            }
                                            r02 = new K0(str8, z10, z11, strArr, o0Arr);
                                        } else if (i13 != 77 && u5 == 76 && u6 == 76 && i7 == 84) {
                                            int y5 = c0660fo.y();
                                            int w6 = c0660fo.w();
                                            int w7 = c0660fo.w();
                                            int u15 = c0660fo.u();
                                            int u16 = c0660fo.u();
                                            C0542d0 c0542d0 = new C0542d0();
                                            c0542d0.q(c0660fo);
                                            int i31 = ((w5 - 10) * 8) / (u15 + u16);
                                            int[] iArr = new int[i31];
                                            int[] iArr2 = new int[i31];
                                            for (int i32 = 0; i32 < i31; i32++) {
                                                int f6 = c0542d0.f(u15);
                                                int f7 = c0542d0.f(u16);
                                                iArr[i32] = f6;
                                                iArr2[i32] = f7;
                                            }
                                            r02 = new R0(y5, w6, w7, iArr, iArr2);
                                        } else {
                                            String B7 = B(i6, i13, u5, u6, i7);
                                            byte[] bArr10 = new byte[w5];
                                            c0660fo.e(bArr10, 0, w5);
                                            i02 = new I0(B7, bArr10);
                                        }
                                        i02 = r02;
                                    }
                                } else {
                                    if (i13 == 65) {
                                        if (u5 == 80) {
                                            if (u6 == 73) {
                                            }
                                        }
                                    }
                                    i12 = u4;
                                    if (i13 != 67) {
                                    }
                                    if (i13 != 67) {
                                    }
                                    if (i13 != 67) {
                                    }
                                    if (i13 != 77) {
                                    }
                                    String B72 = B(i6, i13, u5, u6, i7);
                                    byte[] bArr102 = new byte[w5];
                                    c0660fo.e(bArr102, 0, w5);
                                    i02 = new I0(B72, bArr102);
                                }
                            } catch (Exception e8) {
                                e = e8;
                                c0660fo.i(o5);
                                o02 = null;
                                if (o02 == null) {
                                }
                                return o02;
                            } catch (OutOfMemoryError e9) {
                                e = e9;
                                c0660fo.i(o5);
                                o02 = null;
                                if (o02 == null) {
                                }
                                return o02;
                            }
                        }
                        i12 = u4;
                    }
                    if (o02 == null) {
                        A("Failed to decode frame: id=" + B(i6, i12, u5, u6, i7) + ", frameSize=" + w5, e);
                    }
                    return o02;
                }
                c0660fo.i(o5);
                o02 = i02;
                e = null;
                if (o02 == null) {
                }
                return o02;
            }
            x("Skipping unsupported compressed or encrypted frame");
            c0660fo.i(o5);
            return null;
        }
        c0660fo.i(o5);
        return null;
    }

    public static int a(byte[] bArr, int i6, int i7, boolean[] zArr) {
        boolean z5;
        boolean z6;
        boolean z7;
        int i8 = i7 - i6;
        boolean z8 = false;
        if (i8 >= 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.W(z5);
        if (i8 == 0) {
            return i7;
        }
        if (zArr[0]) {
            y(zArr);
            return i6 - 3;
        }
        if (i8 > 1 && zArr[1] && bArr[i6] == 1) {
            y(zArr);
            return i6 - 2;
        }
        if (i8 > 2 && zArr[2] && bArr[i6] == 0 && bArr[i6 + 1] == 1) {
            y(zArr);
            return i6 - 1;
        }
        int i9 = i7 - 1;
        int i10 = i6 + 2;
        while (i10 < i9) {
            byte b2 = bArr[i10];
            if ((b2 & 254) == 0) {
                int i11 = i10 - 2;
                if (bArr[i11] == 0 && bArr[i10 - 1] == 0 && b2 == 1) {
                    y(zArr);
                    return i11;
                }
                i10 = i11;
            }
            i10 += 3;
        }
        if (i8 <= 2 ? !(i8 != 2 ? !zArr[1] || bArr[i9] != 1 : !zArr[2] || bArr[i7 - 2] != 0 || bArr[i9] != 1) : !(bArr[i7 - 3] != 0 || bArr[i7 - 2] != 0 || bArr[i9] != 1)) {
            z6 = true;
        } else {
            z6 = false;
        }
        zArr[0] = z6;
        if (i8 <= 1 ? !(!zArr[2] || bArr[i9] != 0) : !(bArr[i7 - 2] != 0 || bArr[i9] != 0)) {
            z7 = true;
        } else {
            z7 = false;
        }
        zArr[1] = z7;
        if (bArr[i9] == 0) {
            z8 = true;
        }
        zArr[2] = z8;
        return i7;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0030, code lost:
    
        if (r10.v() != false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0032, code lost:
    
        r2 = r10.f(10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003c, code lost:
    
        if (r10.v() == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0042, code lost:
    
        if (r10.f(3) <= 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0044, code lost:
    
        r10.t(2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0052, code lost:
    
        if (true == r10.v()) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        r5 = 44100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005b, code lost:
    
        r10 = r10.f(4);
        r9 = com.google.android.gms.internal.ads.AbstractC0821jb.f12652c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0061, code lost:
    
        if (r5 != 44100) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0065, code lost:
    
        if (r10 != 13) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0067, code lost:
    
        r10 = r9[13];
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x009e, code lost:
    
        return new I2.F(r5, r0, r10, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006b, code lost:
    
        if (r5 != 48000) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006f, code lost:
    
        if (r10 >= 14) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0071, code lost:
    
        r7 = r9[r10];
        r2 = r2 % 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0077, code lost:
    
        if (r2 == 1) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007b, code lost:
    
        if (r2 == 2) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007d, code lost:
    
        if (r2 == 3) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x007f, code lost:
    
        if (r2 == 4) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0082, code lost:
    
        if (r10 == 3) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0084, code lost:
    
        if (r10 == 8) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0086, code lost:
    
        if (r10 != 11) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0088, code lost:
    
        r10 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0095, code lost:
    
        r10 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x008b, code lost:
    
        if (r10 == 8) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x008d, code lost:
    
        if (r10 != 11) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0090, code lost:
    
        if (r10 == 3) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0092, code lost:
    
        if (r10 != 8) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0097, code lost:
    
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0058, code lost:
    
        r5 = 48000;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if (r10.f(2) == 3) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0029, code lost:
    
        r10.f(2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static I2.F b(C0542d0 c0542d0) {
        int i6;
        int f6 = c0542d0.f(16);
        int f7 = c0542d0.f(16);
        if (f7 == 65535) {
            f7 = c0542d0.f(24);
            i6 = 7;
        } else {
            i6 = 4;
        }
        int i7 = f7 + i6;
        if (f6 == 44097) {
            i7 += 2;
        }
    }

    public static void c(long j6, C0660fo c0660fo, InterfaceC0455b0[] interfaceC0455b0Arr) {
        int i6;
        int i7;
        boolean z5;
        while (true) {
            boolean z6 = true;
            if (c0660fo.n() > 1) {
                int i8 = 0;
                while (true) {
                    if (c0660fo.n() == 0) {
                        i6 = -1;
                        break;
                    }
                    int u4 = c0660fo.u();
                    i8 += u4;
                    if (u4 != 255) {
                        i6 = i8;
                        break;
                    }
                }
                int i9 = 0;
                while (true) {
                    if (c0660fo.n() == 0) {
                        i9 = -1;
                        break;
                    }
                    int u5 = c0660fo.u();
                    i9 += u5;
                    if (u5 != 255) {
                        break;
                    }
                }
                int i10 = c0660fo.f12172b + i9;
                if (i9 != -1 && i9 <= c0660fo.n()) {
                    if (i6 == 4 && i9 >= 8) {
                        int u6 = c0660fo.u();
                        int y5 = c0660fo.y();
                        if (y5 == 49) {
                            i7 = c0660fo.p();
                            y5 = 49;
                        } else {
                            i7 = 0;
                        }
                        int u7 = c0660fo.u();
                        if (y5 == 47) {
                            c0660fo.j(1);
                            y5 = 47;
                        }
                        if (u6 != 181 || ((y5 != 49 && y5 != 47) || u7 != 3)) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        if (y5 == 49) {
                            if (i7 != 1195456820) {
                                z6 = false;
                            }
                            z5 &= z6;
                        }
                        if (z5) {
                            j(j6, c0660fo, interfaceC0455b0Arr);
                        }
                    }
                } else {
                    x("Skipping remainder of malformed SEI NAL unit.");
                    i10 = c0660fo.f12173c;
                }
                c0660fo.i(i10);
            } else {
                return;
            }
        }
    }

    public static void d(String str, Throwable th) {
        String replace;
        String str2;
        if (th == null) {
            str2 = null;
        } else {
            synchronized (f12636B) {
                Throwable th2 = th;
                while (true) {
                    if (th2 != null) {
                        try {
                            if (th2 instanceof UnknownHostException) {
                                replace = "UnknownHostException (no network)";
                                break;
                            }
                            th2 = th2.getCause();
                        } finally {
                        }
                    } else {
                        replace = Log.getStackTraceString(th).trim().replace("\t", "    ");
                        break;
                    }
                }
            }
            str2 = replace;
        }
        if (!TextUtils.isEmpty(str2)) {
            str2.replace("\n", "\n  ");
        }
    }

    public static int e(int i6) {
        boolean z5;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        if ((i6 & (-2097152)) == -2097152) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z5 || (i7 = (i6 >>> 19) & 3) == 1 || (i8 = (i6 >>> 17) & 3) == 0 || (i9 = (i6 >>> 12) & 15) == 0 || i9 == 15 || (i10 = (i6 >>> 10) & 3) == 3) {
            return -1;
        }
        int i13 = i9 - 1;
        int i14 = e[i10];
        if (i7 == 2) {
            i14 /= 2;
        } else if (i7 == 0) {
            i14 /= 4;
        }
        int i15 = (i6 >>> 9) & 1;
        if (i8 == 3) {
            if (i7 == 3) {
                i12 = f12654f[i13];
            } else {
                i12 = g[i13];
            }
            return (((i12 * 12) / i14) + i15) * 4;
        }
        if (i7 == 3) {
            if (i8 == 2) {
                i11 = f12655h[i13];
            } else {
                i11 = f12656i[i13];
            }
        } else {
            i11 = f12657j[i13];
        }
        int i16 = 144;
        if (i7 == 3) {
            return ((i11 * 144) / i14) + i15;
        }
        if (i8 == 1) {
            i16 = 72;
        }
        return ((i16 * i11) / i14) + i15;
    }

    public static int f(int i6, byte[] bArr) {
        int i7;
        synchronized (f12645K) {
            int i8 = 0;
            int i9 = 0;
            while (i8 < i6) {
                while (true) {
                    try {
                        if (i8 < i6 - 2) {
                            int i10 = i8 + 1;
                            if (bArr[i8] == 0 && bArr[i10] == 0 && bArr[i8 + 2] == 3) {
                                break;
                            }
                            i8 = i10;
                        } else {
                            i8 = i6;
                            break;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i8 < i6) {
                    int[] iArr = f12646L;
                    int length = iArr.length;
                    if (length <= i9) {
                        f12646L = Arrays.copyOf(iArr, length + length);
                    }
                    f12646L[i9] = i8;
                    i8 += 3;
                    i9++;
                }
            }
            i7 = i6 - i9;
            int i11 = 0;
            int i12 = 0;
            for (int i13 = 0; i13 < i9; i13++) {
                int i14 = f12646L[i13] - i11;
                System.arraycopy(bArr, i11, bArr, i12, i14);
                int i15 = i12 + i14;
                int i16 = i15 + 1;
                bArr[i15] = 0;
                i12 = i15 + 2;
                bArr[i16] = 0;
                i11 += i14 + 3;
            }
            System.arraycopy(bArr, i11, bArr, i12, i7 - i12);
        }
        return i7;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b8, code lost:
    
        if (r11 != 3) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C1241t g(C0542d0 c0542d0, boolean z5) {
        int f6 = c0542d0.f(5);
        if (f6 == 31) {
            f6 = c0542d0.f(6) + 32;
        }
        int r5 = r(c0542d0);
        int f7 = c0542d0.f(4);
        String j6 = Up.j(f6, "mp4a.40.");
        int i6 = 22;
        if (f6 == 5 || f6 == 29) {
            r5 = r(c0542d0);
            int f8 = c0542d0.f(5);
            if (f8 == 31) {
                f8 = c0542d0.f(6) + 32;
            }
            f6 = f8;
            if (f6 == 22) {
                f7 = c0542d0.f(4);
            }
        }
        if (z5) {
            int i7 = 3;
            if (f6 != 1 && f6 != 2 && f6 != 3 && f6 != 4 && f6 != 6 && f6 != 7 && f6 != 17) {
                switch (f6) {
                    case 19:
                    case 20:
                    case C0898l7.zzm /* 21 */:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw C1303ua.b("Unsupported audio object type: " + f6);
                }
            }
            if (c0542d0.v()) {
                x("Unexpected frameLengthFlag = 1");
            }
            if (c0542d0.v()) {
                c0542d0.t(14);
            }
            boolean v5 = c0542d0.v();
            if (f7 != 0) {
                if (f6 != 6) {
                    if (f6 == 20) {
                        f6 = 20;
                    }
                    if (v5) {
                        if (f6 == 22) {
                            c0542d0.t(16);
                        } else {
                            i6 = f6;
                        }
                        if (i6 == 17 || i6 == 19 || i6 == 20 || i6 == 23) {
                            c0542d0.t(3);
                        }
                        c0542d0.t(1);
                    }
                    switch (f6) {
                        case 17:
                        case 19:
                        case 20:
                        case C0898l7.zzm /* 21 */:
                        case 22:
                        case 23:
                            int f9 = c0542d0.f(2);
                            if (f9 == 2) {
                                i7 = f9;
                            }
                            throw C1303ua.b("Unsupported epConfig: " + i7);
                    }
                }
                c0542d0.t(3);
                if (v5) {
                }
                switch (f6) {
                }
            } else {
                throw new UnsupportedOperationException();
            }
        }
        int i8 = f12651b[f7];
        if (i8 != -1) {
            return new C1241t(j6, r5, i8);
        }
        throw C1303ua.a(null, null);
    }

    public static String h(int i6, boolean z5, int i7, int i8, int[] iArr, int i9) {
        char c6;
        String str = f12668u[i6];
        Integer valueOf = Integer.valueOf(i7);
        Integer valueOf2 = Integer.valueOf(i8);
        if (true != z5) {
            c6 = 'L';
        } else {
            c6 = 'H';
        }
        StringBuilder sb = new StringBuilder(String.format(Locale.US, "hvc1.%s%d.%X.%c%d", str, valueOf, valueOf2, Character.valueOf(c6), Integer.valueOf(i9)));
        int i10 = 6;
        while (i10 > 0) {
            int i11 = i10 - 1;
            if (iArr[i11] != 0) {
                break;
            }
            i10 = i11;
        }
        for (int i12 = 0; i12 < i10; i12++) {
            sb.append(String.format(".%02X", Integer.valueOf(iArr[i12])));
        }
        return sb.toString();
    }

    public static void i(int i6, C0660fo c0660fo) {
        c0660fo.f(7);
        byte[] bArr = c0660fo.f12171a;
        bArr[0] = -84;
        bArr[1] = 64;
        bArr[2] = -1;
        bArr[3] = -1;
        bArr[4] = (byte) ((i6 >> 16) & 255);
        bArr[5] = (byte) ((i6 >> 8) & 255);
        bArr[6] = (byte) (i6 & 255);
    }

    public static void j(long j6, C0660fo c0660fo, InterfaceC0455b0[] interfaceC0455b0Arr) {
        boolean z5;
        int u4 = c0660fo.u();
        if ((u4 & 64) != 0) {
            int i6 = u4 & 31;
            c0660fo.j(1);
            int i7 = c0660fo.f12172b;
            for (InterfaceC0455b0 interfaceC0455b0 : interfaceC0455b0Arr) {
                int i8 = i6 * 3;
                c0660fo.i(i7);
                interfaceC0455b0.f(i8, c0660fo);
                if (j6 != -9223372036854775807L) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                K.W(z5);
                interfaceC0455b0.e(j6, 1, i8, 0, null);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
    
        if (com.google.android.gms.internal.ads.AbstractC0821jb.f12640F.e() != false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void k(Context context, boolean z5) {
        synchronized (f12642H) {
            try {
                if (f12641G == null) {
                    f12641G = new g2.g(context, 0);
                }
                r2.l lVar = f12640F;
                if (lVar != null) {
                    if (lVar.e()) {
                        if (f12640F.f()) {
                        }
                    }
                    if (z5) {
                    }
                }
                g2.g gVar = f12641G;
                W1.w.f(gVar, "the appSetIdClient shouldn't be null");
                f12640F = gVar.h();
            } finally {
            }
        }
    }

    public static void l(String str) {
        synchronized (f12636B) {
            d(str, null);
        }
    }

    public static int m(int i6) {
        if (i6 != 0 && i6 != 3) {
            return 2;
        }
        return 1;
    }

    public static int n(byte[] bArr, int i6, int i7) {
        int q5 = q(i6, bArr);
        if (i7 == 0 || i7 == 3) {
            return q5;
        }
        while (true) {
            int length = bArr.length;
            if (q5 < length - 1) {
                int i8 = q5 + 1;
                if ((q5 - i6) % 2 == 0 && bArr[i8] == 0) {
                    return q5;
                }
                q5 = q(i8, bArr);
            } else {
                return length;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:211:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C1319uq o(byte[] bArr, int i6, int i7) {
        int i8;
        int i9;
        int i10;
        float f6;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int[] iArr;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        C0542d0 c0542d0 = new C0542d0(bArr, i6, i7);
        int i22 = 4;
        c0542d0.j(4);
        int b2 = c0542d0.b(3);
        c0542d0.g();
        int b6 = c0542d0.b(2);
        boolean l2 = c0542d0.l();
        int b7 = c0542d0.b(5);
        int i23 = 0;
        for (int i24 = 0; i24 < 32; i24++) {
            if (c0542d0.l()) {
                i23 |= 1 << i24;
            }
        }
        int i25 = 6;
        int[] iArr2 = new int[6];
        for (int i26 = 0; i26 < 6; i26++) {
            iArr2[i26] = c0542d0.b(8);
        }
        int b8 = c0542d0.b(8);
        int i27 = 0;
        for (int i28 = 0; i28 < b2; i28++) {
            if (c0542d0.l()) {
                i27 += 89;
            }
            if (c0542d0.l()) {
                i27 += 8;
            }
        }
        c0542d0.j(i27);
        if (b2 > 0) {
            int i29 = 8 - b2;
            c0542d0.j(i29 + i29);
        }
        c0542d0.m();
        int m5 = c0542d0.m();
        if (m5 == 3) {
            c0542d0.g();
            m5 = 3;
        }
        int m6 = c0542d0.m();
        int m7 = c0542d0.m();
        if (c0542d0.l()) {
            int m8 = c0542d0.m();
            int m9 = c0542d0.m();
            int m10 = c0542d0.m();
            int m11 = c0542d0.m();
            if (m5 != 1) {
                if (m5 == 2) {
                    m5 = 2;
                } else {
                    i20 = 1;
                    if (m5 != 1) {
                        i21 = 2;
                    } else {
                        i21 = 1;
                    }
                    m6 -= (m8 + m9) * i20;
                    m7 -= (m10 + m11) * i21;
                }
            }
            i20 = 2;
            if (m5 != 1) {
            }
            m6 -= (m8 + m9) * i20;
            m7 -= (m10 + m11) * i21;
        }
        int m12 = c0542d0.m();
        int i30 = m6;
        int i31 = i23;
        int m13 = c0542d0.m();
        int m14 = c0542d0.m();
        if (true != c0542d0.l()) {
            i8 = b2;
        } else {
            i8 = 0;
        }
        while (i8 <= b2) {
            c0542d0.m();
            c0542d0.m();
            c0542d0.m();
            i8++;
        }
        c0542d0.m();
        c0542d0.m();
        c0542d0.m();
        c0542d0.m();
        c0542d0.m();
        c0542d0.m();
        if (c0542d0.l() && c0542d0.l()) {
            int i32 = 0;
            while (i32 < i22) {
                int i33 = 0;
                while (i33 < i25) {
                    if (!c0542d0.l()) {
                        c0542d0.m();
                    } else {
                        int min = Math.min(64, 1 << ((i32 + i32) + 4));
                        if (i32 > 1) {
                            c0542d0.c();
                        }
                        for (int i34 = 0; i34 < min; i34++) {
                            c0542d0.c();
                        }
                    }
                    if (i32 == 3) {
                        i19 = 3;
                    } else {
                        i19 = 1;
                    }
                    i33 += i19;
                    i25 = 6;
                }
                i32++;
                i22 = 4;
                i25 = 6;
            }
        }
        c0542d0.j(2);
        if (c0542d0.l()) {
            c0542d0.j(8);
            c0542d0.m();
            c0542d0.m();
            c0542d0.g();
        }
        int m15 = c0542d0.m();
        int i35 = 0;
        int[] iArr3 = new int[0];
        int[] iArr4 = new int[0];
        int i36 = -1;
        int i37 = -1;
        int i38 = -1;
        while (i35 < m15) {
            if (i35 != 0 && c0542d0.l()) {
                int i39 = i38 + i37;
                boolean l5 = c0542d0.l();
                int m16 = c0542d0.m() + 1;
                int i40 = 1 - ((l5 ? 1 : 0) + (l5 ? 1 : 0));
                i13 = m15;
                int i41 = i39 + 1;
                i14 = i35;
                boolean[] zArr = new boolean[i41];
                for (int i42 = 0; i42 <= i39; i42++) {
                    if (!c0542d0.l()) {
                        zArr[i42] = c0542d0.l();
                    } else {
                        zArr[i42] = true;
                    }
                }
                int i43 = i37 - 1;
                int[] iArr5 = new int[i41];
                int[] iArr6 = new int[i41];
                int i44 = 0;
                while (true) {
                    i18 = i40 * m16;
                    if (i43 < 0) {
                        break;
                    }
                    int i45 = iArr4[i43] + i18;
                    if (i45 < 0 && zArr[i38 + i43]) {
                        iArr5[i44] = i45;
                        i44++;
                    }
                    i43--;
                }
                if (i18 < 0 && zArr[i39]) {
                    iArr5[i44] = i18;
                    i44++;
                }
                i15 = m12;
                int i46 = i44;
                for (int i47 = 0; i47 < i38; i47++) {
                    int i48 = iArr3[i47] + i18;
                    if (i48 < 0 && zArr[i47]) {
                        iArr5[i46] = i48;
                        i46++;
                    }
                }
                iArr = Arrays.copyOf(iArr5, i46);
                int i49 = 0;
                for (int i50 = i38 - 1; i50 >= 0; i50--) {
                    int i51 = iArr3[i50] + i18;
                    if (i51 > 0 && zArr[i50]) {
                        iArr6[i49] = i51;
                        i49++;
                    }
                }
                if (i18 > 0 && zArr[i39]) {
                    iArr6[i49] = i18;
                    i49++;
                }
                int i52 = i49;
                for (int i53 = 0; i53 < i37; i53++) {
                    int i54 = iArr4[i53] + i18;
                    if (i54 > 0 && zArr[i38 + i53]) {
                        iArr6[i52] = i54;
                        i52++;
                    }
                }
                iArr4 = Arrays.copyOf(iArr6, i52);
                i38 = i46;
                i37 = i52;
            } else {
                i13 = m15;
                i14 = i35;
                i15 = m12;
                int m17 = c0542d0.m();
                i37 = c0542d0.m();
                iArr = new int[m17];
                for (int i55 = 0; i55 < m17; i55++) {
                    if (i55 > 0) {
                        i17 = iArr[i55 - 1];
                    } else {
                        i17 = 0;
                    }
                    iArr[i55] = i17 - (c0542d0.m() + 1);
                    c0542d0.g();
                }
                int[] iArr7 = new int[i37];
                for (int i56 = 0; i56 < i37; i56++) {
                    if (i56 > 0) {
                        i16 = iArr7[i56 - 1];
                    } else {
                        i16 = 0;
                    }
                    iArr7[i56] = c0542d0.m() + 1 + i16;
                    c0542d0.g();
                }
                i38 = m17;
                iArr4 = iArr7;
            }
            iArr3 = iArr;
            i35 = i14 + 1;
            m12 = i15;
            m15 = i13;
        }
        int i57 = m12;
        if (c0542d0.l()) {
            int m18 = c0542d0.m();
            for (int i58 = 0; i58 < m18; i58++) {
                c0542d0.j(m14 + 5);
            }
        }
        c0542d0.j(2);
        float f7 = 1.0f;
        if (c0542d0.l()) {
            if (c0542d0.l()) {
                int b9 = c0542d0.b(8);
                if (b9 == 255) {
                    int b10 = c0542d0.b(16);
                    int b11 = c0542d0.b(16);
                    if (b10 != 0 && b11 != 0) {
                        f7 = b10 / b11;
                    }
                } else if (b9 < 17) {
                    f7 = f12644J[b9];
                } else {
                    AbstractC1854a.t("Unexpected aspect_ratio_idc value: ", b9);
                }
            }
            if (c0542d0.l()) {
                c0542d0.g();
            }
            if (c0542d0.l()) {
                c0542d0.j(3);
                int i59 = 1;
                if (true != c0542d0.l()) {
                    i59 = 2;
                }
                if (c0542d0.l()) {
                    int b12 = c0542d0.b(8);
                    int b13 = c0542d0.b(8);
                    c0542d0.j(8);
                    int a6 = PD.a(b12);
                    i10 = PD.b(b13);
                    i12 = a6;
                    i36 = i59;
                    if (c0542d0.l()) {
                        c0542d0.m();
                        c0542d0.m();
                    }
                    c0542d0.g();
                    if (c0542d0.l()) {
                        m7 += m7;
                    }
                    i9 = m7;
                    i11 = i36;
                    i36 = i12;
                    f6 = f7;
                } else {
                    i36 = i59;
                }
            }
            i12 = -1;
            i10 = -1;
            if (c0542d0.l()) {
            }
            c0542d0.g();
            if (c0542d0.l()) {
            }
            i9 = m7;
            i11 = i36;
            i36 = i12;
            f6 = f7;
        } else {
            i9 = m7;
            i10 = -1;
            f6 = 1.0f;
            i11 = -1;
        }
        return new C1319uq(b6, l2, b7, i31, i57, m13, iArr2, b8, i30, i9, f6, i36, i11, i10);
    }

    public static void p(String str) {
        synchronized (f12636B) {
            d(str, null);
        }
    }

    public static int q(int i6, byte[] bArr) {
        while (true) {
            int length = bArr.length;
            if (i6 < length) {
                if (bArr[i6] == 0) {
                    return i6;
                }
                i6++;
            } else {
                return length;
            }
        }
    }

    public static int r(C0542d0 c0542d0) {
        int f6 = c0542d0.f(4);
        if (f6 == 15) {
            if (c0542d0.a() >= 24) {
                return c0542d0.f(24);
            }
            throw C1303ua.a(null, "AAC header insufficient data");
        }
        if (f6 < 13) {
            return f12650a[f6];
        }
        throw C1303ua.a(null, "AAC header wrong Sampling Frequency Index");
    }

    public static void s(String str, Throwable th) {
        synchronized (f12636B) {
            d(str, th);
        }
    }

    public static int t(int i6, C0660fo c0660fo) {
        byte[] bArr = c0660fo.f12171a;
        int i7 = c0660fo.f12172b;
        int i8 = i7;
        while (true) {
            int i9 = i8 + 1;
            if (i9 < i7 + i6) {
                if ((bArr[i8] & 255) == 255 && bArr[i9] == 0) {
                    System.arraycopy(bArr, i8 + 2, bArr, i9, (i6 - (i8 - i7)) - 2);
                    i6--;
                }
                i8 = i9;
            } else {
                return i6;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Oq u(byte[] bArr, int i6, int i7) {
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int m5;
        int i15;
        boolean l2;
        float f6;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        C0542d0 c0542d0 = new C0542d0(bArr, i6, i7);
        int b2 = c0542d0.b(8);
        int b6 = c0542d0.b(8);
        int b7 = c0542d0.b(8);
        int m6 = c0542d0.m();
        if (b2 != 100 && b2 != 110 && b2 != 122 && b2 != 244 && b2 != 44 && b2 != 83 && b2 != 86 && b2 != 118 && b2 != 128) {
            if (b2 == 138) {
                b2 = 138;
            } else {
                i9 = b2;
                i10 = 1;
                i11 = 0;
                i12 = 0;
                c0542d0.m();
                m5 = c0542d0.m();
                if (m5 != 0) {
                    c0542d0.m();
                } else if (m5 == 1) {
                    c0542d0.l();
                    c0542d0.c();
                    c0542d0.c();
                    long m7 = c0542d0.m();
                    i15 = i9;
                    for (int i22 = 0; i22 < m7; i22++) {
                        c0542d0.m();
                    }
                    c0542d0.m();
                    c0542d0.g();
                    int m8 = c0542d0.m() + 1;
                    int m9 = c0542d0.m() + 1;
                    l2 = c0542d0.l();
                    int i23 = 2 - (l2 ? 1 : 0);
                    if (!l2) {
                        c0542d0.g();
                    }
                    c0542d0.g();
                    int i24 = m8 * 16;
                    int i25 = m9 * i23 * 16;
                    if (c0542d0.l()) {
                        int m10 = c0542d0.m();
                        int m11 = c0542d0.m();
                        int m12 = c0542d0.m();
                        int m13 = c0542d0.m();
                        if (i10 == 0) {
                            i21 = 1;
                        } else {
                            if (i10 == 3) {
                                i19 = 1;
                            } else {
                                i19 = 2;
                            }
                            if (i10 == 1) {
                                i20 = 2;
                            } else {
                                i20 = 1;
                            }
                            i23 *= i20;
                            i21 = i19;
                        }
                        i24 -= (m10 + m11) * i21;
                        i25 -= (m12 + m13) * i23;
                    }
                    int i26 = i24;
                    float f7 = 1.0f;
                    if (c0542d0.l()) {
                        if (c0542d0.l()) {
                            int b8 = c0542d0.b(8);
                            if (b8 == 255) {
                                int b9 = c0542d0.b(16);
                                int b10 = c0542d0.b(16);
                                if (b9 != 0 && b10 != 0) {
                                    f7 = b9 / b10;
                                }
                            } else if (b8 < 17) {
                                f7 = f12644J[b8];
                            } else {
                                AbstractC1854a.t("Unexpected aspect_ratio_idc value: ", b8);
                            }
                        }
                        if (c0542d0.l()) {
                            c0542d0.g();
                        }
                        if (c0542d0.l()) {
                            c0542d0.j(3);
                            int i27 = 1;
                            if (true != c0542d0.l()) {
                                i27 = 2;
                            }
                            if (c0542d0.l()) {
                                int b11 = c0542d0.b(8);
                                int b12 = c0542d0.b(8);
                                c0542d0.j(8);
                                int a6 = PD.a(b11);
                                i18 = PD.b(b12);
                                i17 = i27;
                                i16 = a6;
                                f6 = f7;
                                return new Oq(i15, b6, b7, m6, i26, i25, f6, i11, i12, i16, i17, i18);
                            }
                            f6 = f7;
                            i17 = i27;
                            i16 = -1;
                            i18 = -1;
                            return new Oq(i15, b6, b7, m6, i26, i25, f6, i11, i12, i16, i17, i18);
                        }
                        f6 = f7;
                    } else {
                        f6 = 1.0f;
                    }
                    i16 = -1;
                    i17 = -1;
                    i18 = -1;
                    return new Oq(i15, b6, b7, m6, i26, i25, f6, i11, i12, i16, i17, i18);
                }
                i15 = i9;
                c0542d0.m();
                c0542d0.g();
                int m82 = c0542d0.m() + 1;
                int m92 = c0542d0.m() + 1;
                l2 = c0542d0.l();
                int i232 = 2 - (l2 ? 1 : 0);
                if (!l2) {
                }
                c0542d0.g();
                int i242 = m82 * 16;
                int i252 = m92 * i232 * 16;
                if (c0542d0.l()) {
                }
                int i262 = i242;
                float f72 = 1.0f;
                if (c0542d0.l()) {
                }
                i16 = -1;
                i17 = -1;
                i18 = -1;
                return new Oq(i15, b6, b7, m6, i262, i252, f6, i11, i12, i16, i17, i18);
            }
        }
        int m14 = c0542d0.m();
        if (m14 == 3) {
            c0542d0.l();
            i8 = 3;
        } else {
            i8 = m14;
        }
        int m15 = c0542d0.m();
        int m16 = c0542d0.m();
        c0542d0.g();
        if (c0542d0.l()) {
            if (i8 != 3) {
                i13 = 8;
            } else {
                i13 = 12;
            }
            for (int i28 = 0; i28 < i13; i28++) {
                if (c0542d0.l()) {
                    if (i28 < 6) {
                        i14 = 16;
                    } else {
                        i14 = 64;
                    }
                    int i29 = 8;
                    int i30 = 8;
                    for (int i31 = 0; i31 < i14; i31++) {
                        if (i29 != 0) {
                            i29 = ((c0542d0.c() + i30) + 256) % 256;
                        }
                        if (i29 != 0) {
                            i30 = i29;
                        }
                    }
                }
            }
        }
        i9 = b2;
        i10 = m14;
        i11 = m15;
        i12 = m16;
        c0542d0.m();
        m5 = c0542d0.m();
        if (m5 != 0) {
        }
        i15 = i9;
        c0542d0.m();
        c0542d0.g();
        int m822 = c0542d0.m() + 1;
        int m922 = c0542d0.m() + 1;
        l2 = c0542d0.l();
        int i2322 = 2 - (l2 ? 1 : 0);
        if (!l2) {
        }
        c0542d0.g();
        int i2422 = m822 * 16;
        int i2522 = m922 * i2322 * 16;
        if (c0542d0.l()) {
        }
        int i2622 = i2422;
        float f722 = 1.0f;
        if (c0542d0.l()) {
        }
        i16 = -1;
        i17 = -1;
        i18 = -1;
        return new Oq(i15, b6, b7, m6, i2622, i2522, f6, i11, i12, i16, i17, i18);
    }

    public static void v(String str) {
        synchronized (f12636B) {
            d(str, null);
        }
    }

    public static Iu w(byte[] bArr, int i6, int i7) {
        if (i7 >= bArr.length) {
            return AbstractC1191ru.o("");
        }
        Object[] objArr = new Object[4];
        int n2 = n(bArr, i7, i6);
        int i8 = 0;
        while (i7 < n2) {
            String str = new String(bArr, i7, n2 - i7, C(i6));
            int i9 = i8 + 1;
            int length = objArr.length;
            if (length < i9) {
                objArr = Arrays.copyOf(objArr, AbstractC0928lu.d(length, i9));
            }
            objArr[i8] = str;
            int m5 = n2 + m(i6);
            i8 = i9;
            i7 = m5;
            n2 = n(bArr, m5, i6);
        }
        Iu l2 = AbstractC1191ru.l(i8, objArr);
        if (l2.isEmpty()) {
            return AbstractC1191ru.o("");
        }
        return l2;
    }

    public static void x(String str) {
        synchronized (f12636B) {
            d(str, null);
        }
    }

    public static void y(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static String z(byte[] bArr, int i6, int i7, Charset charset) {
        if (i7 > i6 && i7 <= bArr.length) {
            return new String(bArr, i6, i7 - i6, charset);
        }
        return "";
    }
}
