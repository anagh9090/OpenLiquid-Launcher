package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.google.android.gms.internal.ads.bA, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0465bA implements InterfaceC0756hw {

    /* renamed from: f, reason: collision with root package name */
    public static final J4.b f11455f = new J4.b(8);
    public static final J4.b g = new J4.b(9);

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f11456a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f11457b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f11458c;

    /* renamed from: d, reason: collision with root package name */
    public final SecretKeySpec f11459d;
    public final int e;

    public C0465bA(int i6, byte[] bArr, byte[] bArr2) {
        if (At.j(1)) {
            if (i6 != 12 && i6 != 16) {
                throw new IllegalArgumentException("IV size should be either 12 or 16 bytes");
            }
            this.e = i6;
            Ct.j(bArr.length);
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            this.f11459d = secretKeySpec;
            Cipher cipher = (Cipher) f11455f.get();
            cipher.init(1, secretKeySpec);
            byte[] b2 = b(cipher.doFinal(new byte[16]));
            this.f11456a = b2;
            this.f11457b = b(b2);
            this.f11458c = bArr2;
            return;
        }
        throw new GeneralSecurityException("Can not use AES-EAX in FIPS-mode.");
    }

    public static byte[] b(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        int i6 = 0;
        while (i6 < 15) {
            byte b2 = bArr[i6];
            int i7 = i6 + 1;
            bArr2[i6] = (byte) (((b2 + b2) ^ ((bArr[i7] & 255) >>> 7)) & 255);
            i6 = i7;
        }
        byte b6 = bArr[15];
        bArr2[15] = (byte) (((bArr[0] >> 7) & 135) ^ (b6 + b6));
        return bArr2;
    }

    public static byte[] e(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        byte[] bArr3 = new byte[length];
        for (int i6 = 0; i6 < length; i6++) {
            bArr3[i6] = (byte) (bArr[i6] ^ bArr2[i6]);
        }
        return bArr3;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0756hw
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = this.f11458c;
        if (bArr3.length == 0) {
            return d(bArr, bArr2);
        }
        if (AbstractC1108py.c(bArr3, bArr)) {
            return d(Arrays.copyOfRange(bArr, bArr3.length, bArr.length), bArr2);
        }
        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
    }

    public final byte[] c(Cipher cipher, int i6, byte[] bArr, int i7, int i8) {
        byte[] copyOf;
        int length;
        byte[] bArr2 = new byte[16];
        bArr2[15] = (byte) i6;
        byte[] bArr3 = this.f11456a;
        if (i8 == 0) {
            return cipher.doFinal(e(bArr2, bArr3));
        }
        byte[] doFinal = cipher.doFinal(bArr2);
        int i9 = 0;
        int i10 = 0;
        while (i8 - i10 > 16) {
            for (int i11 = 0; i11 < 16; i11++) {
                doFinal[i11] = (byte) (bArr[(i7 + i10) + i11] ^ doFinal[i11]);
            }
            doFinal = cipher.doFinal(doFinal);
            i10 += 16;
        }
        byte[] copyOfRange = Arrays.copyOfRange(bArr, i10 + i7, i7 + i8);
        if (copyOfRange.length == 16) {
            copyOf = e(copyOfRange, bArr3);
        } else {
            copyOf = Arrays.copyOf(this.f11457b, 16);
            while (true) {
                length = copyOfRange.length;
                if (i9 >= length) {
                    break;
                }
                copyOf[i9] = (byte) (copyOf[i9] ^ copyOfRange[i9]);
                i9++;
            }
            copyOf[length] = (byte) (copyOf[length] ^ 128);
        }
        return cipher.doFinal(e(doFinal, copyOf));
    }

    public final byte[] d(byte[] bArr, byte[] bArr2) {
        byte[] bArr3;
        int length = bArr.length;
        int i6 = this.e;
        int i7 = (length - i6) - 16;
        if (i7 >= 0) {
            Cipher cipher = (Cipher) f11455f.get();
            SecretKeySpec secretKeySpec = this.f11459d;
            cipher.init(1, secretKeySpec);
            byte[] c6 = c(cipher, 0, bArr, 0, this.e);
            if (bArr2 == null) {
                bArr3 = new byte[0];
            } else {
                bArr3 = bArr2;
            }
            byte[] c7 = c(cipher, 1, bArr3, 0, bArr3.length);
            byte[] c8 = c(cipher, 2, bArr, this.e, i7);
            int i8 = length - 16;
            byte b2 = 0;
            for (int i9 = 0; i9 < 16; i9++) {
                b2 = (byte) (b2 | (((bArr[i8 + i9] ^ c7[i9]) ^ c6[i9]) ^ c8[i9]));
            }
            if (b2 == 0) {
                Cipher cipher2 = (Cipher) g.get();
                cipher2.init(1, secretKeySpec, new IvParameterSpec(c6));
                return cipher2.doFinal(bArr, i6, i7);
            }
            throw new AEADBadTagException("tag mismatch");
        }
        throw new GeneralSecurityException("ciphertext too short");
    }
}
