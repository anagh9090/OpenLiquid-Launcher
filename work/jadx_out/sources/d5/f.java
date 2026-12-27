package d5;

import com.google.android.gms.internal.ads.Up;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class f implements h, g, Cloneable, ByteChannel, AutoCloseable {

    /* renamed from: m, reason: collision with root package name */
    public static final byte[] f21218m = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    /* renamed from: k, reason: collision with root package name */
    public r f21219k;

    /* renamed from: l, reason: collision with root package name */
    public long f21220l;

    public final byte A(long j6) {
        int i6;
        long j7 = j6;
        y.a(this.f21220l, j7, 1L);
        long j8 = this.f21220l;
        if (j8 - j7 > j7) {
            r rVar = this.f21219k;
            while (true) {
                int i7 = rVar.f21248c;
                int i8 = rVar.f21247b;
                long j9 = i7 - i8;
                if (j7 < j9) {
                    return rVar.f21246a[i8 + ((int) j7)];
                }
                j7 -= j9;
                rVar = rVar.f21250f;
            }
        } else {
            long j10 = j7 - j8;
            r rVar2 = this.f21219k;
            do {
                rVar2 = rVar2.g;
                int i9 = rVar2.f21248c;
                i6 = rVar2.f21247b;
                j10 += i9 - i6;
            } while (j10 < 0);
            return rVar2.f21246a[i6 + ((int) j10)];
        }
    }

    public final int B(byte[] bArr, int i6, int i7) {
        y.a(bArr.length, i6, i7);
        r rVar = this.f21219k;
        if (rVar == null) {
            return -1;
        }
        int min = Math.min(i7, rVar.f21248c - rVar.f21247b);
        System.arraycopy(rVar.f21246a, rVar.f21247b, bArr, i6, min);
        int i8 = rVar.f21247b + min;
        rVar.f21247b = i8;
        this.f21220l -= min;
        if (i8 == rVar.f21248c) {
            this.f21219k = rVar.a();
            s.a(rVar);
        }
        return min;
    }

    public final byte C() {
        long j6 = this.f21220l;
        if (j6 != 0) {
            r rVar = this.f21219k;
            int i6 = rVar.f21247b;
            int i7 = rVar.f21248c;
            int i8 = i6 + 1;
            byte b2 = rVar.f21246a[i6];
            this.f21220l = j6 - 1;
            if (i8 == i7) {
                this.f21219k = rVar.a();
                s.a(rVar);
                return b2;
            }
            rVar.f21247b = i8;
            return b2;
        }
        throw new IllegalStateException("size == 0");
    }

    public final byte[] D(long j6) {
        y.a(this.f21220l, 0L, j6);
        if (j6 <= 2147483647L) {
            int i6 = (int) j6;
            byte[] bArr = new byte[i6];
            int i7 = 0;
            while (i7 < i6) {
                int B5 = B(bArr, i7, i6 - i7);
                if (B5 != -1) {
                    i7 += B5;
                } else {
                    throw new EOFException();
                }
            }
            return bArr;
        }
        throw new IllegalArgumentException(Up.m("byteCount > Integer.MAX_VALUE: ", j6));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0092 A[EDGE_INSN: B:40:0x0092->B:37:0x0092 BREAK  A[LOOP:0: B:4:0x000b->B:39:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008a  */
    /* JADX WARN: Type inference failed for: r0v6, types: [d5.f, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long E() {
        int i6;
        if (this.f21220l != 0) {
            int i7 = 0;
            long j6 = 0;
            boolean z5 = false;
            do {
                r rVar = this.f21219k;
                byte[] bArr = rVar.f21246a;
                int i8 = rVar.f21247b;
                int i9 = rVar.f21248c;
                while (i8 < i9) {
                    byte b2 = bArr[i8];
                    if (b2 >= 48 && b2 <= 57) {
                        i6 = b2 - 48;
                    } else if (b2 >= 97 && b2 <= 102) {
                        i6 = b2 - 87;
                    } else if (b2 >= 65 && b2 <= 70) {
                        i6 = b2 - 55;
                    } else if (i7 != 0) {
                        z5 = true;
                        if (i8 != i9) {
                            this.f21219k = rVar.a();
                            s.a(rVar);
                        } else {
                            rVar.f21247b = i8;
                        }
                        if (!z5) {
                            break;
                        }
                    } else {
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + Integer.toHexString(b2));
                    }
                    if (((-1152921504606846976L) & j6) == 0) {
                        j6 = (j6 << 4) | i6;
                        i8++;
                        i7++;
                    } else {
                        ?? obj = new Object();
                        obj.Q(j6);
                        obj.O(b2);
                        throw new NumberFormatException("Number too large: ".concat(obj.I()));
                    }
                }
                if (i8 != i9) {
                }
                if (!z5) {
                }
            } while (this.f21219k != null);
            this.f21220l -= i7;
            return j6;
        }
        throw new IllegalStateException("size == 0");
    }

    public final int F() {
        long j6 = this.f21220l;
        if (j6 >= 4) {
            r rVar = this.f21219k;
            int i6 = rVar.f21247b;
            int i7 = rVar.f21248c;
            if (i7 - i6 < 4) {
                return ((C() & 255) << 24) | ((C() & 255) << 16) | ((C() & 255) << 8) | (C() & 255);
            }
            byte[] bArr = rVar.f21246a;
            int i8 = i6 + 3;
            int i9 = ((bArr[i6 + 1] & 255) << 16) | ((bArr[i6] & 255) << 24) | ((bArr[i6 + 2] & 255) << 8);
            int i10 = i6 + 4;
            int i11 = i9 | (bArr[i8] & 255);
            this.f21220l = j6 - 4;
            if (i10 == i7) {
                this.f21219k = rVar.a();
                s.a(rVar);
                return i11;
            }
            rVar.f21247b = i10;
            return i11;
        }
        throw new IllegalStateException("size < 4: " + this.f21220l);
    }

    public final short G() {
        long j6 = this.f21220l;
        if (j6 >= 2) {
            r rVar = this.f21219k;
            int i6 = rVar.f21247b;
            int i7 = rVar.f21248c;
            if (i7 - i6 < 2) {
                return (short) (((C() & 255) << 8) | (C() & 255));
            }
            int i8 = i6 + 1;
            byte[] bArr = rVar.f21246a;
            int i9 = (bArr[i6] & 255) << 8;
            int i10 = i6 + 2;
            int i11 = (bArr[i8] & 255) | i9;
            this.f21220l = j6 - 2;
            if (i10 == i7) {
                this.f21219k = rVar.a();
                s.a(rVar);
            } else {
                rVar.f21247b = i10;
            }
            return (short) i11;
        }
        throw new IllegalStateException("size < 2: " + this.f21220l);
    }

    public final String H(long j6, Charset charset) {
        y.a(this.f21220l, 0L, j6);
        if (charset != null) {
            if (j6 <= 2147483647L) {
                if (j6 == 0) {
                    return "";
                }
                r rVar = this.f21219k;
                int i6 = rVar.f21247b;
                if (i6 + j6 > rVar.f21248c) {
                    return new String(D(j6), charset);
                }
                String str = new String(rVar.f21246a, i6, (int) j6, charset);
                int i7 = (int) (rVar.f21247b + j6);
                rVar.f21247b = i7;
                this.f21220l -= j6;
                if (i7 == rVar.f21248c) {
                    this.f21219k = rVar.a();
                    s.a(rVar);
                }
                return str;
            }
            throw new IllegalArgumentException(Up.m("byteCount > Integer.MAX_VALUE: ", j6));
        }
        throw new IllegalArgumentException("charset == null");
    }

    public final String I() {
        try {
            return H(this.f21220l, y.f21260a);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public final String J(long j6) {
        if (j6 > 0) {
            long j7 = j6 - 1;
            if (A(j7) == 13) {
                String H5 = H(j7, y.f21260a);
                L(2L);
                return H5;
            }
        }
        String H6 = H(j6, y.f21260a);
        L(1L);
        return H6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0054, code lost:
    
        if (r19 == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0056, code lost:
    
        return -2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int K(o oVar, boolean z5) {
        int i6;
        byte[] bArr;
        int i7;
        int i8;
        boolean z6;
        r rVar;
        byte[] bArr2;
        int i9;
        r rVar2 = this.f21219k;
        if (rVar2 == null) {
            if (!z5) {
                return oVar.indexOf(i.f21222o);
            }
            return -2;
        }
        int i10 = rVar2.f21247b;
        int i11 = rVar2.f21248c;
        int[] iArr = oVar.f21239l;
        byte[] bArr3 = rVar2.f21246a;
        r rVar3 = rVar2;
        int i12 = 0;
        int i13 = -1;
        loop0: while (true) {
            int i14 = i12 + 1;
            int i15 = iArr[i12];
            int i16 = i12 + 2;
            int i17 = iArr[i14];
            if (i17 != -1) {
                i13 = i17;
            }
            if (rVar3 == null) {
                break;
            }
            if (i15 < 0) {
                int i18 = (i15 * (-1)) + i16;
                while (true) {
                    int i19 = i10 + 1;
                    int i20 = i16 + 1;
                    if ((bArr3[i10] & 255) != iArr[i16]) {
                        break loop0;
                    }
                    if (i20 == i18) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (i19 == i11) {
                        r rVar4 = rVar3.f21250f;
                        i9 = rVar4.f21247b;
                        int i21 = rVar4.f21248c;
                        bArr2 = rVar4.f21246a;
                        if (rVar4 == rVar2) {
                            if (!z6) {
                                break loop0;
                            }
                            i11 = i21;
                            rVar = null;
                        } else {
                            rVar = rVar4;
                            i11 = i21;
                        }
                    } else {
                        rVar = rVar3;
                        bArr2 = bArr3;
                        i9 = i19;
                    }
                    if (z6) {
                        i6 = iArr[i20];
                        int i22 = i9;
                        i7 = i11;
                        i8 = i22;
                        byte[] bArr4 = bArr2;
                        rVar3 = rVar;
                        bArr = bArr4;
                        break;
                    }
                    i10 = i9;
                    bArr3 = bArr2;
                    rVar3 = rVar;
                    i16 = i20;
                }
            } else {
                int i23 = i10 + 1;
                int i24 = bArr3[i10] & 255;
                int i25 = i16 + i15;
                while (i16 != i25) {
                    if (i24 == iArr[i16]) {
                        i6 = iArr[i16 + i15];
                        if (i23 == i11) {
                            rVar3 = rVar3.f21250f;
                            i8 = rVar3.f21247b;
                            i7 = rVar3.f21248c;
                            bArr = rVar3.f21246a;
                            if (rVar3 == rVar2) {
                                rVar3 = null;
                            }
                        } else {
                            bArr = bArr3;
                            i7 = i11;
                            i8 = i23;
                        }
                        if (i6 >= 0) {
                            return i6;
                        }
                        byte[] bArr5 = bArr;
                        i12 = -i6;
                        i10 = i8;
                        i11 = i7;
                        bArr3 = bArr5;
                    } else {
                        i16++;
                    }
                }
                break loop0;
            }
        }
        return i13;
    }

    public final void L(long j6) {
        while (j6 > 0) {
            if (this.f21219k != null) {
                int min = (int) Math.min(j6, r0.f21248c - r0.f21247b);
                long j7 = min;
                this.f21220l -= j7;
                j6 -= j7;
                r rVar = this.f21219k;
                int i6 = rVar.f21247b + min;
                rVar.f21247b = i6;
                if (i6 == rVar.f21248c) {
                    this.f21219k = rVar.a();
                    s.a(rVar);
                }
            } else {
                throw new EOFException();
            }
        }
    }

    public final r M(int i6) {
        if (i6 >= 1 && i6 <= 8192) {
            r rVar = this.f21219k;
            if (rVar == null) {
                r b2 = s.b();
                this.f21219k = b2;
                b2.g = b2;
                b2.f21250f = b2;
                return b2;
            }
            r rVar2 = rVar.g;
            if (rVar2.f21248c + i6 <= 8192 && rVar2.e) {
                return rVar2;
            }
            r b6 = s.b();
            rVar2.b(b6);
            return b6;
        }
        throw new IllegalArgumentException();
    }

    public final void N(byte[] bArr, int i6, int i7) {
        if (bArr != null) {
            long j6 = i7;
            y.a(bArr.length, i6, j6);
            int i8 = i7 + i6;
            while (i6 < i8) {
                r M5 = M(1);
                int min = Math.min(i8 - i6, 8192 - M5.f21248c);
                System.arraycopy(bArr, i6, M5.f21246a, M5.f21248c, min);
                i6 += min;
                M5.f21248c += min;
            }
            this.f21220l += j6;
            return;
        }
        throw new IllegalArgumentException("source == null");
    }

    public final void O(int i6) {
        r M5 = M(1);
        int i7 = M5.f21248c;
        M5.f21248c = i7 + 1;
        M5.f21246a[i7] = (byte) i6;
        this.f21220l++;
    }

    public final void P(long j6) {
        byte[] bArr;
        if (j6 == 0) {
            O(48);
            return;
        }
        int i6 = 1;
        boolean z5 = false;
        if (j6 < 0) {
            j6 = -j6;
            if (j6 < 0) {
                S("-9223372036854775808", 0, 20);
                return;
            }
            z5 = true;
        }
        if (j6 < 100000000) {
            if (j6 < 10000) {
                if (j6 < 100) {
                    if (j6 >= 10) {
                        i6 = 2;
                    }
                } else if (j6 < 1000) {
                    i6 = 3;
                } else {
                    i6 = 4;
                }
            } else if (j6 < 1000000) {
                if (j6 < 100000) {
                    i6 = 5;
                } else {
                    i6 = 6;
                }
            } else if (j6 < 10000000) {
                i6 = 7;
            } else {
                i6 = 8;
            }
        } else if (j6 < 1000000000000L) {
            if (j6 < 10000000000L) {
                if (j6 < 1000000000) {
                    i6 = 9;
                } else {
                    i6 = 10;
                }
            } else if (j6 < 100000000000L) {
                i6 = 11;
            } else {
                i6 = 12;
            }
        } else if (j6 < 1000000000000000L) {
            if (j6 < 10000000000000L) {
                i6 = 13;
            } else if (j6 < 100000000000000L) {
                i6 = 14;
            } else {
                i6 = 15;
            }
        } else if (j6 < 100000000000000000L) {
            if (j6 < 10000000000000000L) {
                i6 = 16;
            } else {
                i6 = 17;
            }
        } else if (j6 < 1000000000000000000L) {
            i6 = 18;
        } else {
            i6 = 19;
        }
        if (z5) {
            i6++;
        }
        r M5 = M(i6);
        int i7 = M5.f21248c + i6;
        while (true) {
            bArr = M5.f21246a;
            if (j6 == 0) {
                break;
            }
            i7--;
            bArr[i7] = f21218m[(int) (j6 % 10)];
            j6 /= 10;
        }
        if (z5) {
            bArr[i7 - 1] = 45;
        }
        M5.f21248c += i6;
        this.f21220l += i6;
    }

    public final void Q(long j6) {
        if (j6 == 0) {
            O(48);
            return;
        }
        int numberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j6)) / 4) + 1;
        r M5 = M(numberOfTrailingZeros);
        int i6 = M5.f21248c;
        for (int i7 = (i6 + numberOfTrailingZeros) - 1; i7 >= i6; i7--) {
            M5.f21246a[i7] = f21218m[(int) (15 & j6)];
            j6 >>>= 4;
        }
        M5.f21248c += numberOfTrailingZeros;
        this.f21220l += numberOfTrailingZeros;
    }

    public final void R(int i6) {
        r M5 = M(4);
        int i7 = M5.f21248c;
        byte[] bArr = M5.f21246a;
        bArr[i7] = (byte) ((i6 >>> 24) & 255);
        bArr[i7 + 1] = (byte) ((i6 >>> 16) & 255);
        bArr[i7 + 2] = (byte) ((i6 >>> 8) & 255);
        bArr[i7 + 3] = (byte) (i6 & 255);
        M5.f21248c = i7 + 4;
        this.f21220l += 4;
    }

    public final void S(String str, int i6, int i7) {
        char c6;
        if (str != null) {
            if (i6 >= 0) {
                if (i7 >= i6) {
                    if (i7 <= str.length()) {
                        while (i6 < i7) {
                            char charAt = str.charAt(i6);
                            if (charAt < 128) {
                                r M5 = M(1);
                                int i8 = M5.f21248c - i6;
                                int min = Math.min(i7, 8192 - i8);
                                int i9 = i6 + 1;
                                byte[] bArr = M5.f21246a;
                                bArr[i6 + i8] = (byte) charAt;
                                while (i9 < min) {
                                    char charAt2 = str.charAt(i9);
                                    if (charAt2 >= 128) {
                                        break;
                                    }
                                    bArr[i9 + i8] = (byte) charAt2;
                                    i9++;
                                }
                                int i10 = M5.f21248c;
                                int i11 = (i8 + i9) - i10;
                                M5.f21248c = i10 + i11;
                                this.f21220l += i11;
                                i6 = i9;
                            } else {
                                if (charAt < 2048) {
                                    O((charAt >> 6) | 192);
                                    O((charAt & '?') | 128);
                                } else if (charAt >= 55296 && charAt <= 57343) {
                                    int i12 = i6 + 1;
                                    if (i12 < i7) {
                                        c6 = str.charAt(i12);
                                    } else {
                                        c6 = 0;
                                    }
                                    if (charAt <= 56319 && c6 >= 56320 && c6 <= 57343) {
                                        int i13 = (((charAt & 10239) << 10) | (9215 & c6)) + 65536;
                                        O((i13 >> 18) | 240);
                                        O(((i13 >> 12) & 63) | 128);
                                        O(((i13 >> 6) & 63) | 128);
                                        O((i13 & 63) | 128);
                                        i6 += 2;
                                    } else {
                                        O(63);
                                        i6 = i12;
                                    }
                                } else {
                                    O((charAt >> '\f') | 224);
                                    O(((charAt >> 6) & 63) | 128);
                                    O((charAt & '?') | 128);
                                }
                                i6++;
                            }
                        }
                        return;
                    }
                    throw new IllegalArgumentException("endIndex > string.length: " + i7 + " > " + str.length());
                }
                throw new IllegalArgumentException(Up.i(i7, i6, "endIndex < beginIndex: ", " < "));
            }
            throw new IllegalArgumentException(Up.j(i6, "beginIndex < 0: "));
        }
        throw new IllegalArgumentException("string == null");
    }

    public final void T(int i6) {
        if (i6 < 128) {
            O(i6);
            return;
        }
        if (i6 < 2048) {
            O((i6 >> 6) | 192);
            O((i6 & 63) | 128);
            return;
        }
        if (i6 < 65536) {
            if (i6 >= 55296 && i6 <= 57343) {
                O(63);
                return;
            }
            O((i6 >> 12) | 224);
            O(((i6 >> 6) & 63) | 128);
            O((i6 & 63) | 128);
            return;
        }
        if (i6 <= 1114111) {
            O((i6 >> 18) | 240);
            O(((i6 >> 12) & 63) | 128);
            O(((i6 >> 6) & 63) | 128);
            O((i6 & 63) | 128);
            return;
        }
        throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i6));
    }

    public final void a() {
        try {
            L(this.f21220l);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // d5.v
    public final x b() {
        return x.f21256d;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [d5.f, java.lang.Object] */
    public final Object clone() {
        ?? obj = new Object();
        if (this.f21220l == 0) {
            return obj;
        }
        r c6 = this.f21219k.c();
        obj.f21219k = c6;
        c6.g = c6;
        c6.f21250f = c6;
        r rVar = this.f21219k;
        while (true) {
            rVar = rVar.f21250f;
            if (rVar != this.f21219k) {
                obj.f21219k.g.b(rVar.c());
            } else {
                obj.f21220l = this.f21220l;
                return obj;
            }
        }
    }

    @Override // d5.g
    public final g e(i iVar) {
        if (iVar != null) {
            iVar.m(this);
            return this;
        }
        throw new IllegalArgumentException("byteString == null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        long j6 = this.f21220l;
        if (j6 != fVar.f21220l) {
            return false;
        }
        long j7 = 0;
        if (j6 == 0) {
            return true;
        }
        r rVar = this.f21219k;
        r rVar2 = fVar.f21219k;
        int i6 = rVar.f21247b;
        int i7 = rVar2.f21247b;
        while (j7 < this.f21220l) {
            long min = Math.min(rVar.f21248c - i6, rVar2.f21248c - i7);
            int i8 = 0;
            while (i8 < min) {
                int i9 = i6 + 1;
                int i10 = i7 + 1;
                if (rVar.f21246a[i6] != rVar2.f21246a[i7]) {
                    return false;
                }
                i8++;
                i6 = i9;
                i7 = i10;
            }
            if (i6 == rVar.f21248c) {
                rVar = rVar.f21250f;
                i6 = rVar.f21247b;
            }
            if (i7 == rVar2.f21248c) {
                rVar2 = rVar2.f21250f;
                i7 = rVar2.f21247b;
            }
            j7 += min;
        }
        return true;
    }

    public final int hashCode() {
        r rVar = this.f21219k;
        if (rVar == null) {
            return 0;
        }
        int i6 = 1;
        do {
            int i7 = rVar.f21248c;
            for (int i8 = rVar.f21247b; i8 < i7; i8++) {
                i6 = (i6 * 31) + rVar.f21246a[i8];
            }
            rVar = rVar.f21250f;
        } while (rVar != this.f21219k);
        return i6;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    @Override // d5.g
    public final g k(byte[] bArr) {
        if (bArr != null) {
            N(bArr, 0, bArr.length);
            return this;
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // d5.v
    public final long m(f fVar, long j6) {
        if (fVar != null) {
            if (j6 >= 0) {
                long j7 = this.f21220l;
                if (j7 == 0) {
                    return -1L;
                }
                if (j6 > j7) {
                    j6 = j7;
                }
                fVar.t(this, j6);
                return j6;
            }
            throw new IllegalArgumentException(Up.m("byteCount < 0: ", j6));
        }
        throw new IllegalArgumentException("sink == null");
    }

    @Override // d5.h
    public final long n(f fVar) {
        long j6 = this.f21220l;
        if (j6 > 0) {
            fVar.t(this, j6);
        }
        return j6;
    }

    @Override // d5.g
    public final /* bridge */ /* synthetic */ g r(int i6, byte[] bArr) {
        N(bArr, 0, i6);
        return this;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        r rVar = this.f21219k;
        if (rVar == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), rVar.f21248c - rVar.f21247b);
        byteBuffer.put(rVar.f21246a, rVar.f21247b, min);
        int i6 = rVar.f21247b + min;
        rVar.f21247b = i6;
        this.f21220l -= min;
        if (i6 == rVar.f21248c) {
            this.f21219k = rVar.a();
            s.a(rVar);
        }
        return min;
    }

    @Override // d5.g
    public final g s(String str) {
        S(str, 0, str.length());
        return this;
    }

    @Override // d5.u
    public final void t(f fVar, long j6) {
        r rVar;
        r b2;
        int i6;
        if (fVar != null) {
            if (fVar != this) {
                y.a(fVar.f21220l, 0L, j6);
                while (j6 > 0) {
                    r rVar2 = fVar.f21219k;
                    int i7 = rVar2.f21248c - rVar2.f21247b;
                    int i8 = 0;
                    if (j6 < i7) {
                        r rVar3 = this.f21219k;
                        if (rVar3 != null) {
                            rVar = rVar3.g;
                        } else {
                            rVar = null;
                        }
                        if (rVar != null && rVar.e) {
                            long j7 = rVar.f21248c + j6;
                            if (rVar.f21249d) {
                                i6 = 0;
                            } else {
                                i6 = rVar.f21247b;
                            }
                            if (j7 - i6 <= 8192) {
                                rVar2.d(rVar, (int) j6);
                                fVar.f21220l -= j6;
                                this.f21220l += j6;
                                return;
                            }
                        }
                        int i9 = (int) j6;
                        if (i9 > 0 && i9 <= i7) {
                            if (i9 >= 1024) {
                                b2 = rVar2.c();
                            } else {
                                b2 = s.b();
                                System.arraycopy(rVar2.f21246a, rVar2.f21247b, b2.f21246a, 0, i9);
                            }
                            b2.f21248c = b2.f21247b + i9;
                            rVar2.f21247b += i9;
                            rVar2.g.b(b2);
                            fVar.f21219k = b2;
                        } else {
                            throw new IllegalArgumentException();
                        }
                    }
                    r rVar4 = fVar.f21219k;
                    long j8 = rVar4.f21248c - rVar4.f21247b;
                    fVar.f21219k = rVar4.a();
                    r rVar5 = this.f21219k;
                    if (rVar5 == null) {
                        this.f21219k = rVar4;
                        rVar4.g = rVar4;
                        rVar4.f21250f = rVar4;
                    } else {
                        rVar5.g.b(rVar4);
                        r rVar6 = rVar4.g;
                        if (rVar6 != rVar4) {
                            if (rVar6.e) {
                                int i10 = rVar4.f21248c - rVar4.f21247b;
                                int i11 = 8192 - rVar6.f21248c;
                                if (!rVar6.f21249d) {
                                    i8 = rVar6.f21247b;
                                }
                                if (i10 <= i11 + i8) {
                                    rVar4.d(rVar6, i10);
                                    rVar4.a();
                                    s.a(rVar4);
                                }
                            }
                        } else {
                            throw new IllegalStateException();
                        }
                    }
                    fVar.f21220l -= j8;
                    this.f21220l += j8;
                    j6 -= j8;
                }
                return;
            }
            throw new IllegalArgumentException("source == this");
        }
        throw new IllegalArgumentException("source == null");
    }

    public final String toString() {
        i tVar;
        long j6 = this.f21220l;
        if (j6 <= 2147483647L) {
            int i6 = (int) j6;
            if (i6 == 0) {
                tVar = i.f21222o;
            } else {
                tVar = new t(this, i6);
            }
            return tVar.toString();
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.f21220l);
    }

    @Override // d5.g
    public final /* bridge */ /* synthetic */ g u(long j6) {
        P(j6);
        return this;
    }

    @Override // d5.h
    public final InputStream w() {
        return new e(this, 0);
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        if (byteBuffer != null) {
            int remaining = byteBuffer.remaining();
            int i6 = remaining;
            while (i6 > 0) {
                r M5 = M(1);
                int min = Math.min(i6, 8192 - M5.f21248c);
                byteBuffer.get(M5.f21246a, M5.f21248c, min);
                i6 -= min;
                M5.f21248c += min;
            }
            this.f21220l += remaining;
            return remaining;
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // d5.h
    public final int x(o oVar) {
        int K5 = K(oVar, false);
        if (K5 == -1) {
            return -1;
        }
        try {
            L(oVar.f21238k[K5].i());
            return K5;
        } catch (EOFException unused) {
            throw new AssertionError();
        }
    }

    public final long y() {
        long j6 = this.f21220l;
        if (j6 == 0) {
            return 0L;
        }
        r rVar = this.f21219k.g;
        if (rVar.f21248c < 8192 && rVar.e) {
            return j6 - (r3 - rVar.f21247b);
        }
        return j6;
    }

    public final boolean z() {
        if (this.f21220l == 0) {
            return true;
        }
        return false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, d5.u
    public final void close() {
    }

    @Override // d5.g
    public final f d() {
        return this;
    }

    @Override // d5.u, java.io.Flushable
    public final void flush() {
    }
}
