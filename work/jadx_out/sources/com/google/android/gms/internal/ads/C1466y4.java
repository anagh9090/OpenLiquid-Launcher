package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.y4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1466y4 implements Vs {

    /* renamed from: k, reason: collision with root package name */
    public final byte[] f15508k;

    public C1466y4(int i6, byte[] bArr) {
        switch (i6) {
            case 1:
                this.f15508k = bArr;
                return;
            default:
                this.f15508k = new byte[256];
                for (int i7 = 0; i7 < 256; i7++) {
                    this.f15508k[i7] = (byte) i7;
                }
                int i8 = 0;
                for (int i9 = 0; i9 < 256; i9++) {
                    byte[] bArr2 = this.f15508k;
                    byte b2 = bArr2[i9];
                    i8 = (i8 + b2 + bArr[i9 % bArr.length]) & 255;
                    bArr2[i9] = bArr2[i8];
                    bArr2[i8] = b2;
                }
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.Vs
    /* renamed from: b */
    public InterfaceC0447at mo2b() {
        return new C0708gs(this.f15508k);
    }
}
