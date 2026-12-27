package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class Q5 extends AbstractC1429xB {

    /* renamed from: m, reason: collision with root package name */
    public MessageDigest f9825m;

    public final byte[] i1(String str) {
        byte[] bArr;
        byte[] bArr2;
        String[] split = str.split(" ");
        int length = split.length;
        int i6 = 4;
        if (length == 1) {
            int d6 = K.d(split[0]);
            ByteBuffer allocate = ByteBuffer.allocate(4);
            allocate.order(ByteOrder.LITTLE_ENDIAN);
            allocate.putInt(d6);
            bArr2 = allocate.array();
        } else {
            if (length < 5) {
                bArr = new byte[length + length];
                for (int i7 = 0; i7 < split.length; i7++) {
                    int d7 = K.d(split[i7]);
                    int i8 = (d7 >> 16) ^ ((char) d7);
                    byte b2 = (byte) i8;
                    byte b6 = (byte) (i8 >> 8);
                    int i9 = i7 + i7;
                    bArr[i9] = new byte[]{b2, b6}[0];
                    bArr[i9 + 1] = b6;
                }
            } else {
                bArr = new byte[length];
                for (int i10 = 0; i10 < split.length; i10++) {
                    int d8 = K.d(split[i10]);
                    bArr[i10] = (byte) ((d8 >> 24) ^ (((d8 & 255) ^ ((d8 >> 8) & 255)) ^ ((d8 >> 16) & 255)));
                }
            }
            bArr2 = bArr;
        }
        this.f9825m = S0();
        synchronized (this.f15282k) {
            try {
                MessageDigest messageDigest = this.f9825m;
                if (messageDigest == null) {
                    return new byte[0];
                }
                messageDigest.reset();
                this.f9825m.update(bArr2);
                byte[] digest = this.f9825m.digest();
                int length2 = digest.length;
                if (length2 <= 4) {
                    i6 = length2;
                }
                byte[] bArr3 = new byte[i6];
                System.arraycopy(digest, 0, bArr3, 0, i6);
                return bArr3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
