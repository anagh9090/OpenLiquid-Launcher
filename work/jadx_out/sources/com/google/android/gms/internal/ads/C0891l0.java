package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.l0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0891l0 {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0455b0 f12865a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12866b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12867c;

    /* renamed from: d, reason: collision with root package name */
    public final long f12868d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public int f12869f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public int f12870h;

    /* renamed from: i, reason: collision with root package name */
    public int f12871i;

    /* renamed from: j, reason: collision with root package name */
    public int f12872j;

    /* renamed from: k, reason: collision with root package name */
    public long[] f12873k;

    /* renamed from: l, reason: collision with root package name */
    public int[] f12874l;

    public C0891l0(int i6, int i7, long j6, int i8, InterfaceC0455b0 interfaceC0455b0) {
        int i9;
        int i10;
        i7 = i7 != 1 ? 2 : i7;
        this.f12868d = j6;
        this.e = i8;
        this.f12865a = interfaceC0455b0;
        if (i7 == 2) {
            i9 = 1667497984;
        } else {
            i9 = 1651965952;
        }
        int i11 = (((i6 % 10) + 48) << 8) | ((i6 / 10) + 48);
        this.f12866b = i9 | i11;
        if (i7 == 2) {
            i10 = i11 | 1650720768;
        } else {
            i10 = -1;
        }
        this.f12867c = i10;
        this.f12873k = new long[512];
        this.f12874l = new int[512];
    }

    public final U a(long j6) {
        int i6 = (int) (j6 / ((this.f12868d * 1) / this.e));
        int k5 = AbstractC1230sp.k(this.f12874l, i6, true, true);
        if (this.f12874l[k5] == i6) {
            W b2 = b(k5);
            return new U(b2, b2);
        }
        W b6 = b(k5);
        int i7 = k5 + 1;
        if (i7 < this.f12873k.length) {
            return new U(b6, b(i7));
        }
        return new U(b6, b6);
    }

    public final W b(int i6) {
        return new W(((this.f12868d * 1) / this.e) * this.f12874l[i6], this.f12873k[i6]);
    }
}
