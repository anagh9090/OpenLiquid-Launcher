package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0542d0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11679a;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f11680b;

    /* renamed from: c, reason: collision with root package name */
    public int f11681c;

    /* renamed from: d, reason: collision with root package name */
    public int f11682d;
    public int e;

    public C0542d0(int i6, byte[] bArr) {
        this.f11679a = 1;
        this.f11680b = bArr;
        this.e = i6;
    }

    public int a() {
        return ((this.e - this.f11681c) * 8) - this.f11682d;
    }

    public int b(int i6) {
        int i7;
        int i8;
        byte[] bArr;
        this.e += i6;
        int i9 = 0;
        while (true) {
            i7 = this.e;
            i8 = 2;
            bArr = this.f11680b;
            if (i7 <= 8) {
                break;
            }
            int i10 = i7 - 8;
            this.e = i10;
            int i11 = this.f11682d;
            i9 |= (bArr[i11] & 255) << i10;
            if (true != p(i11 + 1)) {
                i8 = 1;
            }
            this.f11682d = i11 + i8;
        }
        int i12 = this.f11682d;
        int i13 = i9 | ((bArr[i12] & 255) >> (8 - i7));
        int i14 = 32 - i6;
        if (i7 == 8) {
            this.e = 0;
            if (true != p(i12 + 1)) {
                i8 = 1;
            }
            this.f11682d = i12 + i8;
        }
        int i15 = ((-1) >>> i14) & i13;
        n();
        return i15;
    }

    public int c() {
        boolean z5;
        switch (this.f11679a) {
            case 1:
                if (this.f11682d == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                K.W(z5);
                return this.f11681c;
            default:
                int m5 = m();
                int i6 = m5 % 2;
                int i7 = 1;
                int i8 = m5 + 1;
                if (i6 == 0) {
                    i7 = -1;
                }
                return (i8 / 2) * i7;
        }
    }

    public int d(int i6) {
        int i7 = this.f11682d;
        int i8 = i7 + 1;
        int min = Math.min(i6, 8 - this.e);
        byte[] bArr = this.f11680b;
        int i9 = ((bArr[i7] & 255) >> this.e) & (255 >> (8 - min));
        while (min < i6) {
            i9 |= (bArr[i8] & 255) << min;
            min += 8;
            i8++;
        }
        int i10 = i9 & ((-1) >>> (32 - i6));
        e(i6);
        return i10;
    }

    public void e(int i6) {
        int i7;
        int i8 = i6 / 8;
        int i9 = this.f11682d + i8;
        this.f11682d = i9;
        int i10 = (i6 - (i8 * 8)) + this.e;
        this.e = i10;
        if (i10 > 7) {
            i9++;
            this.f11682d = i9;
            i10 -= 8;
            this.e = i10;
        }
        boolean z5 = false;
        if (i9 >= 0 && (i9 < (i7 = this.f11681c) || (i9 == i7 && i10 == 0))) {
            z5 = true;
        }
        K.W(z5);
    }

    public int f(int i6) {
        int i7;
        if (i6 == 0) {
            return 0;
        }
        this.f11682d += i6;
        int i8 = 0;
        while (true) {
            i7 = this.f11682d;
            if (i7 <= 8) {
                break;
            }
            int i9 = i7 - 8;
            this.f11682d = i9;
            byte[] bArr = this.f11680b;
            int i10 = this.f11681c;
            this.f11681c = i10 + 1;
            i8 |= (bArr[i10] & 255) << i9;
        }
        byte[] bArr2 = this.f11680b;
        int i11 = this.f11681c;
        int i12 = i8 | ((bArr2[i11] & 255) >> (8 - i7));
        int i13 = 32 - i6;
        if (i7 == 8) {
            this.f11682d = 0;
            this.f11681c = i11 + 1;
        }
        int i14 = ((-1) >>> i13) & i12;
        w();
        return i14;
    }

    public void g() {
        int i6 = 1;
        int i7 = this.e + 1;
        this.e = i7;
        if (i7 == 8) {
            this.e = 0;
            int i8 = this.f11682d;
            if (true == p(i8 + 1)) {
                i6 = 2;
            }
            this.f11682d = i8 + i6;
        }
        n();
    }

    public boolean h() {
        int i6 = (this.f11680b[this.f11682d] & 255) >> this.e;
        e(1);
        if (1 == (i6 & 1)) {
            return true;
        }
        return false;
    }

    public long i(int i6) {
        if (i6 <= 32) {
            int f6 = f(i6);
            int i7 = AbstractC1230sp.f14158a;
            return 4294967295L & f6;
        }
        int f7 = f(i6 - 32);
        int f8 = f(32);
        int i8 = AbstractC1230sp.f14158a;
        return (4294967295L & f8) | ((f7 & 4294967295L) << 32);
    }

    public void j(int i6) {
        int i7 = this.f11682d;
        int i8 = i6 / 8;
        int i9 = i7 + i8;
        this.f11682d = i9;
        int i10 = (i6 - (i8 * 8)) + this.e;
        this.e = i10;
        if (i10 > 7) {
            this.f11682d = i9 + 1;
            this.e = i10 - 8;
        }
        while (true) {
            i7++;
            if (i7 <= this.f11682d) {
                if (p(i7)) {
                    this.f11682d++;
                    i7 += 2;
                }
            } else {
                n();
                return;
            }
        }
    }

    public void k() {
        if (this.f11682d == 0) {
            return;
        }
        this.f11682d = 0;
        this.f11681c++;
        w();
    }

    public boolean l() {
        int i6 = this.f11680b[this.f11682d] & (128 >> this.e);
        g();
        if (i6 != 0) {
            return true;
        }
        return false;
    }

    public int m() {
        int i6 = 0;
        int i7 = 0;
        while (!l()) {
            i7++;
        }
        int i8 = 1 << i7;
        if (i7 > 0) {
            i6 = b(i7);
        }
        return (i8 - 1) + i6;
    }

    public void n() {
        int i6;
        int i7 = this.f11682d;
        boolean z5 = false;
        if (i7 >= 0 && (i7 < (i6 = this.f11681c) || (i7 == i6 && this.e == 0))) {
            z5 = true;
        }
        K.W(z5);
    }

    public void o(int i6, byte[] bArr) {
        int i7;
        int i8 = 0;
        while (true) {
            i7 = i6 >> 3;
            if (i8 >= i7) {
                break;
            }
            byte[] bArr2 = this.f11680b;
            int i9 = this.f11681c;
            int i10 = i9 + 1;
            this.f11681c = i10;
            byte b2 = bArr2[i9];
            int i11 = this.f11682d;
            byte b6 = (byte) (b2 << i11);
            bArr[i8] = b6;
            bArr[i8] = (byte) (((bArr2[i10] & 255) >> (8 - i11)) | b6);
            i8++;
        }
        int i12 = i6 & 7;
        if (i12 == 0) {
            return;
        }
        byte b7 = (byte) (bArr[i7] & (255 >> i12));
        bArr[i7] = b7;
        int i13 = this.f11682d;
        if (i13 + i12 > 8) {
            byte[] bArr3 = this.f11680b;
            int i14 = this.f11681c;
            this.f11681c = i14 + 1;
            b7 = (byte) (b7 | ((bArr3[i14] & 255) << i13));
            bArr[i7] = b7;
            i13 -= 8;
        }
        int i15 = i13 + i12;
        this.f11682d = i15;
        byte[] bArr4 = this.f11680b;
        int i16 = this.f11681c;
        bArr[i7] = (byte) (((byte) (((255 & bArr4[i16]) >> (8 - i15)) << (8 - i12))) | b7);
        if (i15 == 8) {
            this.f11682d = 0;
            this.f11681c = i16 + 1;
        }
        w();
    }

    public boolean p(int i6) {
        if (i6 >= 2 && i6 < this.f11681c) {
            byte[] bArr = this.f11680b;
            if (bArr[i6] == 3 && bArr[i6 - 2] == 0 && bArr[i6 - 1] == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void q(C0660fo c0660fo) {
        byte[] bArr = c0660fo.f12171a;
        int i6 = c0660fo.f12173c;
        this.f11680b = bArr;
        this.f11681c = 0;
        this.f11682d = 0;
        this.e = i6;
        r(c0660fo.f12172b * 8);
    }

    public void r(int i6) {
        int i7 = i6 / 8;
        this.f11681c = i7;
        this.f11682d = i6 - (i7 * 8);
        w();
    }

    public void s() {
        int i6 = this.f11682d + 1;
        this.f11682d = i6;
        if (i6 == 8) {
            this.f11682d = 0;
            this.f11681c++;
        }
        w();
    }

    public void t(int i6) {
        int i7 = i6 / 8;
        int i8 = this.f11681c + i7;
        this.f11681c = i8;
        int i9 = (i6 - (i7 * 8)) + this.f11682d;
        this.f11682d = i9;
        if (i9 > 7) {
            this.f11681c = i8 + 1;
            this.f11682d = i9 - 8;
        }
        w();
    }

    public void u(int i6) {
        boolean z5;
        if (this.f11682d == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.W(z5);
        this.f11681c += i6;
        w();
    }

    public boolean v() {
        int i6 = this.f11680b[this.f11681c] & (128 >> this.f11682d);
        s();
        if (i6 != 0) {
            return true;
        }
        return false;
    }

    public void w() {
        int i6;
        int i7 = this.f11681c;
        boolean z5 = false;
        if (i7 >= 0 && (i7 < (i6 = this.e) || (i7 == i6 && this.f11682d == 0))) {
            z5 = true;
        }
        K.W(z5);
    }

    public C0542d0() {
        this.f11679a = 1;
        this.f11680b = AbstractC1230sp.f14162f;
    }

    public C0542d0(byte[] bArr) {
        this.f11679a = 0;
        this.f11680b = bArr;
        this.f11681c = bArr.length;
    }

    public C0542d0(byte[] bArr, int i6, int i7) {
        this.f11679a = 2;
        this.f11680b = bArr;
        this.f11682d = i6;
        this.f11681c = i7;
        this.e = 0;
        n();
    }
}
