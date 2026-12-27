package com.google.android.gms.internal.ads;

import java.util.ArrayList;

/* renamed from: com.google.android.gms.internal.ads.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1285u {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f14377a;

    /* renamed from: b, reason: collision with root package name */
    public final int f14378b;

    /* renamed from: c, reason: collision with root package name */
    public final int f14379c;

    /* renamed from: d, reason: collision with root package name */
    public final int f14380d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final int f14381f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public final int f14382h;

    /* renamed from: i, reason: collision with root package name */
    public final int f14383i;

    /* renamed from: j, reason: collision with root package name */
    public final float f14384j;

    /* renamed from: k, reason: collision with root package name */
    public final String f14385k;

    public C1285u(ArrayList arrayList, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, float f6, String str) {
        this.f14377a = arrayList;
        this.f14378b = i6;
        this.f14379c = i7;
        this.f14380d = i8;
        this.e = i9;
        this.f14381f = i10;
        this.g = i11;
        this.f14382h = i12;
        this.f14383i = i13;
        this.f14384j = f6;
        this.f14385k = str;
    }

    public static C1285u a(C0660fo c0660fo) {
        byte[] bArr;
        String str;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        float f6;
        try {
            c0660fo.j(4);
            int u4 = c0660fo.u() & 3;
            int i13 = u4 + 1;
            if (i13 != 3) {
                ArrayList arrayList = new ArrayList();
                int u5 = c0660fo.u() & 31;
                int i14 = 0;
                while (true) {
                    bArr = AbstractC0821jb.f12667t;
                    if (i14 >= u5) {
                        break;
                    }
                    int y5 = c0660fo.y();
                    int i15 = c0660fo.f12172b;
                    c0660fo.j(y5);
                    byte[] bArr2 = c0660fo.f12171a;
                    byte[] bArr3 = new byte[y5 + 4];
                    System.arraycopy(bArr, 0, bArr3, 0, 4);
                    System.arraycopy(bArr2, i15, bArr3, 4, y5);
                    arrayList.add(bArr3);
                    i14++;
                }
                int u6 = c0660fo.u();
                for (int i16 = 0; i16 < u6; i16++) {
                    int y6 = c0660fo.y();
                    int i17 = c0660fo.f12172b;
                    c0660fo.j(y6);
                    byte[] bArr4 = c0660fo.f12171a;
                    byte[] bArr5 = new byte[y6 + 4];
                    System.arraycopy(bArr, 0, bArr5, 0, 4);
                    System.arraycopy(bArr4, i17, bArr5, 4, y6);
                    arrayList.add(bArr5);
                }
                if (u5 > 0) {
                    Oq u7 = AbstractC0821jb.u((byte[]) arrayList.get(0), u4 + 2, ((byte[]) arrayList.get(0)).length);
                    int i18 = u7.e;
                    int i19 = u7.f9653f;
                    int i20 = u7.f9654h + 8;
                    int i21 = u7.f9655i + 8;
                    int i22 = u7.f9656j;
                    int i23 = u7.f9657k;
                    int i24 = u7.f9658l;
                    float f7 = u7.g;
                    str = String.format("avc1.%02X%02X%02X", Integer.valueOf(u7.f9649a), Integer.valueOf(u7.f9650b), Integer.valueOf(u7.f9651c));
                    i10 = i22;
                    i11 = i23;
                    i12 = i24;
                    f6 = f7;
                    i6 = i18;
                    i7 = i19;
                    i8 = i20;
                    i9 = i21;
                } else {
                    str = null;
                    i6 = -1;
                    i7 = -1;
                    i8 = -1;
                    i9 = -1;
                    i10 = -1;
                    i11 = -1;
                    i12 = -1;
                    f6 = 1.0f;
                }
                return new C1285u(arrayList, i13, i6, i7, i8, i9, i10, i11, i12, f6, str);
            }
            throw new IllegalStateException();
        } catch (ArrayIndexOutOfBoundsException e) {
            throw C1303ua.a(e, "Error parsing AVC config");
        }
    }
}
