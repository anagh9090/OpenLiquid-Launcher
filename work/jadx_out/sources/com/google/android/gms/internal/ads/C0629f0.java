package com.google.android.gms.internal.ads;

import f3.AbstractC1741b;
import f3.AbstractC1743d;
import f3.C1742c;
import java.io.IOException;
import java.io.Serializable;

/* renamed from: com.google.android.gms.internal.ads.f0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0629f0 {

    /* renamed from: a, reason: collision with root package name */
    public Serializable f12085a;

    /* renamed from: b, reason: collision with root package name */
    public int f12086b;

    /* renamed from: c, reason: collision with root package name */
    public int f12087c;

    /* renamed from: d, reason: collision with root package name */
    public int f12088d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f12089f;
    public int g;

    public byte[] a() {
        int g = g();
        int i6 = this.f12086b;
        int i7 = this.f12088d;
        if (g <= i6 - i7 && g > 0) {
            byte[] bArr = new byte[g];
            System.arraycopy((byte[]) this.f12085a, i7, bArr, 0, g);
            this.f12088d += g;
            return bArr;
        }
        if (g == 0) {
            return f3.e.f21365a;
        }
        return e(g);
    }

    public long b() {
        long j6 = 0;
        for (int i6 = 0; i6 < 64; i6 += 7) {
            j6 |= (r3 & Byte.MAX_VALUE) << i6;
            if ((d() & 128) == 0) {
                return j6;
            }
        }
        throw new IOException("CodedInputStream encountered a malformed varint.");
    }

    public void c(AbstractC1743d abstractC1743d) {
        int g = g();
        int i6 = this.g;
        if (i6 < 64) {
            if (g >= 0) {
                int i7 = g + this.f12088d;
                int i8 = this.f12089f;
                if (i7 <= i8) {
                    this.f12089f = i7;
                    int i9 = this.f12086b + this.f12087c;
                    this.f12086b = i9;
                    if (i9 > i7) {
                        int i10 = i9 - i7;
                        this.f12087c = i10;
                        this.f12086b = i9 - i10;
                    } else {
                        this.f12087c = 0;
                    }
                    this.g = i6 + 1;
                    abstractC1743d.b(this);
                    if (this.e == 0) {
                        this.g--;
                        this.f12089f = i8;
                        int i11 = this.f12086b + this.f12087c;
                        this.f12086b = i11;
                        if (i11 > i8) {
                            int i12 = i11 - i8;
                            this.f12087c = i12;
                            this.f12086b = i11 - i12;
                            return;
                        }
                        this.f12087c = 0;
                        return;
                    }
                    throw new IOException("Protocol message end-group tag did not match expected tag.");
                }
                throw C1742c.a();
            }
            throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
    }

    public byte d() {
        int i6 = this.f12088d;
        if (i6 != this.f12086b) {
            this.f12088d = i6 + 1;
            return ((byte[]) this.f12085a)[i6];
        }
        throw C1742c.a();
    }

    public byte[] e(int i6) {
        if (i6 >= 0) {
            int i7 = this.f12088d;
            int i8 = i7 + i6;
            int i9 = this.f12089f;
            if (i8 <= i9) {
                if (i6 <= this.f12086b - i7) {
                    byte[] bArr = new byte[i6];
                    System.arraycopy((byte[]) this.f12085a, i7, bArr, 0, i6);
                    this.f12088d += i6;
                    return bArr;
                }
                throw C1742c.a();
            }
            k(i9 - i7);
            throw C1742c.a();
        }
        throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public int f() {
        return (d() & 255) | ((d() & 255) << 8) | ((d() & 255) << 16) | ((d() & 255) << 24);
    }

    public int g() {
        int i6;
        byte d6 = d();
        if (d6 >= 0) {
            return d6;
        }
        int i7 = d6 & Byte.MAX_VALUE;
        byte d7 = d();
        if (d7 >= 0) {
            i6 = d7 << 7;
        } else {
            i7 |= (d7 & Byte.MAX_VALUE) << 7;
            byte d8 = d();
            if (d8 >= 0) {
                i6 = d8 << 14;
            } else {
                i7 |= (d8 & Byte.MAX_VALUE) << 14;
                byte d9 = d();
                if (d9 >= 0) {
                    i6 = d9 << 21;
                } else {
                    int i8 = i7 | ((d9 & Byte.MAX_VALUE) << 21);
                    byte d10 = d();
                    int i9 = i8 | (d10 << 28);
                    if (d10 < 0) {
                        for (int i10 = 0; i10 < 5; i10++) {
                            if (d() < 0) {
                            }
                        }
                        throw new IOException("CodedInputStream encountered a malformed varint.");
                    }
                    return i9;
                }
            }
        }
        return i7 | i6;
    }

    public String h() {
        int g = g();
        int i6 = this.f12086b;
        int i7 = this.f12088d;
        if (g <= i6 - i7 && g > 0) {
            String str = new String((byte[]) this.f12085a, i7, g, AbstractC1741b.f21362a);
            this.f12088d += g;
            return str;
        }
        return new String(e(g), AbstractC1741b.f21362a);
    }

    public int i() {
        if (this.f12088d == this.f12086b) {
            this.e = 0;
            return 0;
        }
        int g = g();
        this.e = g;
        if (g != 0) {
            return g;
        }
        throw new IOException("Protocol message contained an invalid tag (zero).");
    }

    public boolean j(int i6) {
        int i7;
        int i8 = i6 & 7;
        if (i8 != 0) {
            if (i8 != 1) {
                if (i8 != 2) {
                    if (i8 != 3) {
                        if (i8 != 4) {
                            if (i8 == 5) {
                                f();
                                return true;
                            }
                            throw new IOException("Protocol message tag had invalid wire type.");
                        }
                        return false;
                    }
                    do {
                        i7 = i();
                        if (i7 == 0) {
                            break;
                        }
                    } while (j(i7));
                    if (this.e == (((i6 >>> 3) << 3) | 4)) {
                        return true;
                    }
                    throw new IOException("Protocol message end-group tag did not match expected tag.");
                }
                k(g());
                return true;
            }
            d();
            d();
            d();
            d();
            d();
            d();
            d();
            d();
            return true;
        }
        g();
        return true;
    }

    public void k(int i6) {
        if (i6 >= 0) {
            int i7 = this.f12088d;
            int i8 = i7 + i6;
            int i9 = this.f12089f;
            if (i8 <= i9) {
                if (i6 <= this.f12086b - i7) {
                    this.f12088d = i8;
                    return;
                }
                throw C1742c.a();
            }
            k(i9 - i7);
            throw C1742c.a();
        }
        throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public boolean l(int i6) {
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        if ((i6 & (-2097152)) == -2097152 && (i7 = (i6 >>> 19) & 3) != 1 && (i8 = (i6 >>> 17) & 3) != 0 && (i9 = (i6 >>> 12) & 15) != 0 && i9 != 15 && (i10 = (i6 >>> 10) & 3) != 3) {
            int i13 = i9 - 1;
            this.f12086b = i7;
            this.f12085a = AbstractC0821jb.f12653d[3 - i8];
            int i14 = AbstractC0821jb.e[i10];
            this.f12088d = i14;
            int i15 = 2;
            if (i7 == 2) {
                i14 /= 2;
                this.f12088d = i14;
            } else if (i7 == 0) {
                i14 /= 4;
                this.f12088d = i14;
            }
            int i16 = (i6 >>> 9) & 1;
            int i17 = 1152;
            if (i8 != 1) {
                if (i8 != 2) {
                    i17 = 384;
                }
            } else if (i7 != 3) {
                i17 = 576;
            }
            this.g = i17;
            if (i8 == 3) {
                if (i7 == 3) {
                    i12 = AbstractC0821jb.f12654f[i13];
                } else {
                    i12 = AbstractC0821jb.g[i13];
                }
                this.f12089f = i12;
                this.f12087c = (((i12 * 12) / i14) + i16) * 4;
            } else {
                int i18 = 144;
                if (i7 == 3) {
                    if (i8 == 2) {
                        i11 = AbstractC0821jb.f12655h[i13];
                    } else {
                        i11 = AbstractC0821jb.f12656i[i13];
                    }
                    this.f12089f = i11;
                    this.f12087c = ((i11 * 144) / i14) + i16;
                } else {
                    int i19 = AbstractC0821jb.f12657j[i13];
                    this.f12089f = i19;
                    if (i8 == 1) {
                        i18 = 72;
                    }
                    this.f12087c = ((i18 * i19) / i14) + i16;
                }
            }
            if (((i6 >> 6) & 3) == 3) {
                i15 = 1;
            }
            this.e = i15;
            return true;
        }
        return false;
    }
}
