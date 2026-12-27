package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.google.android.gms.internal.ads.px, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1107px implements InterfaceC0756hw {

    /* renamed from: c, reason: collision with root package name */
    public static final byte[] f13720c = At.m("808182838485868788898a8b8c8d8e8f909192939495969798999a9b9c9d9e9f");

    /* renamed from: d, reason: collision with root package name */
    public static final byte[] f13721d = At.m("070000004041424344454647");
    public static final byte[] e = At.m("a0784d7a4716f3feb4f64e7f4b39bf04");

    /* renamed from: f, reason: collision with root package name */
    public static final J4.b f13722f = new J4.b(3);

    /* renamed from: a, reason: collision with root package name */
    public final SecretKeySpec f13723a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f13724b;

    public C1107px(byte[] bArr, byte[] bArr2) {
        if (At.j(1)) {
            if (f13722f.get() != null) {
                if (bArr.length == 32) {
                    this.f13723a = new SecretKeySpec(bArr, "ChaCha20");
                    this.f13724b = bArr2;
                    return;
                }
                throw new InvalidKeyException("The key length in bytes must be 32.");
            }
            throw new GeneralSecurityException("JCE does not support algorithm: ChaCha20-Poly1305");
        }
        throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
    }

    public static boolean b(Cipher cipher) {
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(f13721d);
            byte[] bArr = f13720c;
            cipher.init(2, new SecretKeySpec(bArr, "ChaCha20"), ivParameterSpec);
            byte[] bArr2 = e;
            if (cipher.doFinal(bArr2).length == 0) {
                cipher.init(2, new SecretKeySpec(bArr, "ChaCha20"), ivParameterSpec);
                if (cipher.doFinal(bArr2).length == 0) {
                    return true;
                }
                return false;
            }
            return false;
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0756hw
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        if (bArr != null) {
            int length = bArr.length;
            byte[] bArr3 = this.f13724b;
            if (length >= bArr3.length + 28) {
                if (AbstractC1108py.c(bArr3, bArr)) {
                    byte[] bArr4 = new byte[12];
                    System.arraycopy(bArr, bArr3.length, bArr4, 0, 12);
                    IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr4);
                    Cipher cipher = (Cipher) f13722f.get();
                    cipher.init(2, this.f13723a, ivParameterSpec);
                    if (bArr2 != null && bArr2.length != 0) {
                        cipher.updateAAD(bArr2);
                    }
                    return cipher.doFinal(bArr, bArr3.length + 12, (length - r8) - 12);
                }
                throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
            }
            throw new GeneralSecurityException("ciphertext too short");
        }
        throw new NullPointerException("ciphertext is null");
    }
}
