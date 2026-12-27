package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.google.android.gms.internal.ads.hA, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0727hA implements Iy {

    /* renamed from: n, reason: collision with root package name */
    public static final J4.b f12350n = new J4.b(10);

    /* renamed from: k, reason: collision with root package name */
    public final SecretKeySpec f12351k;

    /* renamed from: l, reason: collision with root package name */
    public final byte[] f12352l;

    /* renamed from: m, reason: collision with root package name */
    public final byte[] f12353m;

    public C0727hA(byte[] bArr) {
        Ct.j(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.f12351k = secretKeySpec;
        if (At.j(1)) {
            Cipher cipher = (Cipher) f12350n.get();
            cipher.init(1, secretKeySpec);
            byte[] n2 = At.n(cipher.doFinal(new byte[16]));
            this.f12352l = n2;
            this.f12353m = At.n(n2);
            return;
        }
        throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
    }

    @Override // com.google.android.gms.internal.ads.Iy
    public final byte[] b(int i6, byte[] bArr) {
        byte[] O5;
        if (i6 <= 16) {
            SecretKeySpec secretKeySpec = this.f12351k;
            if (At.j(1)) {
                Cipher cipher = (Cipher) f12350n.get();
                cipher.init(1, secretKeySpec);
                int length = bArr.length;
                int max = Math.max(1, (int) Math.ceil(length / 16.0d));
                int i7 = max - 1;
                int i8 = i7 * 16;
                if (max * 16 == length) {
                    O5 = Ct.O(bArr, i8, this.f12352l, 0, 16);
                } else {
                    byte[] copyOfRange = Arrays.copyOfRange(bArr, i8, length);
                    int length2 = copyOfRange.length;
                    if (length2 < 16) {
                        byte[] copyOf = Arrays.copyOf(copyOfRange, 16);
                        copyOf[length2] = Byte.MIN_VALUE;
                        int length3 = copyOf.length;
                        byte[] bArr2 = this.f12353m;
                        if (length3 == bArr2.length) {
                            O5 = Ct.O(copyOf, 0, bArr2, 0, length3);
                        } else {
                            throw new IllegalArgumentException("The lengths of x and y should match.");
                        }
                    } else {
                        throw new IllegalArgumentException("x must be smaller than a block.");
                    }
                }
                byte[] bArr3 = new byte[16];
                for (int i9 = 0; i9 < i7; i9++) {
                    bArr3 = cipher.doFinal(Ct.O(bArr3, 0, bArr, i9 * 16, 16));
                }
                int length4 = O5.length;
                if (length4 == bArr3.length) {
                    return Arrays.copyOf(cipher.doFinal(Ct.O(O5, 0, bArr3, 0, length4)), i6);
                }
                throw new IllegalArgumentException("The lengths of x and y should match.");
            }
            throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
        }
        throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
    }
}
