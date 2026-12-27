package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.c3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0501c3 {

    /* renamed from: a, reason: collision with root package name */
    public final C1055op f11597a;

    /* renamed from: b, reason: collision with root package name */
    public final C0660fo f11598b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f11599c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f11600d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public long f11601f;
    public long g;

    /* renamed from: h, reason: collision with root package name */
    public long f11602h;

    public C0501c3(int i6) {
        switch (i6) {
            case 1:
                this.f11597a = new C1055op();
                this.f11601f = -9223372036854775807L;
                this.g = -9223372036854775807L;
                this.f11602h = -9223372036854775807L;
                this.f11598b = new C0660fo();
                return;
            default:
                this.f11597a = new C1055op();
                this.f11601f = -9223372036854775807L;
                this.g = -9223372036854775807L;
                this.f11602h = -9223372036854775807L;
                this.f11598b = new C0660fo();
                return;
        }
    }

    public static long a(C0660fo c0660fo) {
        int i6 = c0660fo.f12172b;
        if (c0660fo.n() >= 9) {
            byte[] bArr = new byte[9];
            c0660fo.e(bArr, 0, 9);
            c0660fo.i(i6);
            byte b2 = bArr[0];
            if ((b2 & 196) == 68) {
                byte b6 = bArr[2];
                if ((b6 & 4) == 4) {
                    byte b7 = bArr[4];
                    if ((b7 & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3) {
                        long j6 = b2;
                        long j7 = b6;
                        long j8 = (248 & j7) >> 3;
                        long j9 = (bArr[1] & 255) << 20;
                        long j10 = (j7 & 3) << 13;
                        return j10 | j9 | ((j6 & 3) << 28) | (((j6 & 56) >> 3) << 30) | (j8 << 15) | ((bArr[3] & 255) << 5) | ((b7 & 248) >> 3);
                    }
                    return -9223372036854775807L;
                }
                return -9223372036854775807L;
            }
            return -9223372036854775807L;
        }
        return -9223372036854775807L;
    }

    public static final int c(int i6, byte[] bArr) {
        return (bArr[i6 + 3] & 255) | ((bArr[i6] & 255) << 24) | ((bArr[i6 + 1] & 255) << 16) | ((bArr[i6 + 2] & 255) << 8);
    }

    public void b(B b2) {
        byte[] bArr = AbstractC1230sp.f14162f;
        int length = bArr.length;
        this.f11598b.g(0, bArr);
        this.f11599c = true;
        b2.f7259p = 0;
    }
}
