package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.google.android.gms.internal.ads.zx, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1546zx implements InterfaceC0756hw {

    /* renamed from: c, reason: collision with root package name */
    public static final byte[] f16003c = At.m("7a806c");

    /* renamed from: d, reason: collision with root package name */
    public static final byte[] f16004d = At.m("46bb91c3c5");
    public static final byte[] e = At.m("36864200e0eaf5284d884a0e77d31646");

    /* renamed from: f, reason: collision with root package name */
    public static final byte[] f16005f = At.m("bae8e37fc83441b16034566b");
    public static final byte[] g = At.m("af60eb711bd85bc1e4d3e0a462e074eea428a8");

    /* renamed from: h, reason: collision with root package name */
    public static final J4.b f16006h = new J4.b(5);

    /* renamed from: a, reason: collision with root package name */
    public final SecretKeySpec f16007a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f16008b;

    public C1546zx(byte[] bArr, byte[] bArr2) {
        this.f16008b = bArr2;
        Ct.j(bArr.length);
        this.f16007a = new SecretKeySpec(bArr, "AES");
    }

    public static boolean b(Cipher cipher) {
        try {
            byte[] bArr = f16005f;
            cipher.init(2, new SecretKeySpec(e, "AES"), new GCMParameterSpec(128, bArr, 0, bArr.length));
            cipher.updateAAD(f16004d);
            byte[] bArr2 = g;
            return MessageDigest.isEqual(cipher.doFinal(bArr2, 0, bArr2.length), f16003c);
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0756hw
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = this.f16008b;
        if (bArr3.length == 0) {
            return c(bArr, bArr2);
        }
        if (AbstractC1108py.c(bArr3, bArr)) {
            return c(Arrays.copyOfRange(bArr, bArr3.length, bArr.length), bArr2);
        }
        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
    }

    public final byte[] c(byte[] bArr, byte[] bArr2) {
        Cipher cipher = (Cipher) f16006h.get();
        if (cipher != null) {
            int length = bArr.length;
            if (length >= 28) {
                cipher.init(2, this.f16007a, new GCMParameterSpec(128, bArr, 0, 12));
                if (bArr2 != null && bArr2.length != 0) {
                    cipher.updateAAD(bArr2);
                }
                return cipher.doFinal(bArr, 12, length - 12);
            }
            throw new GeneralSecurityException("ciphertext too short");
        }
        throw new GeneralSecurityException("AES GCM SIV cipher is not available or is invalid.");
    }
}
