package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.Arrays;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.google.android.gms.internal.ads.xx, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1458xx implements InterfaceC0756hw {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15467a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f15468b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f15469c;

    public C1458xx(int i6, byte[] bArr, byte[] bArr2) {
        this.f15467a = i6;
        switch (i6) {
            case 3:
                this.f15469c = new C1414wx(0, bArr);
                this.f15468b = bArr2;
                return;
            case 4:
                this.f15469c = new C1414wx(1, bArr);
                this.f15468b = bArr2;
                return;
            default:
                if (At.j(1)) {
                    if (((Cipher) C1107px.f13722f.get()) != null) {
                        if (bArr.length != 32) {
                            throw new InvalidKeyException("The key length in bytes must be 32.");
                        }
                        this.f15468b = bArr;
                        this.f15469c = bArr2;
                        return;
                    }
                    throw new GeneralSecurityException("JCE does not support algorithm: ChaCha20-Poly1305");
                }
                throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0756hw
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        Object obj = this.f15469c;
        byte[] bArr3 = this.f15468b;
        switch (this.f15467a) {
            case 0:
                InterfaceC0756hw interfaceC0756hw = (InterfaceC0756hw) obj;
                if (bArr3.length == 0) {
                    return interfaceC0756hw.a(bArr, bArr2);
                }
                if (AbstractC1108py.c(bArr3, bArr)) {
                    return interfaceC0756hw.a(Arrays.copyOfRange(bArr, 5, bArr.length), bArr2);
                }
                throw new GeneralSecurityException("wrong prefix");
            case 1:
                if (bArr != null) {
                    byte[] bArr4 = (byte[]) obj;
                    if (bArr.length >= bArr4.length + 40) {
                        if (AbstractC1108py.c(bArr4, bArr)) {
                            byte[] bArr5 = new byte[24];
                            System.arraycopy(bArr, bArr4.length, bArr5, 0, 24);
                            int[] c6 = AbstractC1194rx.c(AbstractC1194rx.d(bArr3), AbstractC1194rx.d(bArr5));
                            ByteBuffer order = ByteBuffer.allocate(c6.length * 4).order(ByteOrder.LITTLE_ENDIAN);
                            order.asIntBuffer().put(c6);
                            SecretKeySpec secretKeySpec = new SecretKeySpec(order.array(), "ChaCha20");
                            byte[] bArr6 = new byte[12];
                            System.arraycopy(bArr5, 16, bArr6, 4, 8);
                            IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr6);
                            Cipher cipher = (Cipher) C1107px.f13722f.get();
                            cipher.init(2, secretKeySpec, ivParameterSpec);
                            if (bArr2 != null && bArr2.length != 0) {
                                cipher.updateAAD(bArr2);
                            }
                            return cipher.doFinal(bArr, 24 + bArr4.length, (r1 - r13) - 24);
                        }
                        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
                    }
                    throw new GeneralSecurityException("ciphertext too short");
                }
                throw new NullPointerException("ciphertext is null");
            case 2:
                if (bArr != null) {
                    if (bArr.length >= bArr3.length + 28) {
                        if (AbstractC1108py.c(bArr3, bArr)) {
                            byte[] bArr7 = new byte[12];
                            System.arraycopy(bArr, bArr3.length, bArr7, 0, 12);
                            J4.b bVar = AbstractC1282tx.f14376a;
                            Objects.equals(System.getProperty("java.vendor"), "The Android Project");
                            GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, bArr7, 0, 12);
                            Cipher cipher2 = (Cipher) AbstractC1282tx.f14376a.get();
                            cipher2.init(2, (SecretKeySpec) obj, gCMParameterSpec);
                            if (bArr2 != null && bArr2.length != 0) {
                                cipher2.updateAAD(bArr2);
                            }
                            return cipher2.doFinal(bArr, 12 + bArr3.length, (r0 - r13) - 12);
                        }
                        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
                    }
                    throw new GeneralSecurityException("ciphertext too short");
                }
                throw new NullPointerException("ciphertext is null");
            case 3:
                if (bArr3.length == 0) {
                    return b(bArr, bArr2);
                }
                if (AbstractC1108py.c(bArr3, bArr)) {
                    return b(Arrays.copyOfRange(bArr, bArr3.length, bArr.length), bArr2);
                }
                throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
            default:
                if (bArr3.length == 0) {
                    return c(bArr, bArr2);
                }
                if (AbstractC1108py.c(bArr3, bArr)) {
                    return c(Arrays.copyOfRange(bArr, bArr3.length, bArr.length), bArr2);
                }
                throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
    }

    public byte[] b(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        if (length >= 28) {
            return ((C1414wx) this.f15469c).h(ByteBuffer.wrap(bArr, 12, length - 12), Arrays.copyOf(bArr, 12), bArr2);
        }
        throw new GeneralSecurityException("ciphertext too short");
    }

    public byte[] c(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        if (length >= 40) {
            return ((C1414wx) this.f15469c).h(ByteBuffer.wrap(bArr, 24, length - 24), Arrays.copyOf(bArr, 24), bArr2);
        }
        throw new GeneralSecurityException("ciphertext too short");
    }

    public C1458xx(InterfaceC0756hw interfaceC0756hw, byte[] bArr) {
        this.f15467a = 0;
        this.f15469c = interfaceC0756hw;
        int length = bArr.length;
        if (length != 0 && length != 5) {
            throw new IllegalArgumentException("identifier has an invalid length");
        }
        this.f15468b = bArr;
    }

    public C1458xx(byte[] bArr, C0857kA c0857kA) {
        this.f15467a = 2;
        if (At.j(2)) {
            Ct.j(bArr.length);
            this.f15469c = new SecretKeySpec(bArr, "AES");
            this.f15468b = c0857kA.b();
            return;
        }
        throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
    }
}
