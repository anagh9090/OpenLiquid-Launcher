package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.ads.u1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1287u1 {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f14400a;

    static {
        int i6 = AbstractC1230sp.f14158a;
        f14400a = "OpusHead".getBytes(AbstractC1498yt.f15670c);
    }

    public static C1144qq a(C0660fo c0660fo) {
        long B5;
        long B6;
        c0660fo.i(8);
        if (AbstractC1024o1.h(c0660fo.p()) == 0) {
            B5 = c0660fo.C();
            B6 = c0660fo.C();
        } else {
            B5 = c0660fo.B();
            B6 = c0660fo.B();
        }
        return new C1144qq(B5, B6, c0660fo.C());
    }

    /* JADX WARN: Code restructure failed: missing block: B:336:0x079d, code lost:
    
        if (r11 == 1) goto L360;
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x0779, code lost:
    
        if (r5.f(1) > 0) goto L348;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00df, code lost:
    
        if (r7 == 0) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:262:0x067d  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x069e  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x07ae  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x07da  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x07dc  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x07e8  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0a14  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0a16  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x0b69  */
    /* JADX WARN: Removed duplicated region for block: B:486:0x0b6d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x0bd7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:511:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01e1  */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.Object, com.google.android.gms.internal.ads.s1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList b(C0936m1 c0936m1, P p5, long j6, C0995nG c0995nG, boolean z5, boolean z6, InterfaceC1542zt interfaceC1542zt) {
        long j7;
        long j8;
        int i6;
        long j9;
        long j10;
        C0980n1 k5;
        ArrayList arrayList;
        int i7;
        C0936m1 c0936m12;
        long[] jArr;
        long[] jArr2;
        InterfaceC1542zt interfaceC1542zt2;
        E1 e12;
        Pair create;
        int i8;
        int i9;
        int i10;
        String str;
        int i11;
        int i12;
        int i13;
        C0995nG c0995nG2;
        String str2;
        ArrayList arrayList2;
        C0936m1 c0936m13;
        Pair pair;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z7;
        int i18;
        int i19;
        C1199s1 c1199s1;
        int i20;
        int i21;
        String str3;
        float f6;
        boolean z8;
        int i22;
        int i23;
        int i24;
        int f7;
        int i25;
        int i26;
        boolean z9;
        int i27;
        int i28;
        int i29;
        PD pd;
        int i30;
        int f8;
        int i31;
        PD pd2;
        boolean z10;
        List list;
        String str4;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        String str5;
        boolean z11;
        C0995nG c0995nG3;
        C0995nG b2;
        C0660fo c0660fo;
        long j11;
        Iu iu;
        ArrayList arrayList3;
        C0936m1 c0936m14 = c0936m1;
        ArrayList arrayList4 = new ArrayList();
        int i37 = 0;
        while (true) {
            ArrayList arrayList5 = c0936m14.e;
            if (i37 >= arrayList5.size()) {
                return arrayList4;
            }
            C0936m1 c0936m15 = (C0936m1) arrayList5.get(i37);
            if (c0936m15.f13330b != 1953653099) {
                arrayList3 = arrayList4;
                i7 = i37;
            } else {
                C0980n1 k6 = c0936m14.k(1836476516);
                k6.getClass();
                C0936m1 j12 = c0936m15.j(1835297121);
                j12.getClass();
                C0980n1 k7 = j12.k(1751411826);
                k7.getClass();
                C0660fo c0660fo2 = k7.f13214c;
                c0660fo2.i(16);
                int p6 = c0660fo2.p();
                int i38 = p6 == 1936684398 ? 1 : p6 == 1986618469 ? 2 : (p6 == 1952807028 || p6 == 1935832172 || p6 == 1937072756 || p6 == 1668047728) ? 3 : p6 == 1835365473 ? 5 : -1;
                if (i38 == -1) {
                    interfaceC1542zt2 = interfaceC1542zt;
                    arrayList = arrayList4;
                    i7 = i37;
                    c0936m12 = c0936m15;
                    e12 = null;
                } else {
                    C0980n1 k8 = c0936m15.k(1953196132);
                    k8.getClass();
                    C0660fo c0660fo3 = k8.f13214c;
                    c0660fo3.i(8);
                    int h6 = AbstractC1024o1.h(c0660fo3.p());
                    c0660fo3.j(h6 == 0 ? 8 : 16);
                    int p7 = c0660fo3.p();
                    c0660fo3.j(4);
                    int i39 = c0660fo3.f12172b;
                    int i40 = 0;
                    while (true) {
                        int i41 = h6 == 0 ? 4 : 8;
                        j7 = -9223372036854775807L;
                        if (i40 < i41) {
                            if (c0660fo3.f12171a[i39 + i40] != -1) {
                                j8 = h6 == 0 ? c0660fo3.C() : c0660fo3.D();
                            } else {
                                i40++;
                            }
                        } else {
                            c0660fo3.j(i41);
                            break;
                        }
                    }
                    j8 = -9223372036854775807L;
                    c0660fo3.j(16);
                    int p8 = c0660fo3.p();
                    int p9 = c0660fo3.p();
                    c0660fo3.j(4);
                    int p10 = c0660fo3.p();
                    int p11 = c0660fo3.p();
                    int i42 = 65536;
                    if (p8 == 0) {
                        if (p9 == 65536) {
                            if (p10 != -65536) {
                                p9 = 65536;
                            } else if (p11 == 0) {
                                i6 = 90;
                                j9 = j6 == -9223372036854775807L ? j8 : j6;
                                long j13 = a(k6.f13214c).f13901m;
                                if (j9 == -9223372036854775807L) {
                                    j10 = j13;
                                } else {
                                    j10 = j13;
                                    j7 = AbstractC1230sp.w(j9, 1000000L, j10, RoundingMode.FLOOR);
                                }
                                C0936m1 j14 = j12.j(1835626086);
                                j14.getClass();
                                C0936m1 j15 = j14.j(1937007212);
                                j15.getClass();
                                C0980n1 k9 = j12.k(1835296868);
                                k9.getClass();
                                C0660fo c0660fo4 = k9.f13214c;
                                c0660fo4.i(8);
                                int h7 = AbstractC1024o1.h(c0660fo4.p());
                                c0660fo4.j(h7 == 0 ? 8 : 16);
                                int i43 = h7 == 0 ? 4 : 8;
                                long C2 = c0660fo4.C();
                                c0660fo4.j(i43);
                                int y5 = c0660fo4.y();
                                StringBuilder sb = new StringBuilder();
                                sb.append((char) (((y5 >> 10) & 31) + 96));
                                sb.append((char) (((y5 >> 5) & 31) + 96));
                                sb.append((char) ((y5 & 31) + 96));
                                Pair create2 = Pair.create(Long.valueOf(C2), sb.toString());
                                k5 = j15.k(1937011556);
                                if (k5 != null) {
                                    String str6 = (String) create2.second;
                                    C0660fo c0660fo5 = k5.f13214c;
                                    c0660fo5.i(12);
                                    int p12 = c0660fo5.p();
                                    ?? obj = new Object();
                                    obj.f14060c = new F1[p12];
                                    obj.f14059b = 0;
                                    int i44 = 0;
                                    C1199s1 c1199s12 = obj;
                                    while (i44 < p12) {
                                        int i45 = i38;
                                        int i46 = c0660fo5.f12172b;
                                        int p13 = c0660fo5.p();
                                        String str7 = "childAtomSize must be positive";
                                        GA.c("childAtomSize must be positive", p13 > 0);
                                        int p14 = c0660fo5.p();
                                        if (p14 == 1635148593 || p14 == 1635148595 || p14 == 1701733238 || p14 == 1831958048 || p14 == 1836070006 || p14 == 1752589105 || p14 == 1751479857 || p14 == 1932670515 || p14 == 1211250227 || p14 == 1987063864 || p14 == 1987063865 || p14 == 1635135537 || p14 == 1685479798 || p14 == 1685479729 || p14 == 1685481573 || p14 == 1685481521) {
                                            i8 = p7;
                                            i9 = p12;
                                            i10 = i45;
                                            int i47 = p13;
                                            String str8 = str6;
                                            c0660fo5.i(i46 + 16);
                                            c0660fo5.j(16);
                                            int y6 = c0660fo5.y();
                                            int y7 = c0660fo5.y();
                                            str = str8;
                                            c0660fo5.j(50);
                                            int i48 = c0660fo5.f12172b;
                                            i11 = i44;
                                            i12 = i37;
                                            int i49 = p14;
                                            int i50 = 1701733238;
                                            if (i49 == 1701733238) {
                                                Pair d6 = d(c0660fo5, i46, i47);
                                                if (d6 != null) {
                                                    i50 = ((Integer) d6.first).intValue();
                                                    if (c0995nG == null) {
                                                        i13 = i46;
                                                        b2 = null;
                                                    } else {
                                                        i13 = i46;
                                                        b2 = c0995nG.b(((F1) d6.second).f7949b);
                                                    }
                                                    c0995nG3 = b2;
                                                    ((F1[]) c1199s12.f14060c)[i11] = (F1) d6.second;
                                                } else {
                                                    i13 = i46;
                                                    c0995nG3 = c0995nG;
                                                }
                                                c0660fo5.i(i48);
                                                i49 = i50;
                                                c0995nG2 = c0995nG3;
                                            } else {
                                                i13 = i46;
                                                c0995nG2 = c0995nG;
                                            }
                                            if (i49 == 1831958048) {
                                                str2 = "video/mpeg";
                                            } else if (i49 == 1211250227) {
                                                str2 = "video/3gpp";
                                                i49 = 1211250227;
                                            } else {
                                                str2 = null;
                                            }
                                            C0995nG c0995nG4 = c0995nG2;
                                            arrayList2 = arrayList4;
                                            String str9 = str2;
                                            c0936m13 = c0936m15;
                                            pair = create2;
                                            int i51 = -1;
                                            String str10 = null;
                                            int i52 = -1;
                                            float f9 = 1.0f;
                                            ByteBuffer byteBuffer = null;
                                            boolean z12 = false;
                                            List list2 = null;
                                            int i53 = -1;
                                            int i54 = -1;
                                            int i55 = 8;
                                            int i56 = 8;
                                            C1112q1 c1112q1 = null;
                                            byte[] bArr = null;
                                            C1199s1 c1199s13 = c1199s12;
                                            while (i48 - i13 < i47) {
                                                c0660fo5.i(i48);
                                                int i57 = c0660fo5.f12172b;
                                                int p15 = c0660fo5.p();
                                                int i58 = i48;
                                                if (p15 != 0) {
                                                    i16 = p15;
                                                } else {
                                                    if (c0660fo5.f12172b - i13 == i47) {
                                                        break;
                                                    }
                                                    i16 = 0;
                                                }
                                                if (i16 > 0) {
                                                    i17 = i47;
                                                    z7 = true;
                                                } else {
                                                    i17 = i47;
                                                    z7 = false;
                                                }
                                                GA.c(str7, z7);
                                                int p16 = c0660fo5.p();
                                                String str11 = str7;
                                                if (p16 == 1635148611) {
                                                    int i59 = i57 + 8;
                                                    GA.c(null, str9 == null);
                                                    c0660fo5.i(i59);
                                                    C1285u a6 = C1285u.a(c0660fo5);
                                                    c1199s13.f14058a = a6.f14378b;
                                                    if (z12) {
                                                        z11 = true;
                                                    } else {
                                                        f9 = a6.f14384j;
                                                        z11 = false;
                                                    }
                                                    list = a6.f14377a;
                                                    str4 = a6.f14385k;
                                                    i32 = a6.g;
                                                    i33 = a6.f14382h;
                                                    i34 = a6.f14383i;
                                                    z12 = z11;
                                                    i35 = a6.e;
                                                    i36 = a6.f14381f;
                                                    str5 = "video/avc";
                                                } else if (p16 == 1752589123) {
                                                    int i60 = i57 + 8;
                                                    GA.c(null, str9 == null);
                                                    c0660fo5.i(i60);
                                                    Q a7 = Q.a(c0660fo5);
                                                    c1199s13.f14058a = a7.f9802b;
                                                    if (z12) {
                                                        z10 = true;
                                                    } else {
                                                        f9 = a7.f9806h;
                                                        z10 = false;
                                                    }
                                                    list = a7.f9801a;
                                                    str4 = a7.f9807i;
                                                    i32 = a7.e;
                                                    i33 = a7.f9805f;
                                                    i34 = a7.g;
                                                    z12 = z10;
                                                    i35 = a7.f9803c;
                                                    i36 = a7.f9804d;
                                                    str5 = "video/hevc";
                                                } else {
                                                    if (p16 == 1685480259 || p16 == 1685485123) {
                                                        i18 = y7;
                                                        i19 = y6;
                                                        c1199s1 = c1199s13;
                                                        i20 = i49;
                                                        i21 = i6;
                                                        str3 = str10;
                                                        f6 = f9;
                                                        Gw a8 = Gw.a(c0660fo5);
                                                        if (a8 != null) {
                                                            str10 = a8.f8498l;
                                                            str9 = "video/dolby-vision";
                                                            f9 = f6;
                                                        }
                                                        f9 = f6;
                                                        str10 = str3;
                                                    } else if (p16 == 1987076931) {
                                                        GA.c(null, str9 == null);
                                                        c0660fo5.i(i57 + 12);
                                                        c0660fo5.j(2);
                                                        int u4 = c0660fo5.u();
                                                        int i61 = u4 >> 4;
                                                        int i62 = u4 & 1;
                                                        int u5 = c0660fo5.u();
                                                        int u6 = c0660fo5.u();
                                                        int a9 = PD.a(u5);
                                                        i18 = y7;
                                                        i19 = y6;
                                                        i53 = 1 != i62 ? 2 : 1;
                                                        i55 = i61;
                                                        i56 = i55;
                                                        i52 = a9;
                                                        c1199s1 = c1199s13;
                                                        i20 = i49;
                                                        i51 = PD.b(u6);
                                                        i21 = i6;
                                                        str9 = i49 == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                                                    } else {
                                                        if (p16 != 1635135811) {
                                                            if (p16 == 1668050025) {
                                                                ByteBuffer order = byteBuffer == null ? ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN) : byteBuffer;
                                                                order.position(21);
                                                                order.putShort(c0660fo5.c());
                                                                order.putShort(c0660fo5.c());
                                                                i18 = y7;
                                                                i19 = y6;
                                                                byteBuffer = order;
                                                                c1199s1 = c1199s13;
                                                                i20 = i49;
                                                                i21 = i6;
                                                            } else {
                                                                if (p16 == 1835295606) {
                                                                    ByteBuffer order2 = byteBuffer == null ? ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN) : byteBuffer;
                                                                    short c6 = c0660fo5.c();
                                                                    short c7 = c0660fo5.c();
                                                                    i20 = i49;
                                                                    short c8 = c0660fo5.c();
                                                                    c1199s1 = c1199s13;
                                                                    short c9 = c0660fo5.c();
                                                                    i21 = i6;
                                                                    short c10 = c0660fo5.c();
                                                                    f6 = f9;
                                                                    short c11 = c0660fo5.c();
                                                                    i18 = y7;
                                                                    short c12 = c0660fo5.c();
                                                                    i19 = y6;
                                                                    short c13 = c0660fo5.c();
                                                                    long C5 = c0660fo5.C();
                                                                    long C6 = c0660fo5.C();
                                                                    str3 = str10;
                                                                    order2.position(1);
                                                                    order2.putShort(c10);
                                                                    order2.putShort(c11);
                                                                    order2.putShort(c6);
                                                                    order2.putShort(c7);
                                                                    order2.putShort(c8);
                                                                    order2.putShort(c9);
                                                                    order2.putShort(c12);
                                                                    order2.putShort(c13);
                                                                    order2.putShort((short) (C5 / 10000));
                                                                    order2.putShort((short) (C6 / 10000));
                                                                    byteBuffer = order2;
                                                                } else {
                                                                    i18 = y7;
                                                                    i19 = y6;
                                                                    c1199s1 = c1199s13;
                                                                    i20 = i49;
                                                                    i21 = i6;
                                                                    str3 = str10;
                                                                    f6 = f9;
                                                                    if (p16 == 1681012275) {
                                                                        GA.c(null, str9 == null);
                                                                        str9 = "video/3gpp";
                                                                    } else if (p16 == 1702061171) {
                                                                        GA.c(null, str9 == null);
                                                                        C1112q1 e = e(i57, c0660fo5);
                                                                        String str12 = (String) e.f13743m;
                                                                        byte[] bArr2 = (byte[]) e.f13744n;
                                                                        if (bArr2 != null) {
                                                                            c1112q1 = e;
                                                                            str9 = str12;
                                                                            list2 = AbstractC1191ru.o(bArr2);
                                                                        } else {
                                                                            c1112q1 = e;
                                                                            str9 = str12;
                                                                        }
                                                                    } else if (p16 == 1885434736) {
                                                                        c0660fo5.i(i57 + 8);
                                                                        f9 = c0660fo5.x() / c0660fo5.x();
                                                                        str10 = str3;
                                                                        z12 = true;
                                                                    } else if (p16 == 1937126244) {
                                                                        int i63 = i57 + 8;
                                                                        while (i63 - i57 < i16) {
                                                                            c0660fo5.i(i63);
                                                                            int p17 = c0660fo5.p() + i63;
                                                                            if (c0660fo5.p() == 1886547818) {
                                                                                bArr = Arrays.copyOfRange(c0660fo5.f12171a, i63, p17);
                                                                            } else {
                                                                                i63 = p17;
                                                                            }
                                                                        }
                                                                        f9 = f6;
                                                                        str10 = str3;
                                                                        bArr = null;
                                                                    } else {
                                                                        if (p16 == 1936995172) {
                                                                            int u7 = c0660fo5.u();
                                                                            c0660fo5.j(3);
                                                                            if (u7 == 0) {
                                                                                int u8 = c0660fo5.u();
                                                                                if (u8 == 0) {
                                                                                    f9 = f6;
                                                                                    str10 = str3;
                                                                                    i54 = 0;
                                                                                } else if (u8 == 1) {
                                                                                    f9 = f6;
                                                                                    str10 = str3;
                                                                                    i54 = 1;
                                                                                } else if (u8 == 2) {
                                                                                    f9 = f6;
                                                                                    str10 = str3;
                                                                                    i54 = 2;
                                                                                } else if (u8 == 3) {
                                                                                    f9 = f6;
                                                                                    str10 = str3;
                                                                                    i54 = 3;
                                                                                }
                                                                            }
                                                                        } else if (p16 == 1668246642) {
                                                                            if (i52 == -1) {
                                                                                if (i51 == -1) {
                                                                                    int p18 = c0660fo5.p();
                                                                                    if (p18 != 1852009592 && p18 != 1852009571) {
                                                                                        AbstractC0821jb.x("Unsupported color type: ".concat(AbstractC1024o1.i(p18)));
                                                                                        f9 = f6;
                                                                                        str10 = str3;
                                                                                        i51 = -1;
                                                                                    } else {
                                                                                        int y8 = c0660fo5.y();
                                                                                        int y9 = c0660fo5.y();
                                                                                        c0660fo5.j(2);
                                                                                        int i64 = 19;
                                                                                        if (i16 != 19) {
                                                                                            i64 = i16;
                                                                                        } else if ((c0660fo5.u() & 128) != 0) {
                                                                                            z8 = true;
                                                                                            int a10 = PD.a(y8);
                                                                                            int i65 = true == z8 ? 2 : 1;
                                                                                            i52 = a10;
                                                                                            i51 = PD.b(y9);
                                                                                            i53 = i65;
                                                                                            i16 = i64;
                                                                                        }
                                                                                        z8 = false;
                                                                                        int a102 = PD.a(y8);
                                                                                        if (true == z8) {
                                                                                        }
                                                                                        i52 = a102;
                                                                                        i51 = PD.b(y9);
                                                                                        i53 = i65;
                                                                                        i16 = i64;
                                                                                    }
                                                                                } else {
                                                                                    f9 = f6;
                                                                                    str10 = str3;
                                                                                }
                                                                                i52 = -1;
                                                                            }
                                                                        }
                                                                        f9 = f6;
                                                                        str10 = str3;
                                                                    }
                                                                }
                                                                f9 = f6;
                                                                str10 = str3;
                                                            }
                                                            break;
                                                        }
                                                        int i66 = i16 - 8;
                                                        byte[] bArr3 = new byte[i66];
                                                        c0660fo5.e(bArr3, 0, i66);
                                                        Iu o5 = AbstractC1191ru.o(bArr3);
                                                        c0660fo5.i(i57 + 8);
                                                        byte[] bArr4 = c0660fo5.f12171a;
                                                        C0542d0 c0542d0 = new C0542d0(bArr4.length, bArr4);
                                                        c0542d0.r(c0660fo5.f12172b * 8);
                                                        c0542d0.u(1);
                                                        int f10 = c0542d0.f(3);
                                                        c0542d0.t(6);
                                                        boolean v5 = c0542d0.v();
                                                        boolean v6 = c0542d0.v();
                                                        int i67 = -1;
                                                        if (f10 == 2) {
                                                            if (v5) {
                                                                i23 = true == v6 ? 12 : 10;
                                                                i24 = i23;
                                                                i22 = 1;
                                                                c0542d0.t(13);
                                                                c0542d0.s();
                                                                f7 = c0542d0.f(4);
                                                                if (f7 == i22) {
                                                                    AbstractC0821jb.v("Unsupported obu_type: " + f7);
                                                                    pd2 = new PD(null, -1, -1, -1, i23, i24);
                                                                } else if (c0542d0.v()) {
                                                                    AbstractC0821jb.v("Unsupported obu_extension_flag");
                                                                    pd2 = new PD(null, -1, -1, -1, i23, i24);
                                                                } else {
                                                                    boolean v7 = c0542d0.v();
                                                                    c0542d0.s();
                                                                    if (v7 && c0542d0.f(8) > 127) {
                                                                        AbstractC0821jb.v("Excessive obu_size");
                                                                        pd2 = new PD(null, -1, -1, -1, i23, i24);
                                                                    } else {
                                                                        int f11 = c0542d0.f(3);
                                                                        c0542d0.s();
                                                                        if (c0542d0.v()) {
                                                                            AbstractC0821jb.v("Unsupported reduced_still_picture_header");
                                                                            pd2 = new PD(null, -1, -1, -1, i23, i24);
                                                                        } else if (c0542d0.v()) {
                                                                            AbstractC0821jb.v("Unsupported timing_info_present_flag");
                                                                            pd2 = new PD(null, -1, -1, -1, i23, i24);
                                                                        } else if (c0542d0.v()) {
                                                                            AbstractC0821jb.v("Unsupported initial_display_delay_present_flag");
                                                                            pd2 = new PD(null, -1, -1, -1, i23, i24);
                                                                        } else {
                                                                            int f12 = c0542d0.f(5);
                                                                            int i68 = 0;
                                                                            while (i68 <= f12) {
                                                                                c0542d0.t(12);
                                                                                Iu iu2 = o5;
                                                                                if (c0542d0.f(5) > 7) {
                                                                                    c0542d0.s();
                                                                                }
                                                                                i68++;
                                                                                o5 = iu2;
                                                                            }
                                                                            list2 = o5;
                                                                            int f13 = c0542d0.f(4);
                                                                            int f14 = c0542d0.f(4);
                                                                            c0542d0.t(f13 + 1);
                                                                            c0542d0.t(f14 + 1);
                                                                            if (c0542d0.v()) {
                                                                                i25 = 7;
                                                                                c0542d0.t(7);
                                                                            } else {
                                                                                i25 = 7;
                                                                            }
                                                                            c0542d0.t(i25);
                                                                            boolean v8 = c0542d0.v();
                                                                            if (v8) {
                                                                                c0542d0.t(2);
                                                                            }
                                                                            int i69 = c0542d0.v() ? 1 : 1;
                                                                            if (!c0542d0.v()) {
                                                                                c0542d0.t(i69);
                                                                            }
                                                                            if (v8) {
                                                                                i26 = 3;
                                                                                c0542d0.t(3);
                                                                            } else {
                                                                                i26 = 3;
                                                                            }
                                                                            c0542d0.t(i26);
                                                                            boolean v9 = c0542d0.v();
                                                                            if (f11 == 2) {
                                                                                if (v9) {
                                                                                    c0542d0.s();
                                                                                }
                                                                            }
                                                                            if (c0542d0.v()) {
                                                                                z9 = true;
                                                                                if (c0542d0.v()) {
                                                                                    i27 = i24;
                                                                                    i28 = -1;
                                                                                    i29 = -1;
                                                                                } else {
                                                                                    int f15 = c0542d0.f(8);
                                                                                    int f16 = c0542d0.f(8);
                                                                                    int f17 = c0542d0.f(8);
                                                                                    if (z9) {
                                                                                        i30 = 1;
                                                                                    } else {
                                                                                        i30 = 1;
                                                                                        if (f15 == 1) {
                                                                                            i31 = 13;
                                                                                            if (f16 == 13) {
                                                                                                if (f17 == 0) {
                                                                                                    f8 = 1;
                                                                                                    f15 = 1;
                                                                                                    i67 = PD.a(f15);
                                                                                                    int i70 = f8 != i30 ? 1 : 2;
                                                                                                    i29 = PD.b(i31);
                                                                                                    i27 = i24;
                                                                                                    i28 = i70;
                                                                                                } else {
                                                                                                    f16 = 13;
                                                                                                }
                                                                                            }
                                                                                            f15 = 1;
                                                                                        }
                                                                                    }
                                                                                    f8 = c0542d0.f(i30);
                                                                                    i31 = f16;
                                                                                    i67 = PD.a(f15);
                                                                                    if (f8 != i30) {
                                                                                    }
                                                                                    i29 = PD.b(i31);
                                                                                    i27 = i24;
                                                                                    i28 = i70;
                                                                                }
                                                                                pd = new PD(null, i67, i28, i29, i23, i27);
                                                                                int i71 = pd.f9706c;
                                                                                int i72 = pd.f9705b;
                                                                                int i73 = pd.f9704a;
                                                                                int i74 = pd.f9708f;
                                                                                i18 = y7;
                                                                                i19 = y6;
                                                                                i55 = pd.e;
                                                                                i51 = i71;
                                                                                i53 = i72;
                                                                                c1199s1 = c1199s13;
                                                                                i20 = i49;
                                                                                i21 = i6;
                                                                                i56 = i74;
                                                                                str9 = "video/av01";
                                                                                i52 = i73;
                                                                            }
                                                                            z9 = false;
                                                                            if (c0542d0.v()) {
                                                                            }
                                                                            pd = new PD(null, i67, i28, i29, i23, i27);
                                                                            int i712 = pd.f9706c;
                                                                            int i722 = pd.f9705b;
                                                                            int i732 = pd.f9704a;
                                                                            int i742 = pd.f9708f;
                                                                            i18 = y7;
                                                                            i19 = y6;
                                                                            i55 = pd.e;
                                                                            i51 = i712;
                                                                            i53 = i722;
                                                                            c1199s1 = c1199s13;
                                                                            i20 = i49;
                                                                            i21 = i6;
                                                                            i56 = i742;
                                                                            str9 = "video/av01";
                                                                            i52 = i732;
                                                                        }
                                                                    }
                                                                }
                                                                list2 = o5;
                                                                pd = pd2;
                                                                int i7122 = pd.f9706c;
                                                                int i7222 = pd.f9705b;
                                                                int i7322 = pd.f9704a;
                                                                int i7422 = pd.f9708f;
                                                                i18 = y7;
                                                                i19 = y6;
                                                                i55 = pd.e;
                                                                i51 = i7122;
                                                                i53 = i7222;
                                                                c1199s1 = c1199s13;
                                                                i20 = i49;
                                                                i21 = i6;
                                                                i56 = i7422;
                                                                str9 = "video/av01";
                                                                i52 = i7322;
                                                            } else {
                                                                v5 = false;
                                                                f10 = 2;
                                                            }
                                                        }
                                                        i22 = 1;
                                                        if (f10 <= 2) {
                                                            i23 = true != v5 ? 8 : 10;
                                                            i24 = i23;
                                                        } else {
                                                            i23 = -1;
                                                            i24 = -1;
                                                        }
                                                        c0542d0.t(13);
                                                        c0542d0.s();
                                                        f7 = c0542d0.f(4);
                                                        if (f7 == i22) {
                                                        }
                                                        list2 = o5;
                                                        pd = pd2;
                                                        int i71222 = pd.f9706c;
                                                        int i72222 = pd.f9705b;
                                                        int i73222 = pd.f9704a;
                                                        int i74222 = pd.f9708f;
                                                        i18 = y7;
                                                        i19 = y6;
                                                        i55 = pd.e;
                                                        i51 = i71222;
                                                        i53 = i72222;
                                                        c1199s1 = c1199s13;
                                                        i20 = i49;
                                                        i21 = i6;
                                                        i56 = i74222;
                                                        str9 = "video/av01";
                                                        i52 = i73222;
                                                    }
                                                    i48 = i58 + i16;
                                                    i47 = i17;
                                                    str7 = str11;
                                                    i49 = i20;
                                                    c1199s13 = c1199s1;
                                                    i6 = i21;
                                                    y7 = i18;
                                                    y6 = i19;
                                                }
                                                i18 = y7;
                                                i19 = y6;
                                                i56 = i36;
                                                i55 = i35;
                                                c1199s1 = c1199s13;
                                                i20 = i49;
                                                i21 = i6;
                                                i53 = i33;
                                                i51 = i34;
                                                str10 = str4;
                                                i52 = i32;
                                                str9 = str5;
                                                list2 = list;
                                                i48 = i58 + i16;
                                                i47 = i17;
                                                str7 = str11;
                                                i49 = i20;
                                                c1199s13 = c1199s1;
                                                i6 = i21;
                                                y7 = i18;
                                                y6 = i19;
                                            }
                                            int i75 = y7;
                                            int i76 = y6;
                                            i14 = i47;
                                            C1199s1 c1199s14 = c1199s13;
                                            int i77 = i6;
                                            String str13 = str10;
                                            float f18 = f9;
                                            if (str9 == null) {
                                                c1199s12 = c1199s14;
                                                i15 = i77;
                                            } else {
                                                S s4 = new S();
                                                s4.a(i8);
                                                s4.b(str9);
                                                s4.f10049i = str13;
                                                s4.f10057q = i76;
                                                s4.f10058r = i75;
                                                s4.f10061u = f18;
                                                i15 = i77;
                                                s4.f10060t = i15;
                                                s4.f10062v = bArr;
                                                s4.f10063w = i54;
                                                s4.f10054n = list2;
                                                s4.f10055o = c0995nG4;
                                                s4.f10064x = new PD(byteBuffer != null ? byteBuffer.array() : null, i52, i53, i51, i55, i56);
                                                if (c1112q1 != null) {
                                                    C1112q1 c1112q12 = c1112q1;
                                                    s4.g = At.G(c1112q12.f13741k);
                                                    s4.f10048h = At.G(c1112q12.f13742l);
                                                }
                                                c1199s12 = c1199s14;
                                                c1199s12.f14061d = new A0(s4);
                                            }
                                        } else if (p14 == 1836069985 || p14 == 1701733217 || p14 == 1633889587 || p14 == 1700998451 || p14 == 1633889588 || p14 == 1835823201 || p14 == 1685353315 || p14 == 1685353317 || p14 == 1685353320 || p14 == 1685353324 || p14 == 1685353336 || p14 == 1935764850 || p14 == 1935767394 || p14 == 1819304813 || p14 == 1936684916 || p14 == 1953984371 || p14 == 778924082 || p14 == 778924083 || p14 == 1835557169 || p14 == 1835560241 || p14 == 1634492771 || p14 == 1634492791 || p14 == 1970037111 || p14 == 1332770163 || p14 == 1716281667) {
                                            C0660fo c0660fo6 = c0660fo5;
                                            int i78 = p7;
                                            i9 = p12;
                                            i10 = i45;
                                            String str14 = str6;
                                            g(c0660fo6, p14, i46, p13, i78, str14, z6, c0995nG, c1199s12, i44);
                                            c0660fo5 = c0660fo6;
                                            i8 = i78;
                                            i13 = i46;
                                            i14 = p13;
                                            str = str14;
                                            i11 = i44;
                                            arrayList2 = arrayList4;
                                            i15 = i6;
                                            i12 = i37;
                                            c0936m13 = c0936m15;
                                            pair = create2;
                                        } else if (p14 == 1414810956 || p14 == 1954034535 || p14 == 2004251764 || p14 == 1937010800 || p14 == 1664495672) {
                                            c0660fo5.i(i46 + 16);
                                            String str15 = "application/ttml+xml";
                                            if (p14 != 1414810956) {
                                                if (p14 == 1954034535) {
                                                    int i79 = p13 - 16;
                                                    byte[] bArr5 = new byte[i79];
                                                    c0660fo5.e(bArr5, 0, i79);
                                                    str15 = "application/x-quicktime-tx3g";
                                                    iu = AbstractC1191ru.o(bArr5);
                                                    j11 = Long.MAX_VALUE;
                                                    c0660fo = c0660fo5;
                                                    S s5 = new S();
                                                    s5.a(p7);
                                                    s5.b(str15);
                                                    s5.f10046d = str6;
                                                    s5.f10056p = j11;
                                                    s5.f10054n = iu;
                                                    c1199s12.f14061d = new A0(s5);
                                                    i8 = p7;
                                                    i9 = p12;
                                                    i10 = i45;
                                                    i11 = i44;
                                                    arrayList2 = arrayList4;
                                                    i15 = i6;
                                                    pair = create2;
                                                    i14 = p13;
                                                    i13 = i46;
                                                    c0660fo5 = c0660fo;
                                                    str = str6;
                                                    i12 = i37;
                                                    c0936m13 = c0936m15;
                                                } else if (p14 == 2004251764) {
                                                    str15 = "application/x-mp4-vtt";
                                                } else if (p14 == 1937010800) {
                                                    c0660fo = c0660fo5;
                                                    j11 = 0;
                                                    iu = null;
                                                    S s52 = new S();
                                                    s52.a(p7);
                                                    s52.b(str15);
                                                    s52.f10046d = str6;
                                                    s52.f10056p = j11;
                                                    s52.f10054n = iu;
                                                    c1199s12.f14061d = new A0(s52);
                                                    i8 = p7;
                                                    i9 = p12;
                                                    i10 = i45;
                                                    i11 = i44;
                                                    arrayList2 = arrayList4;
                                                    i15 = i6;
                                                    pair = create2;
                                                    i14 = p13;
                                                    i13 = i46;
                                                    c0660fo5 = c0660fo;
                                                    str = str6;
                                                    i12 = i37;
                                                    c0936m13 = c0936m15;
                                                } else {
                                                    c1199s12.f14059b = 1;
                                                    str15 = "application/x-mp4-cea-608";
                                                }
                                            }
                                            j11 = Long.MAX_VALUE;
                                            iu = null;
                                            c0660fo = c0660fo5;
                                            S s522 = new S();
                                            s522.a(p7);
                                            s522.b(str15);
                                            s522.f10046d = str6;
                                            s522.f10056p = j11;
                                            s522.f10054n = iu;
                                            c1199s12.f14061d = new A0(s522);
                                            i8 = p7;
                                            i9 = p12;
                                            i10 = i45;
                                            i11 = i44;
                                            arrayList2 = arrayList4;
                                            i15 = i6;
                                            pair = create2;
                                            i14 = p13;
                                            i13 = i46;
                                            c0660fo5 = c0660fo;
                                            str = str6;
                                            i12 = i37;
                                            c0936m13 = c0936m15;
                                        } else {
                                            if (p14 == 1835365492) {
                                                c0660fo5.i(i46 + 16);
                                                c0660fo5.F();
                                                String F4 = c0660fo5.F();
                                                if (F4 != null) {
                                                    S s6 = new S();
                                                    s6.a(p7);
                                                    s6.b(F4);
                                                    c1199s12.f14061d = new A0(s6);
                                                }
                                            } else if (p14 == 1667329389) {
                                                S s7 = new S();
                                                s7.a(p7);
                                                s7.b("application/x-camera-motion");
                                                c1199s12.f14061d = new A0(s7);
                                            }
                                            i8 = p7;
                                            i9 = p12;
                                            i10 = i45;
                                            i11 = i44;
                                            arrayList2 = arrayList4;
                                            i15 = i6;
                                            c0936m13 = c0936m15;
                                            pair = create2;
                                            i14 = p13;
                                            i13 = i46;
                                            str = str6;
                                            i12 = i37;
                                        }
                                        c0660fo5.i(i13 + i14);
                                        i44 = i11 + 1;
                                        i6 = i15;
                                        p12 = i9;
                                        i38 = i10;
                                        str6 = str;
                                        arrayList4 = arrayList2;
                                        i37 = i12;
                                        create2 = pair;
                                        c0936m15 = c0936m13;
                                        p7 = i8;
                                        c1199s12 = c1199s12;
                                    }
                                    int i80 = i38;
                                    int i81 = p7;
                                    arrayList = arrayList4;
                                    i7 = i37;
                                    C0936m1 c0936m16 = c0936m15;
                                    Pair pair2 = create2;
                                    if (z5) {
                                        c0936m12 = c0936m16;
                                    } else {
                                        c0936m12 = c0936m16;
                                        C0936m1 j16 = c0936m12.j(1701082227);
                                        if (j16 != null) {
                                            C0980n1 k10 = j16.k(1701606260);
                                            if (k10 == null) {
                                                create = null;
                                            } else {
                                                C0660fo c0660fo7 = k10.f13214c;
                                                c0660fo7.i(8);
                                                int h8 = AbstractC1024o1.h(c0660fo7.p());
                                                int x2 = c0660fo7.x();
                                                long[] jArr3 = new long[x2];
                                                long[] jArr4 = new long[x2];
                                                for (int i82 = 0; i82 < x2; i82++) {
                                                    jArr3[i82] = h8 == 1 ? c0660fo7.D() : c0660fo7.C();
                                                    jArr4[i82] = h8 == 1 ? c0660fo7.B() : c0660fo7.p();
                                                    if (c0660fo7.c() == 1) {
                                                        c0660fo7.j(2);
                                                    } else {
                                                        throw new IllegalArgumentException("Unsupported media rate.");
                                                    }
                                                }
                                                create = Pair.create(jArr3, jArr4);
                                            }
                                            if (create != null) {
                                                jArr = (long[]) create.first;
                                                jArr2 = (long[]) create.second;
                                                if (((A0) c1199s12.f14061d) != null) {
                                                    interfaceC1542zt2 = interfaceC1542zt;
                                                    e12 = null;
                                                } else {
                                                    interfaceC1542zt2 = interfaceC1542zt;
                                                    e12 = new E1(i81, i80, ((Long) pair2.first).longValue(), j10, j7, (A0) c1199s12.f14061d, c1199s12.f14059b, (F1[]) c1199s12.f14060c, c1199s12.f14058a, jArr, jArr2);
                                                }
                                            }
                                        }
                                    }
                                    jArr = null;
                                    jArr2 = null;
                                    if (((A0) c1199s12.f14061d) != null) {
                                    }
                                } else {
                                    throw C1303ua.a(null, "Malformed sample table (stbl) missing sample description (stsd)");
                                }
                            } else {
                                p9 = 65536;
                                p10 = -65536;
                            }
                        }
                        p8 = 0;
                    }
                    if (p8 == 0) {
                        if (p9 == -65536) {
                            if (p10 != 65536) {
                                i42 = p10;
                            } else if (p11 == 0) {
                                i6 = 270;
                                if (j6 == -9223372036854775807L) {
                                }
                                long j132 = a(k6.f13214c).f13901m;
                                if (j9 == -9223372036854775807L) {
                                }
                                C0936m1 j142 = j12.j(1835626086);
                                j142.getClass();
                                C0936m1 j152 = j142.j(1937007212);
                                j152.getClass();
                                C0980n1 k92 = j12.k(1835296868);
                                k92.getClass();
                                C0660fo c0660fo42 = k92.f13214c;
                                c0660fo42.i(8);
                                int h72 = AbstractC1024o1.h(c0660fo42.p());
                                c0660fo42.j(h72 == 0 ? 8 : 16);
                                if (h72 == 0) {
                                }
                                long C22 = c0660fo42.C();
                                c0660fo42.j(i43);
                                int y52 = c0660fo42.y();
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append((char) (((y52 >> 10) & 31) + 96));
                                sb2.append((char) (((y52 >> 5) & 31) + 96));
                                sb2.append((char) ((y52 & 31) + 96));
                                Pair create22 = Pair.create(Long.valueOf(C22), sb2.toString());
                                k5 = j152.k(1937011556);
                                if (k5 != null) {
                                }
                            }
                            p9 = -65536;
                        } else {
                            i42 = p10;
                        }
                        p8 = 0;
                    } else {
                        i42 = p10;
                    }
                    i6 = (p8 == -65536 && p9 == 0 && i42 == 0 && p11 == -65536) ? 180 : 0;
                    if (j6 == -9223372036854775807L) {
                    }
                    long j1322 = a(k6.f13214c).f13901m;
                    if (j9 == -9223372036854775807L) {
                    }
                    C0936m1 j1422 = j12.j(1835626086);
                    j1422.getClass();
                    C0936m1 j1522 = j1422.j(1937007212);
                    j1522.getClass();
                    C0980n1 k922 = j12.k(1835296868);
                    k922.getClass();
                    C0660fo c0660fo422 = k922.f13214c;
                    c0660fo422.i(8);
                    int h722 = AbstractC1024o1.h(c0660fo422.p());
                    c0660fo422.j(h722 == 0 ? 8 : 16);
                    if (h722 == 0) {
                    }
                    long C222 = c0660fo422.C();
                    c0660fo422.j(i43);
                    int y522 = c0660fo422.y();
                    StringBuilder sb22 = new StringBuilder();
                    sb22.append((char) (((y522 >> 10) & 31) + 96));
                    sb22.append((char) (((y522 >> 5) & 31) + 96));
                    sb22.append((char) ((y522 & 31) + 96));
                    Pair create222 = Pair.create(Long.valueOf(C222), sb22.toString());
                    k5 = j1522.k(1937011556);
                    if (k5 != null) {
                    }
                }
                E1 e13 = (E1) interfaceC1542zt2.a(e12);
                if (e13 != null) {
                    C0936m1 j17 = c0936m12.j(1835297121);
                    j17.getClass();
                    C0936m1 j18 = j17.j(1835626086);
                    j18.getClass();
                    C0936m1 j19 = j18.j(1937007212);
                    j19.getClass();
                    H1 f19 = f(e13, j19, p5);
                    arrayList3 = arrayList;
                    arrayList3.add(f19);
                } else {
                    arrayList3 = arrayList;
                }
            }
            i37 = i7 + 1;
            c0936m14 = c0936m1;
            arrayList4 = arrayList3;
        }
    }

    public static int c(C0660fo c0660fo) {
        int u4 = c0660fo.u();
        int i6 = u4 & 127;
        while ((u4 & 128) == 128) {
            u4 = c0660fo.u();
            i6 = (i6 << 7) | (u4 & 127);
        }
        return i6;
    }

    public static Pair d(C0660fo c0660fo, int i6, int i7) {
        boolean z5;
        boolean z6;
        boolean z7;
        Integer num;
        F1 f12;
        Pair create;
        int i8;
        int i9;
        Integer num2;
        boolean z8;
        int i10 = c0660fo.f12172b;
        while (i10 - i6 < i7) {
            c0660fo.i(i10);
            int p5 = c0660fo.p();
            boolean z9 = true;
            if (p5 > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            GA.c("childAtomSize must be positive", z5);
            if (c0660fo.p() == 1936289382) {
                int i11 = i10 + 8;
                int i12 = -1;
                Integer num3 = null;
                String str = null;
                int i13 = 0;
                while (i11 - i10 < p5) {
                    c0660fo.i(i11);
                    int p6 = c0660fo.p();
                    int p7 = c0660fo.p();
                    if (p7 == 1718775137) {
                        num3 = Integer.valueOf(c0660fo.p());
                    } else if (p7 == 1935894637) {
                        c0660fo.j(4);
                        str = c0660fo.a(4, AbstractC1498yt.f15670c);
                    } else if (p7 == 1935894633) {
                        i12 = i11;
                        i13 = p6;
                    }
                    i11 += p6;
                }
                byte[] bArr = null;
                if (!"cenc".equals(str) && !"cbc1".equals(str) && !"cens".equals(str) && !"cbcs".equals(str)) {
                    create = null;
                } else {
                    if (num3 != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    GA.c("frma atom is mandatory", z6);
                    if (i12 != -1) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    GA.c("schi atom is mandatory", z7);
                    int i14 = i12 + 8;
                    while (true) {
                        if (i14 - i12 < i13) {
                            c0660fo.i(i14);
                            int p8 = c0660fo.p();
                            if (c0660fo.p() == 1952804451) {
                                int h6 = AbstractC1024o1.h(c0660fo.p());
                                c0660fo.j(1);
                                if (h6 == 0) {
                                    c0660fo.j(1);
                                    i9 = 0;
                                    i8 = 0;
                                } else {
                                    int u4 = c0660fo.u();
                                    i8 = u4 & 15;
                                    i9 = (u4 & 240) >> 4;
                                }
                                if (c0660fo.u() == 1) {
                                    num2 = num3;
                                    z8 = true;
                                } else {
                                    num2 = num3;
                                    z8 = false;
                                }
                                int u5 = c0660fo.u();
                                byte[] bArr2 = new byte[16];
                                c0660fo.e(bArr2, 0, 16);
                                if (z8 && u5 == 0) {
                                    int u6 = c0660fo.u();
                                    byte[] bArr3 = new byte[u6];
                                    c0660fo.e(bArr3, 0, u6);
                                    bArr = bArr3;
                                }
                                num = num2;
                                f12 = new F1(z8, str, u5, bArr2, i9, i8, bArr);
                            } else {
                                i14 += p8;
                            }
                        } else {
                            num = num3;
                            f12 = null;
                            break;
                        }
                    }
                    if (f12 == null) {
                        z9 = false;
                    }
                    GA.c("tenc atom is mandatory", z9);
                    int i15 = AbstractC1230sp.f14158a;
                    create = Pair.create(num, f12);
                }
                if (create != null) {
                    return create;
                }
            }
            i10 += p5;
        }
        return null;
    }

    public static C1112q1 e(int i6, C0660fo c0660fo) {
        long j6;
        c0660fo.i(i6 + 12);
        c0660fo.j(1);
        c(c0660fo);
        c0660fo.j(2);
        int u4 = c0660fo.u();
        if ((u4 & 128) != 0) {
            c0660fo.j(2);
        }
        if ((u4 & 64) != 0) {
            c0660fo.j(c0660fo.u());
        }
        if ((u4 & 32) != 0) {
            c0660fo.j(2);
        }
        c0660fo.j(1);
        c(c0660fo);
        String d6 = AbstractC0734ha.d(c0660fo.u());
        if (!"audio/mpeg".equals(d6) && !"audio/vnd.dts".equals(d6) && !"audio/vnd.dts.hd".equals(d6)) {
            c0660fo.j(4);
            long C2 = c0660fo.C();
            long C5 = c0660fo.C();
            c0660fo.j(1);
            int c6 = c(c0660fo);
            long j7 = C5;
            byte[] bArr = new byte[c6];
            c0660fo.e(bArr, 0, c6);
            if (j7 <= 0) {
                j7 = -1;
            }
            if (C2 > 0) {
                j6 = C2;
            } else {
                j6 = -1;
            }
            return new C1112q1(d6, bArr, j7, j6);
        }
        return new C1112q1(d6, null, -1L, -1L);
    }

    /* JADX WARN: Removed duplicated region for block: B:197:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x02ce A[ADDED_TO_REGION, LOOP:13: B:242:0x02ce->B:245:0x02d8, LOOP_START, PHI: r27
      0x02ce: PHI (r27v2 int) = (r27v1 int), (r27v3 int) binds: [B:241:0x02cc, B:245:0x02d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x02bf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x038e  */
    /* JADX WARN: Type inference failed for: r10v28, types: [java.lang.Object, com.google.android.gms.internal.ads.e1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static H1 f(E1 e12, C0936m1 c0936m1, P p5) {
        C1243t1 c1243t1;
        boolean z5;
        C0660fo c0660fo;
        C0660fo c0660fo2;
        int i6;
        int i7;
        int i8;
        int b2;
        C0660fo c0660fo3;
        long j6;
        int[] iArr;
        long[] jArr;
        int[] iArr2;
        int i9;
        long j7;
        int i10;
        int i11;
        int[] iArr3;
        A0 a02;
        long[] jArr2;
        long j8;
        boolean z6;
        boolean z7;
        int i12;
        int i13;
        int i14;
        int i15;
        long[] jArr3;
        long[] jArr4;
        int[] iArr4;
        int i16;
        int[] iArr5;
        String str;
        long j9;
        int i17;
        int i18;
        long[] jArr5;
        int[] iArr6;
        int i19;
        long[] jArr6;
        long[] jArr7;
        int i20;
        int[] iArr7;
        long j10;
        int i21;
        long[] jArr8;
        long[] jArr9;
        boolean z8;
        boolean z9;
        long[] jArr10;
        int[] iArr8;
        int[] iArr9;
        long j11;
        int[] iArr10;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        boolean z10;
        int length;
        long j12;
        C0980n1 k5 = c0936m1.k(1937011578);
        A0 a03 = e12.f7863f;
        if (k5 != null) {
            ?? obj = new Object();
            C0660fo c0660fo4 = k5.f13214c;
            obj.f11938m = c0660fo4;
            c0660fo4.i(12);
            int x2 = c0660fo4.x();
            if ("audio/raw".equals(a03.f7130m)) {
                int s4 = AbstractC1230sp.s(a03.f7113B, a03.f7143z);
                if (x2 == 0 || x2 % s4 != 0) {
                    AbstractC0821jb.x("Audio sample size mismatch. stsd sample size: " + s4 + ", stsz sample size: " + x2);
                    x2 = s4;
                }
            }
            if (x2 == 0) {
                x2 = -1;
            }
            obj.f11936k = x2;
            obj.f11937l = c0660fo4.x();
            c1243t1 = obj;
        } else {
            C0980n1 k6 = c0936m1.k(1937013298);
            if (k6 != null) {
                c1243t1 = new C1243t1(k6);
            } else {
                throw C1303ua.a(null, "Track has no sample table size information");
            }
        }
        int e = c1243t1.e();
        if (e == 0) {
            return new H1(e12, new long[0], new int[0], 0, new long[0], new int[0], 0L);
        }
        C0980n1 k7 = c0936m1.k(1937007471);
        if (k7 == null) {
            k7 = c0936m1.k(1668232756);
            k7.getClass();
            z5 = true;
        } else {
            z5 = false;
        }
        C0980n1 k8 = c0936m1.k(1937011555);
        k8.getClass();
        C0980n1 k9 = c0936m1.k(1937011827);
        k9.getClass();
        C0980n1 k10 = c0936m1.k(1937011571);
        if (k10 != null) {
            c0660fo = k10.f13214c;
        } else {
            c0660fo = null;
        }
        C0980n1 k11 = c0936m1.k(1668576371);
        if (k11 != null) {
            c0660fo2 = k11.f13214c;
        } else {
            c0660fo2 = null;
        }
        C1068p1 c1068p1 = new C1068p1(k8.f13214c, k7.f13214c, z5);
        C0660fo c0660fo5 = k9.f13214c;
        c0660fo5.i(12);
        int x5 = c0660fo5.x() - 1;
        int x6 = c0660fo5.x();
        int x7 = c0660fo5.x();
        if (c0660fo2 != null) {
            c0660fo2.i(12);
            i6 = c0660fo2.x();
        } else {
            i6 = 0;
        }
        if (c0660fo != null) {
            c0660fo.i(12);
            i7 = c0660fo.x();
            if (i7 <= 0) {
                c0660fo = null;
            } else {
                i8 = c0660fo.x() - 1;
                b2 = c1243t1.b();
                c0660fo3 = c0660fo2;
                String str2 = a03.f7130m;
                C0660fo c0660fo6 = c0660fo;
                C1243t1 c1243t12 = c1243t1;
                if (b2 != -1 || ((!"audio/raw".equals(str2) && !"audio/g711-mlaw".equals(str2) && !"audio/g711-alaw".equals(str2)) || x5 != 0)) {
                    j6 = 0;
                } else {
                    if (i6 == 0 && i7 == 0) {
                        int i27 = c1068p1.f13490a;
                        long[] jArr11 = new long[i27];
                        int[] iArr11 = new int[i27];
                        while (c1068p1.a()) {
                            int i28 = c1068p1.f13491b;
                            jArr11[i28] = c1068p1.f13493d;
                            iArr11[i28] = c1068p1.f13492c;
                        }
                        long j13 = x7;
                        int i29 = 8192 / b2;
                        int i30 = 0;
                        for (int i31 = 0; i31 < i27; i31++) {
                            int i32 = iArr11[i31];
                            int i33 = AbstractC1230sp.f14158a;
                            i30 = (((i32 + i29) - 1) / i29) + i30;
                        }
                        long[] jArr12 = new long[i30];
                        int[] iArr12 = new int[i30];
                        j6 = 0;
                        jArr2 = new long[i30];
                        int[] iArr13 = new int[i30];
                        int i34 = 0;
                        int i35 = 0;
                        int i36 = 0;
                        int i37 = 0;
                        while (i35 < i27) {
                            int i38 = iArr11[i35];
                            long j14 = jArr11[i35];
                            int i39 = i37;
                            int i40 = i27;
                            int i41 = i36;
                            int i42 = i39;
                            int[] iArr14 = iArr11;
                            int i43 = i38;
                            while (i43 > 0) {
                                int min = Math.min(i29, i43);
                                jArr12[i42] = j14;
                                int i44 = i43;
                                int i45 = b2 * min;
                                iArr12[i42] = i45;
                                i41 = Math.max(i41, i45);
                                jArr2[i42] = i34 * j13;
                                iArr13[i42] = 1;
                                j14 += r28[i42];
                                i34 += min;
                                i43 = i44 - min;
                                i42++;
                                iArr12 = iArr12;
                            }
                            i35++;
                            int i46 = i42;
                            i36 = i41;
                            i27 = i40;
                            i37 = i46;
                            iArr11 = iArr14;
                        }
                        j8 = j13 * i34;
                        a02 = a03;
                        iArr5 = iArr13;
                        jArr4 = jArr12;
                        i16 = i36;
                        iArr4 = iArr12;
                        long[] jArr13 = jArr2;
                        long j15 = j8;
                        RoundingMode roundingMode = RoundingMode.FLOOR;
                        long w5 = AbstractC1230sp.w(j15, 1000000L, e12.f7861c, roundingMode);
                        long j16 = e12.f7861c;
                        jArr6 = e12.f7864h;
                        if (jArr6 != null) {
                            AbstractC1230sp.b(jArr13, j16);
                            return new H1(e12, jArr4, iArr4, i16, jArr13, iArr5, w5);
                        }
                        int length2 = jArr6.length;
                        int i47 = e12.f7860b;
                        long[] jArr14 = e12.f7865i;
                        long[] jArr15 = jArr4;
                        if (length2 == 1 && i47 == 1 && (length = jArr13.length) >= 2) {
                            jArr14.getClass();
                            long j17 = jArr14[0];
                            int[] iArr15 = iArr4;
                            i20 = i16;
                            jArr8 = jArr6;
                            iArr7 = iArr5;
                            i21 = i47;
                            jArr9 = jArr14;
                            long w6 = j17 + AbstractC1230sp.w(jArr6[0], e12.f7861c, e12.f7862d, roundingMode);
                            int i48 = length - 1;
                            int max = Math.max(0, Math.min(4, i48));
                            int max2 = Math.max(0, Math.min(length - 4, i48));
                            long j18 = jArr13[0];
                            if (j18 <= j17 && j17 < jArr13[max] && jArr13[max2] < w6 && w6 <= j15) {
                                j10 = j15;
                                long w7 = AbstractC1230sp.w(j17 - j18, a02.f7112A, e12.f7861c, roundingMode);
                                long w8 = AbstractC1230sp.w(j10 - w6, a02.f7112A, e12.f7861c, roundingMode);
                                if (w7 == j6) {
                                    if (w8 != j6) {
                                        j12 = j6;
                                    }
                                    jArr7 = jArr15;
                                } else {
                                    j12 = w7;
                                }
                                if (j12 <= 2147483647L && w8 <= 2147483647L) {
                                    p5.f9680a = (int) j12;
                                    p5.f9681b = (int) w8;
                                    AbstractC1230sp.b(jArr13, j16);
                                    return new H1(e12, jArr15, iArr15, i20, jArr13, iArr7, AbstractC1230sp.w(jArr8[0], 1000000L, e12.f7862d, roundingMode));
                                }
                                jArr7 = jArr15;
                            } else {
                                jArr7 = jArr15;
                                j10 = j15;
                            }
                            iArr4 = iArr15;
                        } else {
                            jArr7 = jArr15;
                            i20 = i16;
                            iArr7 = iArr5;
                            j10 = j15;
                            i21 = i47;
                            jArr8 = jArr6;
                            jArr9 = jArr14;
                        }
                        int length3 = jArr8.length;
                        int i49 = 1;
                        if (length3 == 1) {
                            if (jArr8[0] == j6) {
                                jArr9.getClass();
                                long j19 = jArr9[0];
                                for (int i50 = 0; i50 < jArr13.length; i50++) {
                                    jArr13[i50] = AbstractC1230sp.w(jArr13[i50] - j19, 1000000L, e12.f7861c, RoundingMode.FLOOR);
                                }
                                return new H1(e12, jArr7, iArr4, i20, jArr13, iArr7, AbstractC1230sp.w(j10 - j19, 1000000L, e12.f7861c, RoundingMode.FLOOR));
                            }
                            length3 = 1;
                            i49 = 1;
                        }
                        int[] iArr16 = iArr7;
                        if (i21 == i49) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        int[] iArr17 = new int[length3];
                        int[] iArr18 = new int[length3];
                        jArr9.getClass();
                        int i51 = 0;
                        int i52 = 0;
                        boolean z11 = false;
                        int i53 = 0;
                        while (i52 < jArr8.length) {
                            boolean z12 = z8;
                            int[] iArr19 = iArr17;
                            long j20 = jArr9[i52];
                            if (j20 != -1) {
                                i22 = i52;
                                boolean z13 = z11;
                                long w9 = AbstractC1230sp.w(jArr8[i52], e12.f7861c, e12.f7862d, RoundingMode.FLOOR);
                                iArr10 = iArr18;
                                iArr19[i22] = AbstractC1230sp.l(jArr13, j20, true);
                                long j21 = j20 + w9;
                                int binarySearch = Arrays.binarySearch(jArr13, j21);
                                if (binarySearch < 0) {
                                    i24 = ~binarySearch;
                                } else {
                                    while (true) {
                                        i23 = binarySearch + 1;
                                        if (i23 >= jArr13.length || jArr13[i23] != j21) {
                                            break;
                                        }
                                        binarySearch = i23;
                                    }
                                    if (!z12) {
                                        i24 = i23;
                                    } else {
                                        i24 = binarySearch;
                                    }
                                }
                                iArr10[i22] = i24;
                                while (true) {
                                    i25 = iArr19[i22];
                                    i26 = iArr10[i22];
                                    if (i25 >= i26 || (iArr16[i25] & 1) != 0) {
                                        break;
                                    }
                                    iArr19[i22] = i25 + 1;
                                }
                                int i54 = (i26 - i25) + i51;
                                if (i53 != i25) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                z11 = z13 | z10;
                                i53 = i26;
                                i51 = i54;
                            } else {
                                iArr10 = iArr18;
                                i22 = i52;
                            }
                            i52 = i22 + 1;
                            z8 = z12;
                            iArr17 = iArr19;
                            iArr18 = iArr10;
                        }
                        int[] iArr20 = iArr18;
                        int[] iArr21 = iArr17;
                        boolean z14 = z11;
                        if (i51 != e) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean z15 = z14 | z9;
                        if (z15) {
                            jArr10 = new long[i51];
                        } else {
                            jArr10 = jArr7;
                        }
                        if (z15) {
                            iArr8 = new int[i51];
                        } else {
                            iArr8 = iArr4;
                        }
                        if (true == z15) {
                            i20 = 0;
                        }
                        if (z15) {
                            iArr9 = new int[i51];
                        } else {
                            iArr9 = iArr16;
                        }
                        long[] jArr16 = new long[i51];
                        long j22 = j6;
                        int i55 = 0;
                        int i56 = 0;
                        while (i55 < jArr8.length) {
                            long j23 = jArr9[i55];
                            int i57 = iArr21[i55];
                            boolean z16 = z15;
                            int i58 = iArr20[i55];
                            long[] jArr17 = jArr8;
                            if (z16) {
                                int i59 = i58 - i57;
                                System.arraycopy(jArr7, i57, jArr10, i56, i59);
                                System.arraycopy(iArr4, i57, iArr8, i56, i59);
                                System.arraycopy(iArr16, i57, iArr9, i56, i59);
                            }
                            int i60 = i20;
                            while (i57 < i58) {
                                RoundingMode roundingMode2 = RoundingMode.FLOOR;
                                long[] jArr18 = jArr7;
                                int[] iArr22 = iArr4;
                                long w10 = AbstractC1230sp.w(j22, 1000000L, e12.f7862d, roundingMode2);
                                long w11 = AbstractC1230sp.w(jArr13[i57] - j23, 1000000L, e12.f7861c, roundingMode2);
                                int i61 = i58;
                                long[] jArr19 = jArr13;
                                int i62 = i21;
                                if (i21 != 1) {
                                    j11 = j6;
                                    w11 = Math.max(j11, w11);
                                } else {
                                    j11 = j6;
                                }
                                jArr16[i56] = w10 + w11;
                                if (z16 && iArr8[i56] > i60) {
                                    i60 = iArr22[i57];
                                }
                                i56++;
                                i57++;
                                i58 = i61;
                                j6 = j11;
                                jArr7 = jArr18;
                                iArr4 = iArr22;
                                i21 = i62;
                                jArr13 = jArr19;
                            }
                            j22 += jArr17[i55];
                            i55++;
                            z15 = z16;
                            i20 = i60;
                            jArr8 = jArr17;
                            jArr7 = jArr7;
                            iArr4 = iArr4;
                            i21 = i21;
                            jArr13 = jArr13;
                        }
                        return new H1(e12, jArr10, iArr8, i20, jArr16, iArr9, AbstractC1230sp.w(j22, 1000000L, e12.f7862d, RoundingMode.FLOOR));
                    }
                    j6 = 0;
                    x5 = 0;
                }
                long[] jArr20 = new long[e];
                iArr = new int[e];
                jArr = new long[e];
                iArr2 = new int[e];
                i9 = i7;
                int i63 = i8;
                int i64 = x6;
                int i65 = i6;
                j7 = j6;
                long j24 = j7;
                i10 = 0;
                int i66 = 0;
                i11 = 0;
                int i67 = 0;
                int i68 = x5;
                int i69 = 0;
                while (true) {
                    if (i10 >= e) {
                        j9 = j7;
                        boolean z17 = true;
                        while (true) {
                            if (i11 == 0) {
                                z17 = c1068p1.a();
                                i17 = e;
                                if (z17) {
                                    j9 = c1068p1.f13493d;
                                    i11 = c1068p1.f13492c;
                                    a03 = a03;
                                    e = i17;
                                } else {
                                    i18 = 0;
                                    break;
                                }
                            } else {
                                i17 = e;
                                i18 = i11;
                                break;
                            }
                        }
                        a02 = a03;
                        if (!z17) {
                            AbstractC0821jb.x("Unexpected end of chunk data");
                            jArr20 = Arrays.copyOf(jArr20, i10);
                            iArr = Arrays.copyOf(iArr, i10);
                            long[] copyOf = Arrays.copyOf(jArr, i10);
                            iArr3 = Arrays.copyOf(iArr2, i10);
                            e = i10;
                            jArr2 = copyOf;
                            break;
                        }
                        if (c0660fo3 != null) {
                            while (true) {
                                if (i67 != 0) {
                                    break;
                                }
                                if (i65 > 0) {
                                    i65--;
                                    i67 = c0660fo3.x();
                                    i69 = c0660fo3.p();
                                } else {
                                    i67 = 0;
                                    break;
                                }
                            }
                            i67--;
                        }
                        jArr20[i10] = j9;
                        int f6 = c1243t12.f();
                        iArr[i10] = f6;
                        if (f6 > i66) {
                            i66 = f6;
                            iArr6 = iArr2;
                            jArr5 = jArr;
                        } else {
                            jArr5 = jArr;
                            iArr6 = iArr2;
                        }
                        jArr5[i10] = j24 + i69;
                        if (c0660fo6 == null) {
                            i19 = 1;
                        } else {
                            i19 = 0;
                        }
                        iArr6[i10] = i19;
                        if (i10 == i63) {
                            iArr6[i10] = 1;
                            i9--;
                            if (i9 > 0) {
                                c0660fo6.getClass();
                                i63 = c0660fo6.x() - 1;
                            }
                        }
                        j24 += x7;
                        int i70 = i64 - 1;
                        if (i70 == 0) {
                            if (i68 > 0) {
                                i68--;
                                i64 = c0660fo5.x();
                                x7 = c0660fo5.p();
                            } else {
                                i64 = 0;
                            }
                        } else {
                            i64 = i70;
                        }
                        long j25 = j9 + iArr[i10];
                        i11 = i18 - 1;
                        i10++;
                        e = i17;
                        jArr = jArr5;
                        iArr2 = iArr6;
                        a03 = a02;
                        j7 = j25;
                    } else {
                        iArr3 = iArr2;
                        a02 = a03;
                        jArr2 = jArr;
                        break;
                    }
                }
                int[] iArr23 = iArr;
                j8 = j24 + i69;
                if (c0660fo3 != null) {
                    while (i65 > 0) {
                        if (c0660fo3.x() != 0) {
                            z6 = false;
                            break;
                        }
                        c0660fo3.p();
                        i65--;
                    }
                }
                z6 = true;
                if (i9 != 0) {
                    if (i64 == 0) {
                        if (i11 == 0) {
                            if (i68 == 0) {
                                if (i67 == 0) {
                                    if (!z6) {
                                        i12 = 0;
                                        i14 = 0;
                                        i13 = 0;
                                        i15 = 0;
                                        z7 = false;
                                    } else {
                                        jArr3 = jArr20;
                                        jArr4 = jArr3;
                                        iArr4 = iArr23;
                                        i16 = i66;
                                        iArr5 = iArr3;
                                        long[] jArr132 = jArr2;
                                        long j152 = j8;
                                        RoundingMode roundingMode3 = RoundingMode.FLOOR;
                                        long w52 = AbstractC1230sp.w(j152, 1000000L, e12.f7861c, roundingMode3);
                                        long j162 = e12.f7861c;
                                        jArr6 = e12.f7864h;
                                        if (jArr6 != null) {
                                        }
                                    }
                                } else {
                                    z7 = z6;
                                    i15 = i67;
                                    i12 = 0;
                                    i14 = 0;
                                    i13 = 0;
                                }
                            } else {
                                z7 = z6;
                                i13 = i68;
                                i15 = i67;
                                i12 = 0;
                                i14 = 0;
                            }
                        } else {
                            z7 = z6;
                            i13 = i68;
                            i14 = i11;
                            i15 = i67;
                            i12 = 0;
                        }
                    } else {
                        z7 = z6;
                        i12 = i64;
                        i13 = i68;
                        i14 = i11;
                        i15 = i67;
                    }
                    i9 = 0;
                } else {
                    z7 = z6;
                    i12 = i64;
                    i13 = i68;
                    i14 = i11;
                    i15 = i67;
                }
                jArr3 = jArr20;
                StringBuilder sb = new StringBuilder("Inconsistent stbl box for track ");
                sb.append(e12.f7859a);
                sb.append(": remainingSynchronizationSamples ");
                sb.append(i9);
                sb.append(", remainingSamplesAtTimestampDelta ");
                sb.append(i12);
                sb.append(", remainingSamplesInChunk ");
                sb.append(i14);
                sb.append(", remainingTimestampDeltaChanges ");
                sb.append(i13);
                sb.append(", remainingSamplesAtTimestampOffset ");
                sb.append(i15);
                if (true == z7) {
                    str = ", ctts invalid";
                } else {
                    str = "";
                }
                sb.append(str);
                AbstractC0821jb.x(sb.toString());
                jArr4 = jArr3;
                iArr4 = iArr23;
                i16 = i66;
                iArr5 = iArr3;
                long[] jArr1322 = jArr2;
                long j1522 = j8;
                RoundingMode roundingMode32 = RoundingMode.FLOOR;
                long w522 = AbstractC1230sp.w(j1522, 1000000L, e12.f7861c, roundingMode32);
                long j1622 = e12.f7861c;
                jArr6 = e12.f7864h;
                if (jArr6 != null) {
                }
            }
        } else {
            i7 = 0;
        }
        i8 = -1;
        b2 = c1243t1.b();
        c0660fo3 = c0660fo2;
        String str22 = a03.f7130m;
        C0660fo c0660fo62 = c0660fo;
        C1243t1 c1243t122 = c1243t1;
        if (b2 != -1) {
        }
        j6 = 0;
        long[] jArr202 = new long[e];
        iArr = new int[e];
        jArr = new long[e];
        iArr2 = new int[e];
        i9 = i7;
        int i632 = i8;
        int i642 = x6;
        int i652 = i6;
        j7 = j6;
        long j242 = j7;
        i10 = 0;
        int i662 = 0;
        i11 = 0;
        int i672 = 0;
        int i682 = x5;
        int i692 = 0;
        while (true) {
            if (i10 >= e) {
            }
            long j252 = j9 + iArr[i10];
            i11 = i18 - 1;
            i10++;
            e = i17;
            jArr = jArr5;
            iArr2 = iArr6;
            a03 = a02;
            j7 = j252;
        }
        int[] iArr232 = iArr;
        j8 = j242 + i692;
        if (c0660fo3 != null) {
        }
        z6 = true;
        if (i9 != 0) {
        }
        jArr3 = jArr202;
        StringBuilder sb2 = new StringBuilder("Inconsistent stbl box for track ");
        sb2.append(e12.f7859a);
        sb2.append(": remainingSynchronizationSamples ");
        sb2.append(i9);
        sb2.append(", remainingSamplesAtTimestampDelta ");
        sb2.append(i12);
        sb2.append(", remainingSamplesInChunk ");
        sb2.append(i14);
        sb2.append(", remainingTimestampDeltaChanges ");
        sb2.append(i13);
        sb2.append(", remainingSamplesAtTimestampOffset ");
        sb2.append(i15);
        if (true == z7) {
        }
        sb2.append(str);
        AbstractC0821jb.x(sb2.toString());
        jArr4 = jArr3;
        iArr4 = iArr232;
        i16 = i662;
        iArr5 = iArr3;
        long[] jArr13222 = jArr2;
        long j15222 = j8;
        RoundingMode roundingMode322 = RoundingMode.FLOOR;
        long w5222 = AbstractC1230sp.w(j15222, 1000000L, e12.f7861c, roundingMode322);
        long j16222 = e12.f7861c;
        jArr6 = e12.f7864h;
        if (jArr6 != null) {
        }
    }

    public static void g(C0660fo c0660fo, int i6, int i7, int i8, int i9, String str, boolean z5, C0995nG c0995nG, C1199s1 c1199s1, int i10) {
        int i11;
        int y5;
        int p5;
        int i12;
        int i13;
        C0995nG c0995nG2;
        String str2;
        boolean z6;
        String str3;
        String str4;
        int i14;
        int i15;
        int i16;
        int i17;
        String str5;
        int i18;
        String str6;
        boolean z7;
        boolean z8;
        String format;
        C0660fo c0660fo2 = c0660fo;
        int i19 = i8;
        c0660fo2.i(i7 + 16);
        if (z5) {
            i11 = c0660fo2.y();
            c0660fo2.j(6);
        } else {
            c0660fo2.j(8);
            i11 = 0;
        }
        char c6 = 0;
        if (i11 != 0 && i11 != 1) {
            if (i11 == 2) {
                c0660fo2.j(16);
                i12 = (int) Math.round(Double.longBitsToDouble(c0660fo2.B()));
                y5 = c0660fo2.x();
                c0660fo2.j(4);
                int x2 = c0660fo2.x();
                int x5 = c0660fo2.x();
                int i20 = x5 & 1;
                int i21 = x5 & 2;
                if (i20 == 0) {
                    if (x2 == 8) {
                        i13 = 3;
                    } else if (x2 == 16) {
                        if (i21 != 0) {
                            i13 = 268435456;
                        } else {
                            i13 = 2;
                        }
                    } else if (x2 == 24) {
                        if (i21 != 0) {
                            i13 = 1342177280;
                        } else {
                            i13 = 21;
                        }
                    } else {
                        if (x2 == 32) {
                            if (i21 != 0) {
                                i13 = 1610612736;
                            } else {
                                i13 = 22;
                            }
                        }
                        i13 = -1;
                    }
                    c0660fo2.j(8);
                    p5 = 0;
                } else {
                    if (x2 == 32) {
                        i13 = 4;
                        c0660fo2.j(8);
                        p5 = 0;
                    }
                    i13 = -1;
                    c0660fo2.j(8);
                    p5 = 0;
                }
            } else {
                return;
            }
        } else {
            y5 = c0660fo2.y();
            c0660fo2.j(6);
            int v5 = c0660fo2.v();
            c0660fo2.i(c0660fo2.f12172b - 4);
            p5 = c0660fo2.p();
            if (i11 == 1) {
                c0660fo2.j(16);
            }
            i12 = v5;
            i13 = -1;
        }
        int i22 = c0660fo2.f12172b;
        int i23 = 1701733217;
        int i24 = i6;
        if (i24 == 1701733217) {
            Pair d6 = d(c0660fo2, i7, i19);
            if (d6 != null) {
                i23 = ((Integer) d6.first).intValue();
                if (c0995nG == null) {
                    c0995nG2 = null;
                } else {
                    c0995nG2 = c0995nG.b(((F1) d6.second).f7949b);
                }
                ((F1[]) c1199s1.f14060c)[i10] = (F1) d6.second;
            } else {
                c0995nG2 = c0995nG;
            }
            c0660fo2.i(i22);
            i24 = i23;
        } else {
            c0995nG2 = c0995nG;
        }
        String str7 = "audio/mhm1";
        String str8 = "audio/ac3";
        if (i24 == 1633889587) {
            str2 = "audio/ac3";
        } else if (i24 == 1700998451) {
            str2 = "audio/eac3";
        } else if (i24 == 1633889588) {
            str2 = "audio/ac4";
        } else if (i24 == 1685353315) {
            str2 = "audio/vnd.dts";
        } else if (i24 != 1685353320 && i24 != 1685353324) {
            if (i24 == 1685353317) {
                str2 = "audio/vnd.dts.hd;profile=lbr";
            } else if (i24 == 1685353336) {
                str2 = "audio/vnd.dts.uhd;profile=p2";
            } else if (i24 == 1935764850) {
                str2 = "audio/3gpp";
            } else if (i24 == 1935767394) {
                str2 = "audio/amr-wb";
            } else {
                if (i24 != 1936684916) {
                    if (i24 == 1953984371) {
                        str2 = "audio/raw";
                        i13 = 268435456;
                    } else if (i24 == 1819304813) {
                        if (i13 != -1) {
                            str2 = "audio/raw";
                        }
                    } else {
                        str2 = (i24 == 778924082 || i24 == 778924083) ? "audio/mpeg" : i24 == 1835557169 ? "audio/mha1" : i24 == 1835560241 ? "audio/mhm1" : i24 == 1634492771 ? "audio/alac" : i24 == 1634492791 ? "audio/g711-alaw" : i24 == 1970037111 ? "audio/g711-mlaw" : i24 == 1332770163 ? "audio/opus" : i24 == 1716281667 ? "audio/flac" : i24 == 1835823201 ? "audio/true-hd" : null;
                    }
                }
                str2 = "audio/raw";
                i13 = 2;
            }
        } else {
            str2 = "audio/vnd.dts.hd";
        }
        int i25 = i13;
        List list = null;
        String str9 = null;
        C1112q1 c1112q1 = null;
        while (i22 - i7 < i19) {
            c0660fo2.i(i22);
            int p6 = c0660fo2.p();
            if (p6 > 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            int i26 = i12;
            GA.c("childAtomSize must be positive", z6);
            int p7 = c0660fo2.p();
            int i27 = y5;
            if (p7 == 1835557187) {
                c0660fo2.i(i22 + 8);
                c0660fo2.j(1);
                int u4 = c0660fo2.u();
                c0660fo2.j(1);
                if (Objects.equals(str2, str7)) {
                    Object[] objArr = new Object[1];
                    objArr[c6] = Integer.valueOf(u4);
                    format = String.format("mhm1.%02X", objArr);
                } else {
                    Object[] objArr2 = new Object[1];
                    objArr2[c6] = Integer.valueOf(u4);
                    format = String.format("mha1.%02X", objArr2);
                }
                int y6 = c0660fo2.y();
                byte[] bArr = new byte[y6];
                str3 = str7;
                c0660fo2.e(bArr, 0, y6);
                if (list == null) {
                    list = AbstractC1191ru.o(bArr);
                } else {
                    list = AbstractC1191ru.p(bArr, (byte[]) list.get(0));
                }
                i12 = i26;
                str4 = str8;
                i14 = p6;
                i15 = i22;
                str9 = format;
                y5 = i27;
            } else {
                str3 = str7;
                if (p7 == 1835557200) {
                    c0660fo2.i(i22 + 8);
                    int u5 = c0660fo2.u();
                    if (u5 > 0) {
                        byte[] bArr2 = new byte[u5];
                        c0660fo2.e(bArr2, 0, u5);
                        if (list == null) {
                            list = AbstractC1191ru.o(bArr2);
                        } else {
                            list = AbstractC1191ru.p((byte[]) list.get(0), bArr2);
                        }
                    }
                    i12 = i26;
                    y5 = i27;
                    str4 = str8;
                    i14 = p6;
                    i15 = i22;
                } else {
                    if (p7 != 1702061171) {
                        if (z5 && p7 == 2002876005) {
                            int i28 = c0660fo2.f12172b;
                            if (i28 >= i22) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            GA.c(null, z7);
                            while (true) {
                                if (i28 - i22 < p6) {
                                    c0660fo2.i(i28);
                                    int p8 = c0660fo2.p();
                                    if (p8 > 0) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    GA.c("childAtomSize must be positive", z8);
                                    int i29 = i28;
                                    if (c0660fo2.p() != 1702061171) {
                                        i28 = i29 + p8;
                                    } else {
                                        i12 = i26;
                                        y5 = i27;
                                        str4 = str8;
                                        i14 = p6;
                                        i15 = i22;
                                        i16 = i29;
                                        break;
                                    }
                                } else {
                                    i12 = i26;
                                    y5 = i27;
                                    str4 = str8;
                                    i14 = p6;
                                    i15 = i22;
                                    i16 = -1;
                                    break;
                                }
                            }
                            i17 = -1;
                        } else {
                            int[] iArr = GA.f8291d;
                            int[] iArr2 = GA.f8289b;
                            if (p7 == 1684103987) {
                                c0660fo2.i(i22 + 8);
                                String num = Integer.toString(i9);
                                C0542d0 c0542d0 = new C0542d0();
                                c0542d0.q(c0660fo2);
                                int i30 = iArr2[c0542d0.f(2)];
                                i14 = p6;
                                c0542d0.t(8);
                                int i31 = iArr[c0542d0.f(3)];
                                if (c0542d0.f(1) != 0) {
                                    i31++;
                                }
                                int i32 = GA.e[c0542d0.f(5)] * 1000;
                                c0542d0.k();
                                c0660fo2.i(c0542d0.c());
                                S s4 = new S();
                                s4.f10043a = num;
                                s4.b(str8);
                                s4.f10065y = i31;
                                s4.f10066z = i30;
                                s4.f10055o = c0995nG2;
                                s4.f10046d = str;
                                s4.g = i32;
                                s4.f10048h = i32;
                                c1199s1.f14061d = new A0(s4);
                                i12 = i26;
                                y5 = i27;
                                str4 = str8;
                                i15 = i22;
                            } else {
                                i14 = p6;
                                if (p7 == 1684366131) {
                                    c0660fo2.i(i22 + 8);
                                    String num2 = Integer.toString(i9);
                                    C0542d0 c0542d02 = new C0542d0();
                                    c0542d02.q(c0660fo2);
                                    int f6 = c0542d02.f(13) * 1000;
                                    c0542d02.t(3);
                                    int i33 = iArr2[c0542d02.f(2)];
                                    str4 = str8;
                                    c0542d02.t(10);
                                    int i34 = iArr[c0542d02.f(3)];
                                    if (c0542d02.f(1) != 0) {
                                        i34++;
                                    }
                                    c0542d02.t(3);
                                    int f7 = c0542d02.f(4);
                                    c0542d02.t(1);
                                    i15 = i22;
                                    if (f7 > 0) {
                                        c0542d02.t(6);
                                        if (c0542d02.f(1) != 0) {
                                            i34 += 2;
                                        }
                                        c0542d02.t(1);
                                    }
                                    if (c0542d02.a() > 7) {
                                        c0542d02.t(7);
                                        if (c0542d02.f(1) != 0) {
                                            str6 = "audio/eac3-joc";
                                            c0542d02.k();
                                            c0660fo2.i(c0542d02.c());
                                            S s5 = new S();
                                            s5.f10043a = num2;
                                            s5.b(str6);
                                            s5.f10065y = i34;
                                            s5.f10066z = i33;
                                            s5.f10055o = c0995nG2;
                                            s5.f10046d = str;
                                            s5.f10048h = f6;
                                            c1199s1.f14061d = new A0(s5);
                                        }
                                    }
                                    str6 = "audio/eac3";
                                    c0542d02.k();
                                    c0660fo2.i(c0542d02.c());
                                    S s52 = new S();
                                    s52.f10043a = num2;
                                    s52.b(str6);
                                    s52.f10065y = i34;
                                    s52.f10066z = i33;
                                    s52.f10055o = c0995nG2;
                                    s52.f10046d = str;
                                    s52.f10048h = f6;
                                    c1199s1.f14061d = new A0(s52);
                                } else {
                                    str4 = str8;
                                    i15 = i22;
                                    if (p7 == 1684103988) {
                                        c0660fo2.i(i15 + 8);
                                        String num3 = Integer.toString(i9);
                                        c0660fo2.j(1);
                                        int u6 = c0660fo2.u() & 32;
                                        S s6 = new S();
                                        s6.f10043a = num3;
                                        s6.b("audio/ac4");
                                        s6.f10065y = 2;
                                        if (1 != (u6 >> 5)) {
                                            i18 = 44100;
                                        } else {
                                            i18 = 48000;
                                        }
                                        s6.f10066z = i18;
                                        s6.f10055o = c0995nG2;
                                        s6.f10046d = str;
                                        c1199s1.f14061d = new A0(s6);
                                    } else if (p7 == 1684892784) {
                                        if (p5 > 0) {
                                            i12 = p5;
                                            y5 = 2;
                                        } else {
                                            throw C1303ua.a(null, "Invalid sample rate for Dolby TrueHD MLP stream: " + p5);
                                        }
                                    } else if (p7 != 1684305011 && p7 != 1969517683) {
                                        if (p7 == 1682927731) {
                                            int i35 = i14 - 8;
                                            byte[] bArr3 = f14400a;
                                            byte[] copyOf = Arrays.copyOf(bArr3, bArr3.length + i35);
                                            c0660fo2.i(i15 + 8);
                                            c0660fo2.e(copyOf, bArr3.length, i35);
                                            list = K.P(copyOf);
                                            i12 = i26;
                                            y5 = i27;
                                        } else {
                                            if (p7 == 1684425825) {
                                                byte[] bArr4 = new byte[i14 - 8];
                                                bArr4[0] = 102;
                                                bArr4[1] = 76;
                                                bArr4[2] = 97;
                                                bArr4[3] = 67;
                                                c0660fo2.i(i15 + 12);
                                                c0660fo2.e(bArr4, 4, i14 - 12);
                                                list = AbstractC1191ru.o(bArr4);
                                            } else if (p7 == 1634492771) {
                                                int i36 = i14 - 12;
                                                byte[] bArr5 = new byte[i36];
                                                c0660fo2.i(i15 + 12);
                                                c0660fo2.e(bArr5, 0, i36);
                                                C0660fo c0660fo3 = new C0660fo(bArr5);
                                                c0660fo3.i(9);
                                                int u7 = c0660fo3.u();
                                                c0660fo3.i(20);
                                                Pair create = Pair.create(Integer.valueOf(c0660fo3.x()), Integer.valueOf(u7));
                                                int intValue = ((Integer) create.first).intValue();
                                                int intValue2 = ((Integer) create.second).intValue();
                                                list = AbstractC1191ru.o(bArr5);
                                                y5 = intValue2;
                                                i12 = intValue;
                                            }
                                            i12 = i26;
                                            y5 = i27;
                                        }
                                    } else {
                                        S s7 = new S();
                                        s7.a(i9);
                                        s7.b(str2);
                                        y5 = i27;
                                        s7.f10065y = y5;
                                        i12 = i26;
                                        s7.f10066z = i12;
                                        s7.f10055o = c0995nG2;
                                        s7.f10046d = str;
                                        c1199s1.f14061d = new A0(s7);
                                    }
                                }
                                i12 = i26;
                                y5 = i27;
                            }
                        }
                    } else {
                        i12 = i26;
                        y5 = i27;
                        str4 = str8;
                        i14 = p6;
                        i15 = i22;
                        i16 = i15;
                        i17 = -1;
                    }
                    if (i16 != i17) {
                        C1112q1 e = e(i16, c0660fo2);
                        str2 = (String) e.f13743m;
                        byte[] bArr6 = (byte[]) e.f13744n;
                        if (bArr6 != null) {
                            if ("audio/vorbis".equals(str2)) {
                                C0660fo c0660fo4 = new C0660fo(bArr6);
                                c0660fo4.j(1);
                                int i37 = 0;
                                while (c0660fo4.n() > 0 && (c0660fo4.f12171a[c0660fo4.f12172b] & 255) == 255) {
                                    c0660fo4.j(1);
                                    i37 += 255;
                                }
                                int u8 = c0660fo4.u() + i37;
                                int i38 = 0;
                                while (c0660fo4.n() > 0 && (c0660fo4.f12171a[c0660fo4.f12172b] & 255) == 255) {
                                    c0660fo4.j(1);
                                    i38 += 255;
                                }
                                int u9 = c0660fo4.u() + i38;
                                byte[] bArr7 = new byte[u8];
                                int i39 = c0660fo4.f12172b;
                                System.arraycopy(bArr6, i39, bArr7, 0, u8);
                                int i40 = i39 + u8 + u9;
                                int length = bArr6.length - i40;
                                byte[] bArr8 = new byte[length];
                                System.arraycopy(bArr6, i40, bArr8, 0, length);
                                list = AbstractC1191ru.p(bArr7, bArr8);
                            } else {
                                if ("audio/mp4a-latm".equals(str2)) {
                                    C1241t g = AbstractC0821jb.g(new C0542d0(bArr6.length, bArr6), false);
                                    i12 = g.f14181b;
                                    y5 = g.f14182c;
                                    str5 = g.f14180a;
                                } else {
                                    str5 = str9;
                                }
                                list = AbstractC1191ru.o(bArr6);
                                c1112q1 = e;
                                str9 = str5;
                            }
                        }
                        c1112q1 = e;
                    }
                }
            }
            i22 = i15 + i14;
            c0660fo2 = c0660fo;
            i19 = i8;
            str7 = str3;
            str8 = str4;
            c6 = 0;
        }
        if (((A0) c1199s1.f14061d) == null && str2 != null) {
            S s8 = new S();
            s8.a(i9);
            s8.b(str2);
            s8.f10049i = str9;
            s8.f10065y = y5;
            s8.f10066z = i12;
            s8.f10037A = i25;
            s8.f10054n = list;
            s8.f10055o = c0995nG2;
            s8.f10046d = str;
            C1112q1 c1112q12 = c1112q1;
            if (c1112q12 != null) {
                s8.g = At.G(c1112q12.f13741k);
                s8.f10048h = At.G(c1112q12.f13742l);
            }
            c1199s1.f14061d = new A0(s8);
        }
    }
}
