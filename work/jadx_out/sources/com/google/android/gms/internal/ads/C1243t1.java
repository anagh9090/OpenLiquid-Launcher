package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.t1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1243t1 implements InterfaceC1155r1 {

    /* renamed from: k, reason: collision with root package name */
    public final int f14187k;

    /* renamed from: l, reason: collision with root package name */
    public final int f14188l;

    /* renamed from: m, reason: collision with root package name */
    public int f14189m;

    /* renamed from: n, reason: collision with root package name */
    public int f14190n;

    /* renamed from: o, reason: collision with root package name */
    public final Object f14191o;

    public C1243t1(byte[] bArr, int i6, int i7, int i8, int i9, int i10) {
        this.f14187k = i7;
        this.f14188l = i8;
        this.f14189m = i9;
        this.f14190n = i10;
        this.f14191o = bArr;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1155r1
    public int b() {
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1155r1
    public int e() {
        return this.f14187k;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1155r1
    public int f() {
        C0660fo c0660fo = (C0660fo) this.f14191o;
        int i6 = this.f14188l;
        if (i6 == 8) {
            return c0660fo.u();
        }
        if (i6 == 16) {
            return c0660fo.y();
        }
        int i7 = this.f14189m;
        this.f14189m = i7 + 1;
        if (i7 % 2 == 0) {
            int u4 = c0660fo.u();
            this.f14190n = u4;
            return (u4 & 240) >> 4;
        }
        return this.f14190n & 15;
    }

    public C1243t1(C0980n1 c0980n1) {
        C0660fo c0660fo = c0980n1.f13214c;
        this.f14191o = c0660fo;
        c0660fo.i(12);
        this.f14188l = c0660fo.x() & 255;
        this.f14187k = c0660fo.x();
    }
}
