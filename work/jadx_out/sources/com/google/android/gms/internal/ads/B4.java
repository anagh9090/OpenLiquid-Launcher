package com.google.android.gms.internal.ads;

import android.util.Base64;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Vector;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public abstract class B4 {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f7290a = false;

    /* renamed from: b, reason: collision with root package name */
    public static MessageDigest f7291b;

    /* renamed from: c, reason: collision with root package name */
    public static final Object f7292c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static final Object f7293d = new Object();
    public static final CountDownLatch e = new CountDownLatch(1);

    public static String a(String str, byte[] bArr) {
        byte[] d6;
        int length = bArr.length;
        Vector vector = null;
        if (length > 0) {
            int i6 = length + 254;
            Vector vector2 = new Vector();
            for (int i7 = 0; i7 < i6 / 255; i7++) {
                int i8 = i7 * 255;
                try {
                    int length2 = bArr.length;
                    if (length2 - i8 > 255) {
                        length2 = i8 + 255;
                    }
                    vector2.add(Arrays.copyOfRange(bArr, i8, length2));
                } catch (IndexOutOfBoundsException unused) {
                }
            }
            vector = vector2;
        }
        if (vector != null && !vector.isEmpty()) {
            C1378w4 x2 = C1422x4.x();
            int size = vector.size();
            for (int i9 = 0; i9 < size; i9++) {
                C1208sA s4 = AbstractC1296uA.s(d((byte[]) vector.get(i9), str, false), 0, 256);
                x2.e();
                C1422x4.y((C1422x4) x2.f8546l, s4);
            }
            byte[] c6 = c(bArr);
            C1208sA c1208sA = AbstractC1296uA.f14710l;
            C1208sA s5 = AbstractC1296uA.s(c6, 0, c6.length);
            x2.e();
            C1422x4.z((C1422x4) x2.f8546l, s5);
            d6 = ((C1422x4) x2.b()).d();
        } else {
            C0677g4 X5 = C1115q4.X();
            X5.e();
            C1115q4.H0((C1115q4) X5.f8546l, 4096L);
            d6 = d(((C1115q4) X5.b()).d(), str, true);
        }
        return Base64.encodeToString(d6, 11);
    }

    public static void b() {
        synchronized (f7293d) {
            try {
                if (!f7290a) {
                    f7290a = true;
                    new Thread(new A4(0)).start();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0020, code lost:
    
        r1.reset();
        r1.update(r6);
        r6 = com.google.android.gms.internal.ads.B4.f7291b.digest();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] c(byte[] bArr) {
        byte[] digest;
        MessageDigest messageDigest;
        synchronized (f7292c) {
            try {
                b();
                MessageDigest messageDigest2 = null;
                try {
                    if (e.await(2L, TimeUnit.SECONDS) && (messageDigest = f7291b) != null) {
                        messageDigest2 = messageDigest;
                    }
                } catch (InterruptedException unused) {
                }
                throw new NoSuchAlgorithmException("Cannot compute hash");
            } finally {
            }
        }
        return digest;
        throw new NoSuchAlgorithmException("Cannot compute hash");
    }

    public static byte[] d(byte[] bArr, String str, boolean z5) {
        int i6;
        byte[] array;
        int length = bArr.length;
        if (true != z5) {
            i6 = 255;
        } else {
            i6 = 239;
        }
        if (length > i6) {
            C0677g4 X5 = C1115q4.X();
            X5.e();
            C1115q4.H0((C1115q4) X5.f8546l, 4096L);
            bArr = ((C1115q4) X5.b()).d();
        }
        int i7 = i6 + 1;
        int length2 = bArr.length;
        byte b2 = (byte) length2;
        if (length2 < i6) {
            byte[] bArr2 = new byte[i6 - length2];
            new SecureRandom().nextBytes(bArr2);
            array = ByteBuffer.allocate(i7).put(b2).put(bArr).put(bArr2).array();
        } else {
            array = ByteBuffer.allocate(i7).put(b2).put(bArr).array();
        }
        if (z5) {
            array = ByteBuffer.allocate(256).put(c(array)).put(array).array();
        }
        byte[] bArr3 = new byte[256];
        C4[] c4Arr = new F4().f7987G2;
        for (int i8 = 0; i8 < 12; i8++) {
            c4Arr[i8].a(array, bArr3);
        }
        if (str != null && str.length() > 0) {
            if (str.length() > 32) {
                str = str.substring(0, 32);
            }
            C1466y4 c1466y4 = new C1466y4(0, str.getBytes("UTF-8"));
            int i9 = 0;
            int i10 = 0;
            for (int i11 = 0; i11 < 256; i11++) {
                i9 = (i9 + 1) & 255;
                byte[] bArr4 = c1466y4.f15508k;
                byte b6 = bArr4[i9];
                i10 = (i10 + b6) & 255;
                bArr4[i9] = bArr4[i10];
                bArr4[i10] = b6;
                bArr3[i11] = (byte) (bArr4[(bArr4[i9] + b6) & 255] ^ bArr3[i11]);
            }
        }
        return bArr3;
    }
}
