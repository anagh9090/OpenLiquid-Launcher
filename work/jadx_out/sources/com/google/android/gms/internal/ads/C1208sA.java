package com.google.android.gms.internal.ads;

import java.nio.charset.Charset;

/* renamed from: com.google.android.gms.internal.ads.sA, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1208sA extends AbstractC1296uA {

    /* renamed from: m, reason: collision with root package name */
    public final byte[] f14074m;

    public C1208sA(byte[] bArr) {
        bArr.getClass();
        this.f14074m = bArr;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1296uA
    public byte d(int i6) {
        return this.f14074m[i6];
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1296uA
    public byte e(int i6) {
        return this.f14074m[i6];
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1296uA
    public final boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof AbstractC1296uA) && h() == ((AbstractC1296uA) obj).h()) {
                if (h() == 0) {
                    return true;
                }
                if (obj instanceof C1208sA) {
                    C1208sA c1208sA = (C1208sA) obj;
                    int i6 = this.f14711k;
                    int i7 = c1208sA.f14711k;
                    if (i6 == 0 || i7 == 0 || i6 == i7) {
                        return v(c1208sA, 0, h());
                    }
                } else {
                    return obj.equals(this);
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1296uA
    public int h() {
        return this.f14074m.length;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1296uA
    public void i(int i6, int i7, int i8, byte[] bArr) {
        System.arraycopy(this.f14074m, i6, bArr, i7, i8);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1296uA
    public final int j() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1296uA
    public final boolean k() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1296uA
    public final int l(int i6, int i7, int i8) {
        int u4 = u() + i7;
        Charset charset = RA.f9955a;
        for (int i9 = u4; i9 < u4 + i8; i9++) {
            i6 = (i6 * 31) + this.f14074m[i9];
        }
        return i6;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1296uA
    public final AbstractC1296uA m(int i6, int i7) {
        int p5 = AbstractC1296uA.p(i6, i7, h());
        if (p5 == 0) {
            return AbstractC1296uA.f14710l;
        }
        return new C1164rA(this.f14074m, u() + i6, p5);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1296uA
    public final AbstractC1370vx n() {
        return AbstractC1370vx.e(this.f14074m, u(), h());
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1296uA
    public final void o(AA aa) {
        aa.s(this.f14074m, u(), h());
    }

    public int u() {
        return 0;
    }

    public final boolean v(C1208sA c1208sA, int i6, int i7) {
        if (i7 <= c1208sA.h()) {
            if (i6 + i7 <= c1208sA.h()) {
                int u4 = u() + i7;
                int u5 = u();
                int u6 = c1208sA.u() + i6;
                while (u5 < u4) {
                    if (this.f14074m[u5] != c1208sA.f14074m[u6]) {
                        return false;
                    }
                    u5++;
                    u6++;
                }
                return true;
            }
            int h6 = c1208sA.h();
            StringBuilder r5 = Up.r("Ran off end of other: ", i6, ", ", i7, ", ");
            r5.append(h6);
            throw new IllegalArgumentException(r5.toString());
        }
        throw new IllegalArgumentException("Length too large: " + i7 + h());
    }
}
