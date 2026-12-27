package com.google.android.gms.internal.ads;

import java.util.Collections;

/* loaded from: classes.dex */
public final class N {

    /* renamed from: a, reason: collision with root package name */
    public final int f9397a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9398b;

    /* renamed from: c, reason: collision with root package name */
    public final int f9399c;

    /* renamed from: d, reason: collision with root package name */
    public final int f9400d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final int f9401f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public final int f9402h;

    /* renamed from: i, reason: collision with root package name */
    public final int f9403i;

    /* renamed from: j, reason: collision with root package name */
    public final long f9404j;

    /* renamed from: k, reason: collision with root package name */
    public final C0339Ob f9405k;

    /* renamed from: l, reason: collision with root package name */
    public final C1471y9 f9406l;

    public N(int i6, int i7, int i8, int i9, int i10, int i11, int i12, long j6, C0339Ob c0339Ob, C1471y9 c1471y9) {
        this.f9397a = i6;
        this.f9398b = i7;
        this.f9399c = i8;
        this.f9400d = i9;
        this.e = i10;
        this.f9401f = d(i10);
        this.g = i11;
        this.f9402h = i12;
        this.f9403i = c(i12);
        this.f9404j = j6;
        this.f9405k = c0339Ob;
        this.f9406l = c1471y9;
    }

    public static int c(int i6) {
        if (i6 == 8) {
            return 1;
        }
        if (i6 == 12) {
            return 2;
        }
        if (i6 == 16) {
            return 4;
        }
        if (i6 != 20) {
            return i6 != 24 ? -1 : 6;
        }
        return 5;
    }

    public static int d(int i6) {
        switch (i6) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public final long a() {
        long j6 = this.f9404j;
        if (j6 == 0) {
            return -9223372036854775807L;
        }
        return (j6 * 1000000) / this.e;
    }

    public final A0 b(byte[] bArr, C1471y9 c1471y9) {
        bArr[4] = Byte.MIN_VALUE;
        C1471y9 c1471y92 = this.f9406l;
        if (c1471y92 != null) {
            c1471y9 = c1471y92.c(c1471y9);
        }
        S s4 = new S();
        s4.b("audio/flac");
        int i6 = this.f9400d;
        if (i6 <= 0) {
            i6 = -1;
        }
        s4.f10053m = i6;
        s4.f10065y = this.g;
        s4.f10066z = this.e;
        s4.f10037A = AbstractC1230sp.r(this.f9402h);
        s4.f10054n = Collections.singletonList(bArr);
        s4.f10050j = c1471y9;
        return new A0(s4);
    }

    public N(int i6, byte[] bArr) {
        C0542d0 c0542d0 = new C0542d0(bArr.length, bArr);
        c0542d0.r(i6 * 8);
        this.f9397a = c0542d0.f(16);
        this.f9398b = c0542d0.f(16);
        this.f9399c = c0542d0.f(24);
        this.f9400d = c0542d0.f(24);
        int f6 = c0542d0.f(20);
        this.e = f6;
        this.f9401f = d(f6);
        this.g = c0542d0.f(3) + 1;
        int f7 = c0542d0.f(5) + 1;
        this.f9402h = f7;
        this.f9403i = c(f7);
        this.f9404j = c0542d0.i(36);
        this.f9405k = null;
        this.f9406l = null;
    }
}
