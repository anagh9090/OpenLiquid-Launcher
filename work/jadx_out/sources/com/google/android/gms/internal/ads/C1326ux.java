package com.google.android.gms.internal.ads;

import java.security.InvalidKeyException;

/* renamed from: com.google.android.gms.internal.ads.ux, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1326ux extends AbstractC1370vx {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f14914c;

    public C1326ux(byte[] bArr, int i6, int i7) {
        this.f14914c = i7;
        if (bArr.length == 32) {
            this.f15084b = AbstractC1194rx.d(bArr);
            this.f15083a = i6;
            return;
        }
        throw new InvalidKeyException("The key length in bytes must be 32.");
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final int g() {
        switch (this.f14914c) {
            case 0:
                return 12;
            default:
                return 24;
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final int[] i(int[] iArr, int i6) {
        switch (this.f14914c) {
            case 0:
                int length = iArr.length;
                if (length == 3) {
                    int[] iArr2 = new int[16];
                    int[] iArr3 = (int[]) this.f15084b;
                    int[] iArr4 = AbstractC1194rx.f14032a;
                    System.arraycopy(iArr4, 0, iArr2, 0, iArr4.length);
                    System.arraycopy(iArr3, 0, iArr2, iArr4.length, 8);
                    iArr2[12] = i6;
                    System.arraycopy(iArr, 0, iArr2, 13, 3);
                    return iArr2;
                }
                throw new IllegalArgumentException(String.format("ChaCha20 uses 96-bit nonces, but got a %d-bit nonce", Integer.valueOf(length * 32)));
            default:
                int length2 = iArr.length;
                if (length2 == 6) {
                    int[] iArr5 = new int[16];
                    int[] c6 = AbstractC1194rx.c((int[]) this.f15084b, iArr);
                    int[] iArr6 = AbstractC1194rx.f14032a;
                    System.arraycopy(iArr6, 0, iArr5, 0, iArr6.length);
                    System.arraycopy(c6, 0, iArr5, iArr6.length, 8);
                    iArr5[12] = i6;
                    iArr5[13] = 0;
                    iArr5[14] = iArr[4];
                    iArr5[15] = iArr[5];
                    return iArr5;
                }
                throw new IllegalArgumentException(String.format("XChaCha20 uses 192-bit nonces, but got a %d-bit nonce", Integer.valueOf(length2 * 32)));
        }
    }
}
