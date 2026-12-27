package com.google.android.gms.internal.ads;

import java.nio.charset.Charset;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class S5 extends AbstractC1429xB {

    /* renamed from: m, reason: collision with root package name */
    public MessageDigest f10088m;

    /* renamed from: n, reason: collision with root package name */
    public final int f10089n;

    /* renamed from: o, reason: collision with root package name */
    public final int f10090o;

    public S5(int i6) {
        super(2);
        int i7 = i6 >> 3;
        this.f10089n = (i6 & 7) > 0 ? i7 + 1 : i7;
        this.f10090o = i6;
    }

    public final byte[] i1(String str) {
        synchronized (this.f15282k) {
            try {
                MessageDigest S02 = S0();
                this.f10088m = S02;
                if (S02 == null) {
                    return new byte[0];
                }
                S02.reset();
                this.f10088m.update(str.getBytes(Charset.forName("UTF-8")));
                byte[] digest = this.f10088m.digest();
                int length = digest.length;
                int i6 = this.f10089n;
                if (length > i6) {
                    length = i6;
                }
                byte[] bArr = new byte[length];
                System.arraycopy(digest, 0, bArr, 0, length);
                if ((this.f10090o & 7) > 0) {
                    long j6 = 0;
                    for (int i7 = 0; i7 < length; i7++) {
                        if (i7 > 0) {
                            j6 <<= 8;
                        }
                        j6 += bArr[i7] & 255;
                    }
                    long j7 = j6 >>> (8 - (this.f10090o & 7));
                    int i8 = this.f10089n;
                    while (true) {
                        i8--;
                        if (i8 < 0) {
                            break;
                        }
                        bArr[i8] = (byte) (255 & j7);
                        j7 >>>= 8;
                    }
                }
                return bArr;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
