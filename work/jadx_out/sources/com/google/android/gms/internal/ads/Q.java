package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class Q {

    /* renamed from: a, reason: collision with root package name */
    public final List f9801a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9802b;

    /* renamed from: c, reason: collision with root package name */
    public final int f9803c;

    /* renamed from: d, reason: collision with root package name */
    public final int f9804d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final int f9805f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public final float f9806h;

    /* renamed from: i, reason: collision with root package name */
    public final String f9807i;

    public Q(List list, int i6, int i7, int i8, int i9, int i10, int i11, float f6, String str) {
        this.f9801a = list;
        this.f9802b = i6;
        this.f9803c = i7;
        this.f9804d = i8;
        this.e = i9;
        this.f9805f = i10;
        this.g = i11;
        this.f9806h = f6;
        this.f9807i = str;
    }

    public static Q a(C0660fo c0660fo) {
        List singletonList;
        int i6;
        try {
            c0660fo.j(21);
            int u4 = c0660fo.u() & 3;
            int u5 = c0660fo.u();
            int i7 = c0660fo.f12172b;
            int i8 = 0;
            int i9 = 0;
            for (int i10 = 0; i10 < u5; i10++) {
                c0660fo.j(1);
                int y5 = c0660fo.y();
                for (int i11 = 0; i11 < y5; i11++) {
                    int y6 = c0660fo.y();
                    i9 += y6 + 4;
                    c0660fo.j(y6);
                }
            }
            c0660fo.i(i7);
            byte[] bArr = new byte[i9];
            String str = null;
            int i12 = 0;
            int i13 = 0;
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            int i17 = -1;
            int i18 = -1;
            float f6 = 1.0f;
            while (i12 < u5) {
                int u6 = c0660fo.u() & 63;
                int y7 = c0660fo.y();
                int i19 = 0;
                while (i19 < y7) {
                    int y8 = c0660fo.y();
                    int i20 = u4;
                    System.arraycopy(AbstractC0821jb.f12643I, i8, bArr, i13, 4);
                    int i21 = i13 + 4;
                    System.arraycopy(c0660fo.f12171a, c0660fo.f12172b, bArr, i21, y8);
                    int i22 = i21 + y8;
                    if (u6 == 33 && i19 == 0) {
                        C1319uq o5 = AbstractC0821jb.o(bArr, i13 + 6, i22);
                        i14 = o5.e + 8;
                        i15 = o5.f14897f + 8;
                        i16 = o5.f14902l;
                        int i23 = o5.f14903m;
                        int i24 = o5.f14904n;
                        float f7 = o5.f14901k;
                        i6 = i22;
                        str = AbstractC0821jb.h(o5.f14893a, o5.f14894b, o5.f14895c, o5.f14896d, o5.g, o5.f14898h);
                        i17 = i23;
                        i18 = i24;
                        f6 = f7;
                        i19 = 0;
                    } else {
                        i6 = i22;
                    }
                    c0660fo.j(y8);
                    i19++;
                    u4 = i20;
                    i13 = i6;
                    i8 = 0;
                }
                i12++;
                i8 = 0;
            }
            int i25 = u4;
            if (i9 == 0) {
                singletonList = Collections.EMPTY_LIST;
            } else {
                singletonList = Collections.singletonList(bArr);
            }
            return new Q(singletonList, i25 + 1, i14, i15, i16, i17, i18, f6, str);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw C1303ua.a(e, "Error parsing HEVC config");
        }
    }
}
