package f3;

import X0.g;
import com.google.android.gms.internal.ads.Up;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;
import java.security.MessageDigest;

/* renamed from: f3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1740a implements g, com.bumptech.glide.load.data.g {

    /* renamed from: k, reason: collision with root package name */
    public final ByteBuffer f21361k;

    public C1740a(ByteBuffer byteBuffer) {
        this.f21361k = byteBuffer;
    }

    public static int c(int i6, int i7) {
        int i8;
        int i9 = i(i6);
        if (i7 >= 0) {
            i8 = g(i7);
        } else {
            i8 = 10;
        }
        return i9 + i8;
    }

    public static int e(int i6, long j6) {
        int i7;
        int i8 = i(i6);
        if (((-128) & j6) == 0) {
            i7 = 1;
        } else if (((-16384) & j6) == 0) {
            i7 = 2;
        } else if (((-2097152) & j6) == 0) {
            i7 = 3;
        } else if (((-268435456) & j6) == 0) {
            i7 = 4;
        } else if (((-34359738368L) & j6) == 0) {
            i7 = 5;
        } else if (((-4398046511104L) & j6) == 0) {
            i7 = 6;
        } else if (((-562949953421312L) & j6) == 0) {
            i7 = 7;
        } else if (((-72057594037927936L) & j6) == 0) {
            i7 = 8;
        } else if ((j6 & Long.MIN_VALUE) == 0) {
            i7 = 9;
        } else {
            i7 = 10;
        }
        return i8 + i7;
    }

    public static int f(int i6, AbstractC1743d abstractC1743d) {
        int i7 = i(i6);
        int a6 = abstractC1743d.a();
        abstractC1743d.f21364a = a6;
        return g(a6) + a6 + i7;
    }

    public static int g(int i6) {
        if ((i6 & (-128)) == 0) {
            return 1;
        }
        if ((i6 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i6) == 0) {
            return 3;
        }
        if ((i6 & (-268435456)) == 0) {
            return 4;
        }
        return 5;
    }

    public static int h(int i6, String str) {
        int i7 = i(i6);
        int l2 = l(str);
        return g(l2) + l2 + i7;
    }

    public static int i(int i6) {
        return g(i6 << 3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001d, code lost:
    
        return r9 + r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int j(String str, byte[] bArr, int i6, int i7) {
        int i8;
        char charAt;
        int length = str.length();
        int i9 = i7 + i6;
        int i10 = 0;
        while (i10 < length && (i8 = i10 + i6) < i9 && (charAt = str.charAt(i10)) < 128) {
            bArr[i8] = (byte) charAt;
            i10++;
        }
        int i11 = i6 + i10;
        while (i10 < length) {
            char charAt2 = str.charAt(i10);
            if (charAt2 < 128 && i11 < i9) {
                bArr[i11] = (byte) charAt2;
                i11++;
            } else if (charAt2 < 2048 && i11 <= i9 - 2) {
                int i12 = i11 + 1;
                bArr[i11] = (byte) ((charAt2 >>> 6) | 960);
                i11 += 2;
                bArr[i12] = (byte) ((charAt2 & '?') | 128);
            } else if ((charAt2 < 55296 || 57343 < charAt2) && i11 <= i9 - 3) {
                bArr[i11] = (byte) ((charAt2 >>> '\f') | 480);
                int i13 = i11 + 2;
                bArr[i11 + 1] = (byte) (((charAt2 >>> 6) & 63) | 128);
                i11 += 3;
                bArr[i13] = (byte) ((charAt2 & '?') | 128);
            } else {
                if (i11 <= i9 - 4) {
                    int i14 = i10 + 1;
                    if (i14 != str.length()) {
                        char charAt3 = str.charAt(i14);
                        if (Character.isSurrogatePair(charAt2, charAt3)) {
                            int codePoint = Character.toCodePoint(charAt2, charAt3);
                            bArr[i11] = (byte) ((codePoint >>> 18) | 240);
                            bArr[i11 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                            int i15 = i11 + 3;
                            bArr[i11 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                            i11 += 4;
                            bArr[i15] = (byte) ((codePoint & 63) | 128);
                            i10 = i14;
                        } else {
                            i10 = i14;
                        }
                    }
                    StringBuilder sb = new StringBuilder("Unpaired surrogate at index ");
                    sb.append(i10 - 1);
                    throw new IllegalArgumentException(sb.toString());
                }
                throw new ArrayIndexOutOfBoundsException("Failed writing " + charAt2 + " at index " + i11);
            }
            i10++;
        }
        return i11;
    }

    public static void k(String str, ByteBuffer byteBuffer) {
        if (!byteBuffer.isReadOnly()) {
            if (byteBuffer.hasArray()) {
                try {
                    byteBuffer.position(j(str, byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining()) - byteBuffer.arrayOffset());
                    return;
                } catch (ArrayIndexOutOfBoundsException e) {
                    BufferOverflowException bufferOverflowException = new BufferOverflowException();
                    bufferOverflowException.initCause(e);
                    throw bufferOverflowException;
                }
            }
            int length = str.length();
            int i6 = 0;
            while (i6 < length) {
                char charAt = str.charAt(i6);
                if (charAt < 128) {
                    byteBuffer.put((byte) charAt);
                } else if (charAt < 2048) {
                    byteBuffer.put((byte) ((charAt >>> 6) | 960));
                    byteBuffer.put((byte) ((charAt & '?') | 128));
                } else {
                    if (charAt >= 55296 && 57343 >= charAt) {
                        int i7 = i6 + 1;
                        if (i7 != str.length()) {
                            char charAt2 = str.charAt(i7);
                            if (Character.isSurrogatePair(charAt, charAt2)) {
                                int codePoint = Character.toCodePoint(charAt, charAt2);
                                byteBuffer.put((byte) ((codePoint >>> 18) | 240));
                                byteBuffer.put((byte) (((codePoint >>> 12) & 63) | 128));
                                byteBuffer.put((byte) (((codePoint >>> 6) & 63) | 128));
                                byteBuffer.put((byte) ((codePoint & 63) | 128));
                                i6 = i7;
                            } else {
                                i6 = i7;
                            }
                        }
                        StringBuilder sb = new StringBuilder("Unpaired surrogate at index ");
                        sb.append(i6 - 1);
                        throw new IllegalArgumentException(sb.toString());
                    }
                    byteBuffer.put((byte) ((charAt >>> '\f') | 480));
                    byteBuffer.put((byte) (((charAt >>> 6) & 63) | 128));
                    byteBuffer.put((byte) ((charAt & '?') | 128));
                }
                i6++;
            }
            return;
        }
        throw new ReadOnlyBufferException();
    }

    public static int l(String str) {
        int length = str.length();
        int i6 = 0;
        int i7 = 0;
        while (i7 < length && str.charAt(i7) < 128) {
            i7++;
        }
        int i8 = length;
        while (true) {
            if (i7 >= length) {
                break;
            }
            char charAt = str.charAt(i7);
            if (charAt < 2048) {
                i8 += (127 - charAt) >>> 31;
                i7++;
            } else {
                int length2 = str.length();
                while (i7 < length2) {
                    char charAt2 = str.charAt(i7);
                    if (charAt2 < 2048) {
                        i6 += (127 - charAt2) >>> 31;
                    } else {
                        i6 += 2;
                        if (55296 <= charAt2 && charAt2 <= 57343) {
                            if (Character.codePointAt(str, i7) >= 65536) {
                                i7++;
                            } else {
                                throw new IllegalArgumentException(Up.j(i7, "Unpaired surrogate at index "));
                            }
                        }
                    }
                    i7++;
                }
                i8 += i6;
            }
        }
        if (i8 >= length) {
            return i8;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (i8 + 4294967296L));
    }

    @Override // com.bumptech.glide.load.data.g
    public Object a() {
        ByteBuffer byteBuffer = this.f21361k;
        byteBuffer.position(0);
        return byteBuffer;
    }

    @Override // X0.g
    public void d(byte[] bArr, Object obj, MessageDigest messageDigest) {
        Long l2 = (Long) obj;
        messageDigest.update(bArr);
        synchronized (this.f21361k) {
            this.f21361k.position(0);
            messageDigest.update(this.f21361k.putLong(l2.longValue()).array());
        }
    }

    public void m(int i6, byte[] bArr) {
        v(i6, 2);
        s(bArr.length);
        int length = bArr.length;
        ByteBuffer byteBuffer = this.f21361k;
        if (byteBuffer.remaining() >= length) {
            byteBuffer.put(bArr, 0, length);
            return;
        }
        throw new X0.c(byteBuffer.position(), byteBuffer.limit());
    }

    public void n(int i6, float f6) {
        v(i6, 5);
        int floatToIntBits = Float.floatToIntBits(f6);
        ByteBuffer byteBuffer = this.f21361k;
        if (byteBuffer.remaining() >= 4) {
            byteBuffer.putInt(floatToIntBits);
            return;
        }
        throw new X0.c(byteBuffer.position(), byteBuffer.limit());
    }

    public void o(int i6, int i7) {
        v(i6, 0);
        if (i7 >= 0) {
            s(i7);
        } else {
            t(i7);
        }
    }

    public void p(int i6, long j6) {
        v(i6, 0);
        t(j6);
    }

    public void q(int i6, AbstractC1743d abstractC1743d) {
        v(i6, 2);
        if (abstractC1743d.f21364a < 0) {
            abstractC1743d.f21364a = abstractC1743d.a();
        }
        s(abstractC1743d.f21364a);
        abstractC1743d.e(this);
    }

    public void r(int i6) {
        byte b2 = (byte) i6;
        ByteBuffer byteBuffer = this.f21361k;
        if (byteBuffer.hasRemaining()) {
            byteBuffer.put(b2);
            return;
        }
        throw new X0.c(byteBuffer.position(), byteBuffer.limit());
    }

    public void s(int i6) {
        while ((i6 & (-128)) != 0) {
            r((i6 & 127) | 128);
            i6 >>>= 7;
        }
        r(i6);
    }

    public void t(long j6) {
        while (((-128) & j6) != 0) {
            r((((int) j6) & 127) | 128);
            j6 >>>= 7;
        }
        r((int) j6);
    }

    public void u(int i6, String str) {
        v(i6, 2);
        ByteBuffer byteBuffer = this.f21361k;
        try {
            int g = g(str.length());
            if (g == g(str.length() * 3)) {
                int position = byteBuffer.position();
                if (byteBuffer.remaining() >= g) {
                    byteBuffer.position(position + g);
                    k(str, byteBuffer);
                    int position2 = byteBuffer.position();
                    byteBuffer.position(position);
                    s((position2 - position) - g);
                    byteBuffer.position(position2);
                    return;
                }
                throw new X0.c(position + g, byteBuffer.limit());
            }
            s(l(str));
            k(str, byteBuffer);
        } catch (BufferOverflowException e) {
            X0.c cVar = new X0.c(byteBuffer.position(), byteBuffer.limit());
            cVar.initCause(e);
            throw cVar;
        }
    }

    public void v(int i6, int i7) {
        s((i6 << 3) | i7);
    }

    public C1740a(int i6, byte[] bArr) {
        ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, i6);
        this.f21361k = wrap;
        wrap.order(ByteOrder.LITTLE_ENDIAN);
    }

    public C1740a() {
        this.f21361k = ByteBuffer.allocate(8);
    }

    @Override // com.bumptech.glide.load.data.g
    public void b() {
    }
}
