package com.google.android.gms.internal.ads;

import android.net.Uri;

/* renamed from: com.google.android.gms.internal.ads.gs, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0708gs extends Jr {

    /* renamed from: o, reason: collision with root package name */
    public Uri f12293o;

    /* renamed from: p, reason: collision with root package name */
    public byte[] f12294p;

    /* renamed from: q, reason: collision with root package name */
    public int f12295q;

    /* renamed from: r, reason: collision with root package name */
    public int f12296r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f12297s;

    /* renamed from: t, reason: collision with root package name */
    public final Yi f12298t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0708gs(byte[] bArr) {
        super(false);
        Yi yi = new Yi(27, bArr);
        this.f12298t = yi;
        K.M(bArr.length > 0);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final long d(C1455xu c1455xu) {
        h(c1455xu);
        this.f12293o = c1455xu.f15463a;
        byte[] bArr = (byte[]) this.f12298t.f11062l;
        this.f12294p = bArr;
        int length = bArr.length;
        long j6 = length;
        long j7 = c1455xu.f15465c;
        if (j7 <= j6) {
            int i6 = (int) j7;
            this.f12295q = i6;
            int i7 = length - i6;
            this.f12296r = i7;
            long j8 = c1455xu.f15466d;
            if (j8 != -1) {
                this.f12296r = (int) Math.min(i7, j8);
            }
            this.f12297s = true;
            k(c1455xu);
            if (j8 != -1) {
                return j8;
            }
            return this.f12296r;
        }
        throw new C1059ot();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0469bE
    public final int e(byte[] bArr, int i6, int i7) {
        if (i7 == 0) {
            return 0;
        }
        int i8 = this.f12296r;
        if (i8 == 0) {
            return -1;
        }
        int min = Math.min(i7, i8);
        byte[] bArr2 = this.f12294p;
        K.w(bArr2);
        System.arraycopy(bArr2, this.f12295q, bArr, i6, min);
        this.f12295q += min;
        this.f12296r -= min;
        y(min);
        return min;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final Uri f() {
        return this.f12293o;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final void j() {
        if (this.f12297s) {
            this.f12297s = false;
            g();
        }
        this.f12293o = null;
        this.f12294p = null;
    }
}
