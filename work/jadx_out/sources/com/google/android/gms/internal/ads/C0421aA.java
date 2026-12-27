package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.google.android.gms.internal.ads.aA, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0421aA {

    /* renamed from: d, reason: collision with root package name */
    public static final J4.b f11301d = new J4.b(7);

    /* renamed from: a, reason: collision with root package name */
    public final SecretKeySpec f11302a;

    /* renamed from: b, reason: collision with root package name */
    public final int f11303b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11304c;

    public C0421aA(int i6, byte[] bArr) {
        if (At.j(2)) {
            Ct.j(bArr.length);
            this.f11302a = new SecretKeySpec(bArr, "AES");
            int blockSize = ((Cipher) f11301d.get()).getBlockSize();
            this.f11304c = blockSize;
            if (i6 <= blockSize) {
                this.f11303b = i6;
                return;
            }
            throw new GeneralSecurityException("invalid IV size");
        }
        throw new GeneralSecurityException("Can not use AES-CTR in FIPS-mode, as BoringCrypto module is not available.");
    }
}
