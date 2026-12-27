package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;

/* renamed from: com.google.android.gms.internal.ads.cA, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0508cA implements InterfaceC0756hw {

    /* renamed from: a, reason: collision with root package name */
    public final C0421aA f11608a;

    /* renamed from: b, reason: collision with root package name */
    public final C0813jA f11609b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11610c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f11611d;

    public C0508cA(C0421aA c0421aA, C0813jA c0813jA, int i6, byte[] bArr) {
        this.f11608a = c0421aA;
        this.f11609b = c0813jA;
        this.f11610c = i6;
        this.f11611d = bArr;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0756hw
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        byte[] E5;
        byte[] bArr3 = this.f11611d;
        int length = bArr3.length;
        int length2 = bArr.length;
        int i6 = this.f11610c;
        if (length2 >= length + i6) {
            if (AbstractC1108py.c(bArr3, bArr)) {
                int i7 = length2 - i6;
                byte[] copyOfRange = Arrays.copyOfRange(bArr, bArr3.length, i7);
                byte[] copyOfRange2 = Arrays.copyOfRange(bArr, i7, length2);
                if (bArr2 == null) {
                    bArr2 = new byte[0];
                }
                byte[] E6 = Ct.E(bArr2, copyOfRange, Arrays.copyOf(ByteBuffer.allocate(8).putLong(bArr2.length * 8).array(), 8));
                C0813jA c0813jA = this.f11609b;
                byte[] bArr4 = c0813jA.f12611d;
                int length3 = bArr4.length;
                int i8 = c0813jA.f12609b;
                Iy iy = c0813jA.f12608a;
                byte[] bArr5 = c0813jA.f12610c;
                if (length3 > 0) {
                    E5 = Ct.E(bArr5, iy.b(i8, Ct.E(E6, bArr4)));
                } else {
                    E5 = Ct.E(bArr5, iy.b(i8, E6));
                }
                if (MessageDigest.isEqual(E5, copyOfRange2)) {
                    C0421aA c0421aA = this.f11608a;
                    int length4 = copyOfRange.length;
                    int i9 = c0421aA.f11303b;
                    if (length4 >= i9) {
                        byte[] bArr6 = new byte[i9];
                        System.arraycopy(copyOfRange, 0, bArr6, 0, i9);
                        int i10 = c0421aA.f11303b;
                        int i11 = length4 - i10;
                        byte[] bArr7 = new byte[i11];
                        Cipher cipher = (Cipher) C0421aA.f11301d.get();
                        byte[] bArr8 = new byte[c0421aA.f11304c];
                        System.arraycopy(bArr6, 0, bArr8, 0, i9);
                        cipher.init(2, c0421aA.f11302a, new IvParameterSpec(bArr8));
                        if (cipher.doFinal(copyOfRange, i10, i11, bArr7, 0) == i11) {
                            return bArr7;
                        }
                        throw new GeneralSecurityException("stored output's length does not match input's length");
                    }
                    throw new GeneralSecurityException("ciphertext too short");
                }
                throw new GeneralSecurityException("invalid MAC");
            }
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        throw new GeneralSecurityException("Decryption failed (ciphertext too short).");
    }
}
