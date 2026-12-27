package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import java.util.logging.Level;
import java.util.logging.Logger;
import k0.AbstractC1854a;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public abstract class GA {

    /* renamed from: B, reason: collision with root package name */
    public static final Lj f8272B;

    /* renamed from: C, reason: collision with root package name */
    public static final Lj f8273C;

    /* renamed from: O, reason: collision with root package name */
    public static final Pq f8285O;

    /* renamed from: P, reason: collision with root package name */
    public static final Pq f8286P;

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f8288a = {1, 2, 3, 6};

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f8289b = {48000, 44100, 32000};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f8290c = {24000, 22050, 16000};

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f8291d = {2, 1, 2, 3, 3, 4, 4, 5};
    public static final int[] e = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f8292f = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};
    public static final int[] g = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};

    /* renamed from: h, reason: collision with root package name */
    public static final int[] f8293h = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};

    /* renamed from: i, reason: collision with root package name */
    public static final int[] f8294i = {64, 112, 128, 192, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    /* renamed from: j, reason: collision with root package name */
    public static final int[] f8295j = {8000, 16000, 32000, 64000, 128000, 22050, 44100, 88200, 176400, 352800, 12000, 24000, 48000, 96000, 192000, 384000};

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f8296k = {5, 8, 10, 12};

    /* renamed from: l, reason: collision with root package name */
    public static final int[] f8297l = {6, 9, 12, 15};

    /* renamed from: m, reason: collision with root package name */
    public static final int[] f8298m = {2, 4, 6, 8};

    /* renamed from: n, reason: collision with root package name */
    public static final int[] f8299n = {9, 11, 13, 16};

    /* renamed from: o, reason: collision with root package name */
    public static final int[] f8300o = {5, 8, 10, 12};

    /* renamed from: p, reason: collision with root package name */
    public static final String[] f8301p = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* renamed from: q, reason: collision with root package name */
    public static final String[] f8302q = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* renamed from: r, reason: collision with root package name */
    public static final String[] f8303r = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* renamed from: s, reason: collision with root package name */
    public static final int[] f8304s = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    /* renamed from: t, reason: collision with root package name */
    public static final H5 f8305t = new H5(4);

    /* renamed from: u, reason: collision with root package name */
    public static final H5 f8306u = new H5(11);

    /* renamed from: v, reason: collision with root package name */
    public static final H5 f8307v = new H5(13);

    /* renamed from: w, reason: collision with root package name */
    public static final H5 f8308w = new H5(15);

    /* renamed from: x, reason: collision with root package name */
    public static final H5 f8309x = new H5(17);

    /* renamed from: y, reason: collision with root package name */
    public static final H5 f8310y = new H5(26);

    /* renamed from: z, reason: collision with root package name */
    public static final H5 f8311z = new H5(28);

    /* renamed from: A, reason: collision with root package name */
    public static final Lj f8271A = new Lj(1);

    /* renamed from: D, reason: collision with root package name */
    public static final Lj f8274D = new Lj(10);

    /* renamed from: E, reason: collision with root package name */
    public static final Lj f8275E = new Lj(12);

    /* renamed from: F, reason: collision with root package name */
    public static final Lj f8276F = new Lj(14);

    /* renamed from: G, reason: collision with root package name */
    public static final Lj f8277G = new Lj(16);

    /* renamed from: H, reason: collision with root package name */
    public static final Lj f8278H = new Lj(18);

    /* renamed from: I, reason: collision with root package name */
    public static final Lj f8279I = new Lj(19);

    /* renamed from: J, reason: collision with root package name */
    public static final Lj f8280J = new Lj(22);

    /* renamed from: K, reason: collision with root package name */
    public static final Lj f8281K = new Lj(28);

    /* renamed from: L, reason: collision with root package name */
    public static final Pq f8282L = new Pq(0);

    /* renamed from: M, reason: collision with root package name */
    public static final Pq f8283M = new Pq(2);

    /* renamed from: N, reason: collision with root package name */
    public static final Pq f8284N = new Pq(3);

    /* renamed from: Q, reason: collision with root package name */
    public static final byte[] f8287Q = new byte[0];

    static {
        int i6 = 7;
        int i7 = 5;
        f8272B = new Lj(i7);
        f8273C = new Lj(i6);
        f8285O = new Pq(i7);
        f8286P = new Pq(i6);
    }

    public static Iu a(XmlPullParser xmlPullParser, String str, String str2) {
        long j6;
        Object[] objArr = new Object[4];
        int i6 = 0;
        do {
            String concat = str.concat(":Item");
            xmlPullParser.next();
            if (L.R(xmlPullParser, concat)) {
                String concat2 = str2.concat(":Mime");
                String concat3 = str2.concat(":Semantic");
                String concat4 = str2.concat(":Length");
                String concat5 = str2.concat(":Padding");
                String l2 = L.l(xmlPullParser, concat2);
                String l5 = L.l(xmlPullParser, concat3);
                String l6 = L.l(xmlPullParser, concat4);
                String l7 = L.l(xmlPullParser, concat5);
                if (l2 != null && l5 != null) {
                    long j7 = 0;
                    if (l6 != null) {
                        j6 = Long.parseLong(l6);
                    } else {
                        j6 = 0;
                    }
                    if (l7 != null) {
                        j7 = Long.parseLong(l7);
                    }
                    C1506z0 c1506z0 = new C1506z0(j6, j7, l2);
                    int i7 = i6 + 1;
                    int length = objArr.length;
                    if (length < i7) {
                        objArr = Arrays.copyOf(objArr, AbstractC0928lu.d(length, i7));
                    }
                    objArr[i6] = c1506z0;
                    i6 = i7;
                } else {
                    C1104pu c1104pu = AbstractC1191ru.f14031l;
                    return Iu.f8795o;
                }
            }
        } while (!L.L(xmlPullParser, str.concat(":Directory")));
        return AbstractC1191ru.l(i6, objArr);
    }

    public static CA b() {
        String str;
        ClassLoader classLoader = GA.class.getClassLoader();
        if (!CA.class.equals(CA.class)) {
            if (!CA.class.getPackage().equals(GA.class.getPackage())) {
                throw new IllegalArgumentException(CA.class.getName());
            }
            str = CA.class.getPackage().getName() + ".BlazeGenerated" + CA.class.getSimpleName() + "Loader";
        } else {
            str = "com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader";
        }
        try {
            try {
                try {
                    try {
                        AbstractC1854a.s(Class.forName(str, true, classLoader).getConstructor(null).newInstance(null));
                        throw null;
                    } catch (IllegalAccessException e4) {
                        throw new IllegalStateException(e4);
                    } catch (InvocationTargetException e6) {
                        throw new IllegalStateException(e6);
                    }
                } catch (InstantiationException e7) {
                    throw new IllegalStateException(e7);
                } catch (NoSuchMethodException e8) {
                    throw new IllegalStateException(e8);
                }
            } catch (Throwable th) {
                throw new ServiceConfigurationError(th.getMessage(), th);
            }
        } catch (ClassNotFoundException unused) {
            Iterator it = Arrays.asList(new GA[0]).iterator();
            ArrayList arrayList = new ArrayList();
            while (it.hasNext()) {
                try {
                    if (it.next() == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                    break;
                } catch (ServiceConfigurationError e9) {
                    Logger.getLogger(AA.class.getName()).logp(Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", "Unable to load ".concat(CA.class.getSimpleName()), (Throwable) e9);
                }
            }
            if (arrayList.size() == 1) {
                return (CA) arrayList.get(0);
            }
            if (arrayList.size() == 0) {
                return null;
            }
            try {
                return (CA) CA.class.getMethod("combine", Collection.class).invoke(null, arrayList);
            } catch (IllegalAccessException e10) {
                throw new IllegalStateException(e10);
            } catch (NoSuchMethodException e11) {
                throw new IllegalStateException(e11);
            } catch (InvocationTargetException e12) {
                throw new IllegalStateException(e12);
            }
        }
    }

    public static void c(String str, boolean z5) {
        if (z5) {
        } else {
            throw C1303ua.a(null, str);
        }
    }

    public static Z d(G g5, boolean z5, boolean z6) {
        Z z7;
        long j6;
        long j7;
        int i6;
        boolean z8;
        int[] iArr;
        long j8 = g5.j();
        long j9 = 4096;
        long j10 = -1;
        int i7 = (j8 > (-1L) ? 1 : (j8 == (-1L) ? 0 : -1));
        if (i7 != 0 && j8 <= 4096) {
            j9 = j8;
        }
        C0660fo c0660fo = new C0660fo(64);
        int i8 = (int) j9;
        boolean z9 = false;
        int i9 = 0;
        boolean z10 = false;
        while (i9 < i8) {
            c0660fo.f(8);
            boolean z11 = true;
            if (!g5.D(c0660fo.f12171a, 0, 8, true)) {
                break;
            }
            long C2 = c0660fo.C();
            int p5 = c0660fo.p();
            if (C2 == 1) {
                j6 = j10;
                g5.B(c0660fo.f12171a, 8, 8);
                i6 = 16;
                c0660fo.h(16);
                j7 = c0660fo.B();
            } else {
                j6 = j10;
                if (C2 == 0) {
                    long j11 = g5.j();
                    if (j11 != j6) {
                        C2 = (j11 - g5.a()) + 8;
                    }
                }
                j7 = C2;
                i6 = 8;
            }
            z7 = null;
            int i10 = i7;
            long j12 = i6;
            if (j7 < j12) {
                return new C1110q(16);
            }
            i9 += i6;
            if (p5 == 1836019574) {
                i8 += (int) j7;
                if (i10 != 0 && i8 > j8) {
                    i8 = (int) j8;
                }
                i7 = i10;
                j10 = j6;
            } else {
                if (p5 == 1836019558 || p5 == 1836475768) {
                    z9 = true;
                    break;
                }
                if (p5 == 1835295092) {
                    z8 = false;
                } else {
                    z8 = true;
                }
                z10 |= !z8;
                long j13 = j8;
                if ((i9 + j7) - j12 >= i8) {
                    break;
                }
                int i11 = (int) (j7 - j12);
                i9 += i11;
                if (p5 == 1718909296) {
                    if (i11 < 8) {
                        return new C1110q(16);
                    }
                    c0660fo.f(i11);
                    g5.B(c0660fo.f12171a, 0, i11);
                    boolean e4 = e(c0660fo.p(), z6) | z10;
                    c0660fo.j(4);
                    int n2 = c0660fo.n() / 4;
                    if (!e4 && n2 > 0) {
                        iArr = new int[n2];
                        int i12 = 0;
                        while (true) {
                            if (i12 < n2) {
                                int p6 = c0660fo.p();
                                iArr[i12] = p6;
                                if (e(p6, z6)) {
                                    break;
                                }
                                i12++;
                            } else {
                                z11 = e4;
                                break;
                            }
                        }
                    } else {
                        z11 = e4;
                        iArr = null;
                    }
                    if (z11) {
                        z10 = z11;
                    } else {
                        C1110q c1110q = new C1110q(17);
                        if (iArr != null) {
                            int length = Arrays.copyOf(iArr, iArr.length).length;
                        }
                        return c1110q;
                    }
                } else if (i11 != 0) {
                    g5.y(i11);
                }
                i7 = i10;
                j10 = j6;
                j8 = j13;
            }
        }
        z7 = null;
        if (!z10) {
            return C1110q.f13728o;
        }
        if (z5 != z9) {
            if (z9) {
                return C1110q.f13726m;
            }
            return C1110q.f13727n;
        }
        return z7;
    }

    public static boolean e(int i6, boolean z5) {
        if ((i6 >>> 8) == 3368816) {
            return true;
        }
        if (i6 == 1751476579) {
            if (z5) {
                return true;
            }
            i6 = 1751476579;
        }
        int[] iArr = f8304s;
        for (int i7 = 0; i7 < 29; i7++) {
            if (iArr[i7] == i6) {
                return true;
            }
        }
        return false;
    }

    public static int f(int i6, int i7) {
        int i8;
        if (i6 >= 0 && i6 < 3 && i7 >= 0 && (i8 = i7 >> 1) < 19) {
            int i9 = f8289b[i6];
            if (i9 == 44100) {
                int i10 = f8292f[i8] + (i7 & 1);
                return i10 + i10;
            }
            int i11 = e[i8];
            if (i9 == 32000) {
                return i11 * 6;
            }
            return i11 * 4;
        }
        return -1;
    }

    public static int g(C0542d0 c0542d0, int[] iArr) {
        int i6 = 0;
        for (int i7 = 0; i7 < 3 && c0542d0.v(); i7++) {
            i6++;
        }
        int i8 = 0;
        for (int i9 = 0; i9 < i6; i9++) {
            i8 += 1 << iArr[i9];
        }
        return c0542d0.f(iArr[i6]) + i8;
    }

    public static C0542d0 h(byte[] bArr) {
        byte b2 = bArr[0];
        if (b2 != Byte.MAX_VALUE && b2 != 100 && b2 != 64 && b2 != 113) {
            byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
            byte b6 = copyOf[0];
            if (b6 == -2 || b6 == -1 || b6 == 37 || b6 == -14 || b6 == -24) {
                for (int i6 = 0; i6 < copyOf.length - 1; i6 += 2) {
                    byte b7 = copyOf[i6];
                    int i7 = i6 + 1;
                    copyOf[i6] = copyOf[i7];
                    copyOf[i7] = b7;
                }
            }
            int length = copyOf.length;
            C0542d0 c0542d0 = new C0542d0(length, copyOf);
            if (copyOf[0] == 31) {
                C0542d0 c0542d02 = new C0542d0(length, copyOf);
                while (c0542d02.a() >= 16) {
                    c0542d02.t(2);
                    int f6 = c0542d02.f(14);
                    int min = Math.min(8 - c0542d0.f11682d, 14);
                    int i8 = c0542d0.f11682d;
                    int i9 = (8 - i8) - min;
                    byte[] bArr2 = c0542d0.f11680b;
                    int i10 = c0542d0.f11681c;
                    byte b8 = (byte) (((65280 >> i8) | ((1 << i9) - 1)) & bArr2[i10]);
                    bArr2[i10] = b8;
                    int i11 = 14 - min;
                    int i12 = f6 & 16383;
                    bArr2[i10] = (byte) (b8 | ((i12 >>> i11) << i9));
                    int i13 = i10 + 1;
                    while (i11 > 8) {
                        i11 -= 8;
                        c0542d0.f11680b[i13] = (byte) (i12 >>> i11);
                        i13++;
                    }
                    byte[] bArr3 = c0542d0.f11680b;
                    byte b9 = (byte) (bArr3[i13] & ((1 << r7) - 1));
                    bArr3[i13] = b9;
                    bArr3[i13] = (byte) (((i12 & ((1 << i11) - 1)) << (8 - i11)) | b9);
                    c0542d0.t(14);
                    c0542d0.w();
                }
            }
            int length2 = copyOf.length;
            c0542d0.f11680b = copyOf;
            c0542d0.f11681c = 0;
            c0542d0.f11682d = 0;
            c0542d0.e = length2;
            return c0542d0;
        }
        return new C0542d0(bArr.length, bArr);
    }
}
