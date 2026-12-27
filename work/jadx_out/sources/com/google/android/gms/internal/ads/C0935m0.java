package com.google.android.gms.internal.ads;

import java.util.Arrays;
import k0.AbstractC1854a;

/* renamed from: com.google.android.gms.internal.ads.m0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0935m0 implements InterfaceC0717h0 {

    /* renamed from: a, reason: collision with root package name */
    public final Iu f13058a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13059b;

    public C0935m0(int i6, Iu iu) {
        this.f13059b = i6;
        this.f13058a = iu;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x0036. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01cb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0186  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0935m0 c(int i6, C0660fo c0660fo) {
        String str;
        InterfaceC0717h0 interfaceC0717h0;
        String str2;
        String str3;
        int i7 = 1;
        int i8 = 4;
        Object[] objArr = new Object[4];
        int i9 = c0660fo.f12173c;
        int i10 = 0;
        int i11 = -2;
        int i12 = 0;
        while (c0660fo.n() > 8) {
            int q5 = c0660fo.q();
            int q6 = c0660fo.f12172b + c0660fo.q();
            c0660fo.h(q6);
            if (q5 == 1414744396) {
                interfaceC0717h0 = c(c0660fo.q(), c0660fo);
            } else {
                C0847k0 c0847k0 = null;
                switch (q5) {
                    case 1718776947:
                        if (i11 == 2) {
                            c0660fo.j(i8);
                            int q7 = c0660fo.q();
                            int q8 = c0660fo.q();
                            c0660fo.j(i8);
                            int q9 = c0660fo.q();
                            switch (q9) {
                                case 808802372:
                                case 877677894:
                                case 1145656883:
                                case 1145656920:
                                case 1482049860:
                                case 1684633208:
                                case 2021026148:
                                    str3 = "video/mp4v-es";
                                    break;
                                case 826496577:
                                case 828601953:
                                case 875967048:
                                    str3 = "video/avc";
                                    break;
                                case 842289229:
                                    str3 = "video/mp42";
                                    break;
                                case 859066445:
                                    str3 = "video/mp43";
                                    break;
                                case 1196444237:
                                case 1735420525:
                                    str3 = "video/mjpeg";
                                    break;
                                default:
                                    str3 = null;
                                    break;
                            }
                            if (str3 == null) {
                                AbstractC1854a.t("Ignoring track with unsupported compression ", q9);
                            } else {
                                S s4 = new S();
                                s4.f10057q = q7;
                                s4.f10058r = q8;
                                s4.b(str3);
                                interfaceC0717h0 = new C0979n0(new A0(s4));
                                break;
                            }
                        } else if (i11 == i7) {
                            int s5 = c0660fo.s();
                            if (s5 == i7) {
                                str2 = "audio/raw";
                            } else if (s5 != 85) {
                                if (s5 == 255) {
                                    str2 = "audio/mp4a-latm";
                                } else if (s5 != 8192) {
                                    if (s5 != 8193) {
                                        str2 = null;
                                    } else {
                                        str2 = "audio/vnd.dts";
                                    }
                                } else {
                                    str2 = "audio/ac3";
                                }
                            } else {
                                str2 = "audio/mpeg";
                            }
                            if (str2 == null) {
                                AbstractC1854a.t("Ignoring track with unsupported format tag ", s5);
                            } else {
                                int s6 = c0660fo.s();
                                int q10 = c0660fo.q();
                                c0660fo.j(6);
                                int r5 = AbstractC1230sp.r(c0660fo.y());
                                int s7 = c0660fo.s();
                                byte[] bArr = new byte[s7];
                                c0660fo.e(bArr, i10, s7);
                                S s8 = new S();
                                s8.b(str2);
                                s8.f10065y = s6;
                                s8.f10066z = q10;
                                if ("audio/raw".equals(str2) && r5 != 0) {
                                    s8.f10037A = r5;
                                }
                                if ("audio/mp4a-latm".equals(str2) && s7 > 0) {
                                    s8.f10054n = AbstractC1191ru.o(bArr);
                                }
                                interfaceC0717h0 = new C0979n0(new A0(s8));
                                break;
                            }
                        } else {
                            int i13 = AbstractC1230sp.f14158a;
                            switch (i11) {
                                case -2:
                                    str = "none";
                                    break;
                                case -1:
                                    str = "unknown";
                                    break;
                                case 0:
                                    str = "default";
                                    break;
                                case 1:
                                    str = "audio";
                                    break;
                                case 2:
                                    str = "video";
                                    break;
                                case 3:
                                    str = "text";
                                    break;
                                case 4:
                                    str = "image";
                                    break;
                                case 5:
                                    str = "metadata";
                                    break;
                                default:
                                    str = "camera motion";
                                    break;
                            }
                            AbstractC0821jb.x("Ignoring strf box for unsupported track type: ".concat(str));
                            interfaceC0717h0 = null;
                            break;
                        }
                        interfaceC0717h0 = c0847k0;
                        break;
                    case 1751742049:
                        int q11 = c0660fo.q();
                        c0660fo.j(8);
                        int q12 = c0660fo.q();
                        int q13 = c0660fo.q();
                        c0660fo.j(i8);
                        c0660fo.q();
                        c0660fo.j(12);
                        interfaceC0717h0 = new C0803j0(q11, q12, q13);
                        break;
                    case 1752331379:
                        int q14 = c0660fo.q();
                        c0660fo.j(12);
                        c0660fo.q();
                        int q15 = c0660fo.q();
                        int q16 = c0660fo.q();
                        c0660fo.j(i8);
                        int q17 = c0660fo.q();
                        int q18 = c0660fo.q();
                        c0660fo.j(8);
                        c0847k0 = new C0847k0(q14, q15, q16, q17, q18);
                        interfaceC0717h0 = c0847k0;
                        break;
                    case 1852994675:
                        interfaceC0717h0 = new C1023o0(c0660fo.a(c0660fo.n(), AbstractC1498yt.f15670c));
                        break;
                    default:
                        interfaceC0717h0 = c0847k0;
                        break;
                }
                if (interfaceC0717h0 != null) {
                    if (interfaceC0717h0.b() == 1752331379) {
                        int i14 = ((C0847k0) interfaceC0717h0).f12735a;
                        if (i14 != 1935960438) {
                            if (i14 != 1935963489) {
                                if (i14 != 1937012852) {
                                    AbstractC0821jb.x("Found unsupported streamType fourCC: ".concat(String.valueOf(Integer.toHexString(i14))));
                                    i11 = -1;
                                } else {
                                    i11 = 3;
                                }
                            } else {
                                i11 = 1;
                            }
                        } else {
                            i11 = 2;
                        }
                    }
                    int i15 = i12 + 1;
                    int length = objArr.length;
                    if (length < i15) {
                        objArr = Arrays.copyOf(objArr, AbstractC0928lu.d(length, i15));
                    }
                    objArr[i12] = interfaceC0717h0;
                    i12 = i15;
                }
                c0660fo.i(q6);
                c0660fo.h(i9);
                i7 = 1;
                i8 = 4;
                i10 = 0;
            }
            if (interfaceC0717h0 != null) {
            }
            c0660fo.i(q6);
            c0660fo.h(i9);
            i7 = 1;
            i8 = 4;
            i10 = 0;
        }
        return new C0935m0(i6, AbstractC1191ru.l(i12, objArr));
    }

    public final InterfaceC0717h0 a(Class cls) {
        Iu iu = this.f13058a;
        int i6 = iu.f8797n;
        int i7 = 0;
        while (i7 < i6) {
            InterfaceC0717h0 interfaceC0717h0 = (InterfaceC0717h0) iu.get(i7);
            i7++;
            if (interfaceC0717h0.getClass() == cls) {
                return interfaceC0717h0;
            }
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0717h0
    public final int b() {
        return this.f13059b;
    }
}
