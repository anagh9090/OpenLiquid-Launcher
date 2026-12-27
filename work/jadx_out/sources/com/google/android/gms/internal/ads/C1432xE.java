package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* renamed from: com.google.android.gms.internal.ads.xE, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1432xE extends AbstractC0915lh {

    /* renamed from: i, reason: collision with root package name */
    public int f15288i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f15289j;

    /* renamed from: k, reason: collision with root package name */
    public int f15290k;

    /* renamed from: l, reason: collision with root package name */
    public long f15291l;

    /* renamed from: m, reason: collision with root package name */
    public int f15292m;

    /* renamed from: n, reason: collision with root package name */
    public byte[] f15293n;

    /* renamed from: o, reason: collision with root package name */
    public int f15294o;

    /* renamed from: p, reason: collision with root package name */
    public int f15295p;

    /* renamed from: q, reason: collision with root package name */
    public byte[] f15296q;

    @Override // com.google.android.gms.internal.ads.InterfaceC0609eh
    public final void b(ByteBuffer byteBuffer) {
        boolean z5;
        int limit;
        int i6;
        boolean z6;
        int position;
        while (byteBuffer.hasRemaining() && !this.g.hasRemaining()) {
            boolean z7 = true;
            if (this.f15290k != 0) {
                if (this.f15294o < this.f15293n.length) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                K.W(z5);
                int limit2 = byteBuffer.limit();
                int position2 = byteBuffer.position() + 1;
                while (true) {
                    if (position2 < byteBuffer.limit()) {
                        if (Math.abs((byteBuffer.get(position2) << 8) | (byteBuffer.get(position2 - 1) & 255)) > 1024) {
                            int i7 = this.f15288i;
                            limit = (position2 / i7) * i7;
                            break;
                        }
                        position2 += 2;
                    } else {
                        limit = byteBuffer.limit();
                        break;
                    }
                }
                int position3 = limit - byteBuffer.position();
                int i8 = this.f15294o;
                int i9 = this.f15295p;
                int i10 = i8 + i9;
                int length = this.f15293n.length;
                if (i10 < length) {
                    i6 = length - i10;
                } else {
                    i10 = i9 - (length - i8);
                    i6 = i8 - i10;
                }
                int min = Math.min(position3, i6);
                byteBuffer.limit(byteBuffer.position() + min);
                byteBuffer.get(this.f15293n, i10, min);
                int i11 = this.f15295p + min;
                this.f15295p = i11;
                if (i11 <= this.f15293n.length) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                K.W(z6);
                if (limit >= limit2 || position3 >= i6) {
                    z7 = false;
                }
                o(z7);
                if (z7) {
                    this.f15290k = 0;
                    this.f15292m = 0;
                }
                byteBuffer.limit(limit2);
            } else {
                int limit3 = byteBuffer.limit();
                byteBuffer.limit(Math.min(limit3, byteBuffer.position() + this.f15293n.length));
                int limit4 = byteBuffer.limit() - 1;
                while (true) {
                    if (limit4 >= byteBuffer.position()) {
                        if (Math.abs((byteBuffer.get(limit4) << 8) | (byteBuffer.get(limit4 - 1) & 255)) > 1024) {
                            int i12 = this.f15288i;
                            position = ((limit4 / i12) * i12) + i12;
                            break;
                        }
                        limit4 -= 2;
                    } else {
                        position = byteBuffer.position();
                        break;
                    }
                }
                if (position == byteBuffer.position()) {
                    this.f15290k = 1;
                } else {
                    byteBuffer.limit(Math.min(position, byteBuffer.capacity()));
                    i(byteBuffer.remaining()).put(byteBuffer).flip();
                }
                byteBuffer.limit(limit3);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0915lh
    public final Ig d(Ig ig) {
        if (ig.f8740c == 2) {
            if (ig.f8738a == -1) {
                return Ig.e;
            }
            return ig;
        }
        throw new Vg(ig);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0915lh, com.google.android.gms.internal.ads.InterfaceC0609eh
    public final boolean h() {
        if (super.h() && this.f15289j) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0915lh
    public final void k() {
        if (h()) {
            int i6 = this.f12967b.f8739b;
            int i7 = i6 + i6;
            this.f15288i = i7;
            int i8 = ((((int) ((100000 * r0.f8738a) / 1000000)) / 2) / i7) * i7;
            int i9 = i8 + i8;
            if (this.f15293n.length != i9) {
                this.f15293n = new byte[i9];
                this.f15296q = new byte[i9];
            }
        }
        this.f15290k = 0;
        this.f15291l = 0L;
        this.f15292m = 0;
        this.f15294o = 0;
        this.f15295p = 0;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0915lh
    public final void l() {
        if (this.f15295p > 0) {
            o(true);
            this.f15292m = 0;
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0915lh
    public final void m() {
        this.f15289j = false;
        byte[] bArr = AbstractC1230sp.f14162f;
        this.f15293n = bArr;
        this.f15296q = bArr;
    }

    public final int n(int i6) {
        boolean z5 = true;
        int length = ((((int) ((2000000 * this.f12967b.f8738a) / 1000000)) - this.f15292m) * this.f15288i) - (this.f15293n.length >> 1);
        if (length < 0) {
            z5 = false;
        }
        K.W(z5);
        int min = (int) Math.min((i6 * 0.2f) + 0.5f, length);
        int i7 = this.f15288i;
        return (min / i7) * i7;
    }

    public final void o(boolean z5) {
        int i6;
        int i7;
        boolean z6;
        boolean z7;
        int i8 = this.f15295p;
        int length = this.f15293n.length;
        boolean z8 = true;
        if (i8 != length) {
            if (z5) {
                z5 = true;
            } else {
                return;
            }
        }
        if (this.f15292m == 0) {
            if (z5) {
                p(i8, 3);
                i7 = i8;
            } else {
                if (i8 >= (length >> 1)) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                K.W(z7);
                i7 = this.f15293n.length >> 1;
                p(i7, 0);
            }
            i6 = i7;
        } else {
            int i9 = length >> 1;
            int i10 = i8 - i9;
            if (z5) {
                int n2 = n(i10) + (this.f15293n.length >> 1);
                p(n2, 2);
                int i11 = i9 + i10;
                i6 = n2;
                i7 = i11;
            } else {
                int n5 = n(i10);
                p(n5, 1);
                i6 = n5;
                i7 = i10;
            }
        }
        if (i7 % this.f15288i == 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        String j6 = Up.j(i7, "bytesConsumed is not aligned to frame size: %s");
        if (z6) {
            if (i8 < i6) {
                z8 = false;
            }
            K.W(z8);
            this.f15295p -= i7;
            int i12 = this.f15294o + i7;
            this.f15294o = i12;
            this.f15294o = i12 % this.f15293n.length;
            this.f15292m = (i6 / this.f15288i) + this.f15292m;
            this.f15291l += (i7 - i6) / r2;
            return;
        }
        throw new IllegalStateException(j6);
    }

    public final void p(int i6, int i7) {
        boolean z5;
        boolean z6;
        boolean z7;
        int i8;
        if (i6 == 0) {
            return;
        }
        boolean z8 = true;
        if (this.f15295p >= i6) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.M(z5);
        if (i7 == 2) {
            int i9 = this.f15294o;
            int i10 = this.f15295p;
            int i11 = i9 + i10;
            byte[] bArr = this.f15293n;
            int length = bArr.length;
            if (i11 <= length) {
                System.arraycopy(bArr, i11 - i6, this.f15296q, 0, i6);
            } else {
                int i12 = i10 - (length - i9);
                if (i12 >= i6) {
                    System.arraycopy(bArr, i12 - i6, this.f15296q, 0, i6);
                } else {
                    int i13 = i6 - i12;
                    System.arraycopy(bArr, length - i13, this.f15296q, 0, i13);
                    System.arraycopy(this.f15293n, 0, this.f15296q, i13, i12);
                }
            }
        } else {
            int i14 = this.f15294o;
            int i15 = i14 + i6;
            byte[] bArr2 = this.f15293n;
            int length2 = bArr2.length;
            if (i15 <= length2) {
                System.arraycopy(bArr2, i14, this.f15296q, 0, i6);
            } else {
                int i16 = length2 - i14;
                System.arraycopy(bArr2, i14, this.f15296q, 0, i16);
                System.arraycopy(this.f15293n, 0, this.f15296q, i16, i6 - i16);
            }
        }
        if (i6 % this.f15288i == 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        K.S("sizeToOutput is not aligned to frame size: " + i6, z6);
        if (this.f15294o < this.f15293n.length) {
            z7 = true;
        } else {
            z7 = false;
        }
        K.W(z7);
        byte[] bArr3 = this.f15296q;
        int i17 = i6 % this.f15288i;
        String j6 = Up.j(i6, "byteOutput size is not aligned to frame size ");
        if (i17 != 0) {
            z8 = false;
        }
        K.S(j6, z8);
        if (i7 != 3) {
            for (int i18 = 0; i18 < i6; i18 += 2) {
                int i19 = i18 + 1;
                int i20 = (bArr3[i19] << 8) | (bArr3[i18] & 255);
                if (i7 == 0) {
                    i8 = ((((i18 * 1000) / (i6 - 1)) * (-90)) / 1000) + 100;
                } else {
                    i8 = 10;
                    if (i7 == 2) {
                        i8 = 10 + (((90000 * i18) / (i6 - 1)) / 1000);
                    }
                }
                int i21 = (i20 * i8) / 100;
                if (i21 >= 32767) {
                    bArr3[i18] = -1;
                    bArr3[i19] = Byte.MAX_VALUE;
                } else if (i21 <= -32768) {
                    bArr3[i18] = 0;
                    bArr3[i19] = Byte.MIN_VALUE;
                } else {
                    bArr3[i18] = (byte) (i21 & 255);
                    bArr3[i19] = (byte) (i21 >> 8);
                }
            }
        }
        i(i6).put(bArr3, 0, i6).flip();
    }
}
