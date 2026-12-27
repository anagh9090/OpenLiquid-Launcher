package com.google.android.gms.internal.ads;

import P4.C0104l;
import java.io.ByteArrayInputStream;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public abstract class Ct {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f7563k;

    public /* synthetic */ Ct(int i6) {
        this.f7563k = i6;
    }

    public static void A(int i6, Object[] objArr) {
        for (int i7 = 0; i7 < i6; i7++) {
            if (objArr[i7] == null) {
                throw new NullPointerException(Up.j(i7, "at index "));
            }
        }
    }

    public static void C(Object obj) {
        if (obj != null) {
        } else {
            throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
        }
    }

    public static void D(Object obj, Object obj2) {
        if (obj != null) {
            if (obj2 != null) {
                return;
            } else {
                throw new NullPointerException(AbstractC1854a.o("null value in entry: ", obj.toString(), "=null"));
            }
        }
        throw new NullPointerException("null key in entry: null=".concat(String.valueOf(obj2)));
    }

    public static byte[] E(byte[]... bArr) {
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i6 < bArr.length) {
                int length = bArr[i6].length;
                if (i7 <= Integer.MAX_VALUE - length) {
                    i7 += length;
                    i6++;
                } else {
                    throw new GeneralSecurityException("exceeded size limit");
                }
            } else {
                byte[] bArr2 = new byte[i7];
                int i8 = 0;
                for (byte[] bArr3 : bArr) {
                    int length2 = bArr3.length;
                    System.arraycopy(bArr3, 0, bArr2, i8, length2);
                    i8 += length2;
                }
                return bArr2;
            }
        }
    }

    public static long F(int i6, byte[] bArr) {
        int i7 = bArr[i6] & 255;
        int i8 = bArr[i6 + 1] & 255;
        int i9 = bArr[i6 + 2] & 255;
        return (((bArr[i6 + 3] & 255) << 24) | (i8 << 8) | i7 | (i9 << 16)) & 4294967295L;
    }

    public static Executor G(Executor executor, Mv mv) {
        executor.getClass();
        if (executor == Lv.f9260k) {
            return executor;
        }
        return new Xv(executor, mv);
    }

    public static /* bridge */ /* synthetic */ void H(byte b2, byte b6, char[] cArr, int i6) {
        if (b2 >= -62 && !T(b6)) {
            cArr[i6] = (char) (((b2 & 31) << 6) | (b6 & 63));
            return;
        }
        throw TA.b();
    }

    public static void J(Class cls, Object obj) {
        if (obj != null) {
        } else {
            throw new IllegalStateException(String.valueOf(cls.getCanonicalName()).concat(" must be set"));
        }
    }

    public static void K(Object obj, String str) {
        if (obj != null) {
        } else {
            throw new NullPointerException(str);
        }
    }

    public static void L(List list, Et et, int i6, int i7) {
        int size = list.size();
        while (true) {
            size--;
            if (size <= i7) {
                break;
            } else if (et.k(list.get(size))) {
                list.remove(size);
            }
        }
        while (true) {
            i7--;
            if (i7 >= i6) {
                list.remove(i7);
            } else {
                return;
            }
        }
    }

    public static void N(byte[] bArr, long j6, int i6) {
        for (int i7 = 0; i7 < 4; i7++) {
            bArr[i6 + i7] = (byte) (255 & j6);
            j6 >>= 8;
        }
    }

    public static final byte[] O(byte[] bArr, int i6, byte[] bArr2, int i7, int i8) {
        if (bArr.length - i8 >= i6 && bArr2.length - i8 >= i7) {
            byte[] bArr3 = new byte[i8];
            for (int i9 = 0; i9 < i8; i9++) {
                bArr3[i9] = (byte) (bArr[i9 + i6] ^ bArr2[i9 + i7]);
            }
            return bArr3;
        }
        throw new IllegalArgumentException("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
    }

    public static void Q(String str, boolean z5) {
        if (z5) {
        } else {
            throw new IllegalArgumentException(str);
        }
    }

    public static void S(boolean z5, String str, long j6) {
        if (z5) {
        } else {
            throw new IllegalArgumentException(At.v(str, Long.valueOf(j6)));
        }
    }

    public static boolean T(byte b2) {
        if (b2 > -65) {
            return true;
        }
        return false;
    }

    public static void V(int i6, int i7, int i8) {
        String X5;
        if (i6 >= 0 && i7 >= i6 && i7 <= i8) {
            return;
        }
        if (i6 >= 0 && i6 <= i8) {
            if (i7 >= 0 && i7 <= i8) {
                X5 = At.v("end index (%s) must not be less than start index (%s)", Integer.valueOf(i7), Integer.valueOf(i6));
            } else {
                X5 = X("end index", i7, i8);
            }
        } else {
            X5 = X("start index", i6, i8);
        }
        throw new IndexOutOfBoundsException(X5);
    }

    public static void W(String str, boolean z5) {
        if (z5) {
        } else {
            throw new IllegalStateException(str);
        }
    }

    public static String X(String str, int i6, int i7) {
        if (i6 < 0) {
            return At.v("%s (%s) must not be negative", str, Integer.valueOf(i6));
        }
        if (i7 >= 0) {
            return At.v("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i6), Integer.valueOf(i7));
        }
        throw new IllegalArgumentException(Up.j(i7, "negative size: "));
    }

    public static int b(int i6, int i7) {
        long j6 = i6 + i7;
        int i8 = (int) j6;
        if (j6 == i8) {
            return i8;
        }
        throw new ArithmeticException("overflow: checkedAdd(" + i6 + ", " + i7 + ")");
    }

    public static Bt d(C1103pt c1103pt) {
        Integer valueOf;
        At a6;
        ByteArrayInputStream byteArrayInputStream = (ByteArrayInputStream) c1103pt.f13715l;
        try {
            CA ca = CA.f7448a;
            C0772iB c0772iB = C0772iB.f12463c;
            Hz B5 = Hz.B(byteArrayInputStream, CA.f7449b);
            byteArrayInputStream.close();
            if (B5.x() > 0) {
                ArrayList arrayList = new ArrayList(B5.x());
                for (Gz gz : B5.C()) {
                    gz.getClass();
                    try {
                        int x2 = gz.x();
                        if (gz.A() == Uz.RAW) {
                            valueOf = null;
                        } else {
                            valueOf = Integer.valueOf(x2);
                        }
                        C0758hy a7 = C0758hy.a(gz.y().B(), gz.y().A(), gz.y().y(), gz.A(), valueOf);
                        Tx tx = Tx.f10359b;
                        C1020ny c1020ny = (C1020ny) tx.f10360a.get();
                        c1020ny.getClass();
                        if (!c1020ny.f13321b.containsKey(new C0932ly(C0758hy.class, a7.f12414b))) {
                            a6 = new Jx(a7);
                        } else {
                            a6 = tx.a(a7);
                        }
                        int F4 = gz.F() - 2;
                        if (F4 != 1 && F4 != 2 && F4 != 3) {
                            throw new GeneralSecurityException("Unknown key status");
                            break;
                        }
                        arrayList.add(new C1062ow(a6));
                    } catch (GeneralSecurityException unused) {
                        arrayList.add(null);
                    }
                }
                return new Bt(B5, Collections.unmodifiableList(arrayList));
            }
            throw new GeneralSecurityException("empty keyset");
        } catch (Throwable th) {
            byteArrayInputStream.close();
            throw th;
        }
    }

    public static final AbstractC1193rw f(AbstractC1193rw abstractC1193rw) {
        if (abstractC1193rw != null) {
            return abstractC1193rw;
        }
        try {
            return At.e(((C0800iy) Tx.f10359b.d(null)).f12560b.d());
        } catch (GeneralSecurityException e) {
            throw new C0104l(6, "Parsing parameters failed in getProto(). You probably want to call some Tink register function for ".concat("null"), e);
        }
    }

    public static Object h(Qu qu, String str) {
        C1367vu c1367vu = new C1367vu(qu);
        if (c1367vu.hasNext()) {
            return c1367vu.next();
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ void i(byte b2, byte b6, byte b7, byte b8, char[] cArr, int i6) {
        if (!T(b6)) {
            if ((((b6 + 112) + (b2 << 28)) >> 30) == 0 && !T(b7) && !T(b8)) {
                int i7 = ((b2 & 7) << 18) | ((b6 & 63) << 12) | ((b7 & 63) << 6) | (b8 & 63);
                cArr[i6] = (char) ((i7 >>> 10) + 55232);
                cArr[i6 + 1] = (char) ((i7 & 1023) + 56320);
                return;
            }
        }
        throw TA.b();
    }

    public static void j(int i6) {
        if (i6 != 16 && i6 != 32) {
            throw new InvalidAlgorithmParameterException(String.format("invalid key size %d; only 128-bit and 256-bit AES keys are supported", Integer.valueOf(i6 * 8)));
        }
    }

    public static void k(int i6, int i7) {
        String v5;
        if (i6 >= 0 && i6 < i7) {
            return;
        }
        if (i6 >= 0) {
            if (i7 < 0) {
                throw new IllegalArgumentException(Up.j(i7, "negative size: "));
            }
            v5 = At.v("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i6), Integer.valueOf(i7));
        } else {
            v5 = At.v("%s (%s) must not be negative", "index", Integer.valueOf(i6));
        }
        throw new IndexOutOfBoundsException(v5);
    }

    public static void l(int i6, String str) {
        if (i6 >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i6);
    }

    public static void m(Bt bt) {
        Integer num;
        C0974mw c0974mw;
        ArrayList arrayList = new ArrayList();
        Lx lx = Lx.f9265b;
        Iterator it = ((HashMap) bt.f7414b).values().iterator();
        while (it.hasNext()) {
            for (C0670fy c0670fy : (List) it.next()) {
                int i6 = c0670fy.e - 2;
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 == 3) {
                            c0974mw = C0974mw.f13189o;
                        } else {
                            throw new IllegalStateException("Unknown key status");
                        }
                    } else {
                        c0974mw = C0974mw.f13188n;
                    }
                } else {
                    c0974mw = C0974mw.f13187m;
                }
                String str = c0670fy.f12206d;
                if (str.startsWith("type.googleapis.com/google.crypto.")) {
                    str = str.substring(34);
                }
                arrayList.add(new Mx(c0974mw, c0670fy.f12205c, str, c0670fy.f12204b.name()));
            }
        }
        C0670fy c0670fy2 = (C0670fy) bt.f7415c;
        if (c0670fy2 != null) {
            num = Integer.valueOf(c0670fy2.f12205c);
        } else {
            num = null;
        }
        if (num != null) {
            try {
                int intValue = num.intValue();
                int size = arrayList.size();
                int i7 = 0;
                while (i7 < size) {
                    int i8 = ((Mx) arrayList.get(i7)).f9394b;
                    i7++;
                    if (i8 == intValue) {
                    }
                }
                throw new GeneralSecurityException("primary key ID is not present in entries");
            } catch (GeneralSecurityException e) {
                throw new IllegalStateException(e);
            }
        }
        Collections.unmodifiableList(arrayList);
    }

    public static void n(Object obj, String str) {
        if (obj != null) {
        } else {
            throw new NullPointerException(str);
        }
    }

    public static void p(String str, long j6) {
        if (j6 >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " (" + j6 + ") must be >= 0");
    }

    public static final void q(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i6) {
        if (i6 >= 0 && byteBuffer2.remaining() >= i6 && byteBuffer3.remaining() >= i6 && byteBuffer.remaining() >= i6) {
            for (int i7 = 0; i7 < i6; i7++) {
                byteBuffer.put((byte) (byteBuffer2.get() ^ byteBuffer3.get()));
            }
            return;
        }
        throw new IllegalArgumentException("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
    }

    public static /* synthetic */ void r(AtomicReference atomicReference, RuntimeException runtimeException) {
        while (!atomicReference.compareAndSet(null, runtimeException)) {
            if (atomicReference.get() != null && atomicReference.get() != null) {
                return;
            }
        }
    }

    public static boolean t(int i6, boolean z5) {
        int i7 = i6 & 7;
        if (i7 != 4) {
            if (!z5 || i7 != 3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean u(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj != null && obj.equals(obj2)) {
            return true;
        }
        return false;
    }

    public static byte[] v(byte[] bArr, byte[] bArr2) {
        long F4 = F(0, bArr) & 67108863;
        int i6 = 3;
        long F5 = (F(3, bArr) >> 2) & 67108611;
        long F6 = (F(6, bArr) >> 4) & 67092735;
        long F7 = (F(9, bArr) >> 6) & 66076671;
        long F8 = (F(12, bArr) >> 8) & 1048575;
        byte[] bArr3 = new byte[17];
        long j6 = 0;
        long j7 = 0;
        long j8 = 0;
        long j9 = 0;
        long j10 = 0;
        int i7 = 0;
        while (true) {
            int length = bArr2.length;
            if (i7 < length) {
                int min = Math.min(16, length - i7);
                System.arraycopy(bArr2, i7, bArr3, 0, min);
                bArr3[min] = 1;
                if (min != 16) {
                    Arrays.fill(bArr3, min + 1, 17, (byte) 0);
                }
                long j11 = F8 * 5;
                long j12 = F7 * 5;
                long j13 = F6 * 5;
                long F9 = j10 + (F(0, bArr3) & 67108863);
                long F10 = j7 + ((F(i6, bArr3) >> 2) & 67108863);
                long F11 = j6 + ((F(6, bArr3) >> 4) & 67108863);
                long F12 = j8 + ((F(9, bArr3) >> 6) & 67108863);
                long j14 = F5;
                long F13 = j9 + (((F(12, bArr3) >> 8) & 67108863) | (bArr3[16] << 24));
                long j15 = F10 * F4;
                long j16 = F10 * j14;
                long j17 = F11 * F4;
                long j18 = F10 * F6;
                long j19 = F11 * j14;
                long j20 = F12 * F4;
                long j21 = F10 * F7;
                long j22 = F11 * F6;
                long j23 = F12 * j14;
                long j24 = F13 * F4;
                long j25 = (F5 * 5 * F13) + (F12 * j13) + (F11 * j12) + (F10 * j11) + (F9 * F4);
                long j26 = j25 & 67108863;
                long j27 = F12 * j12;
                long j28 = j13 * F13;
                long j29 = j28 + j27 + (F11 * j11) + (F9 * j14) + j15 + (j25 >> 26);
                long j30 = j12 * F13;
                long j31 = j30 + (F12 * j11) + (F9 * F6) + j16 + j17 + (j29 >> 26);
                long j32 = (F13 * j11) + (F9 * F7) + j18 + j19 + j20 + (j31 >> 26);
                long j33 = (F9 * F8) + j21 + j22 + j23 + j24 + (j32 >> 26);
                long j34 = ((j33 >> 26) * 5) + j26;
                j7 = (j29 & 67108863) + (j34 >> 26);
                i7 += 16;
                j6 = j31 & 67108863;
                j8 = j32 & 67108863;
                j9 = j33 & 67108863;
                j10 = j34 & 67108863;
                F5 = j14;
                i6 = 3;
            } else {
                long j35 = j6 + (j7 >> 26);
                long j36 = j35 & 67108863;
                long j37 = j8 + (j35 >> 26);
                long j38 = j37 & 67108863;
                long j39 = j9 + (j37 >> 26);
                long j40 = j39 & 67108863;
                long j41 = ((j39 >> 26) * 5) + j10;
                long j42 = j41 >> 26;
                long j43 = j41 & 67108863;
                long j44 = j43 + 5;
                long j45 = (j7 & 67108863) + j42;
                long j46 = j45 + (j44 >> 26);
                long j47 = j36 + (j46 >> 26);
                long j48 = j38 + (j47 >> 26);
                long j49 = (j40 + (j48 >> 26)) - 67108864;
                long j50 = j49 >> 63;
                long j51 = ~j50;
                long j52 = (j45 & j50) | (j46 & 67108863 & j51);
                long j53 = (j36 & j50) | (j47 & 67108863 & j51);
                long j54 = (j38 & j50) | (j48 & 67108863 & j51);
                long j55 = (j40 & j50) | (j49 & j51);
                long F14 = F(16, bArr) + (((j43 & j50) | (j44 & 67108863 & j51) | (j52 << 26)) & 4294967295L);
                long F15 = F(20, bArr) + (((j52 >> 6) | (j53 << 20)) & 4294967295L);
                long F16 = F(24, bArr) + (((j53 >> 12) | (j54 << 14)) & 4294967295L);
                long F17 = F(28, bArr) + (((j54 >> 18) | (j55 << 8)) & 4294967295L);
                byte[] bArr4 = new byte[16];
                N(bArr4, F14 & 4294967295L, 0);
                long j56 = F15 + (F14 >> 32);
                N(bArr4, j56 & 4294967295L, 4);
                long j57 = F16 + (j56 >> 32);
                N(bArr4, j57 & 4294967295L, 8);
                N(bArr4, (F17 + (j57 >> 32)) & 4294967295L, 12);
                return bArr4;
            }
        }
    }

    public static Ct w(Class cls) {
        if (System.getProperty("java.vm.name").equalsIgnoreCase("Dalvik")) {
            return new C1210sC(cls.getSimpleName(), 0);
        }
        return new C1210sC(cls.getSimpleName(), 1);
    }

    public static /* bridge */ /* synthetic */ void y(byte b2, byte b6, byte b7, char[] cArr, int i6) {
        if (!T(b6)) {
            if (b2 == -32) {
                if (b6 >= -96) {
                    b2 = -32;
                }
            }
            if (b2 == -19) {
                if (b6 < -96) {
                    b2 = -19;
                }
            }
            if (!T(b7)) {
                cArr[i6] = (char) (((b2 & 15) << 12) | ((b6 & 63) << 6) | (b7 & 63));
                return;
            }
        }
        throw TA.b();
    }

    public static void z(int i6, int i7) {
        if (i6 >= 0 && i6 <= i7) {
        } else {
            throw new IndexOutOfBoundsException(X("index", i6, i7));
        }
    }

    public abstract void B(Bv bv, Set set);

    public abstract void I(C1324uv c1324uv, C1324uv c1324uv2);

    public abstract void M(C1324uv c1324uv, Thread thread);

    public abstract boolean P(AbstractC1368vv abstractC1368vv, C0973mv c0973mv, C0973mv c0973mv2);

    public abstract boolean R(AbstractC1368vv abstractC1368vv, Object obj, Object obj2);

    public abstract boolean U(AbstractC1368vv abstractC1368vv, C1324uv c1324uv, C1324uv c1324uv2);

    public abstract int c(Bv bv);

    public abstract C0973mv e(AbstractC1368vv abstractC1368vv);

    public abstract Object g();

    public abstract void o(String str);

    public abstract void s(byte[] bArr, int i6, int i7);

    public String toString() {
        switch (this.f7563k) {
            case 3:
                return g().toString();
            default:
                return super.toString();
        }
    }

    public abstract C1324uv x(AbstractC1368vv abstractC1368vv);
}
