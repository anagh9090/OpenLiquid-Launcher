package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.mF, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0950mF implements InterfaceC0447at {

    /* renamed from: k, reason: collision with root package name */
    public final InterfaceC0447at f13111k;

    /* renamed from: l, reason: collision with root package name */
    public final int f13112l;

    /* renamed from: m, reason: collision with root package name */
    public final GF f13113m;

    /* renamed from: n, reason: collision with root package name */
    public final byte[] f13114n;

    /* renamed from: o, reason: collision with root package name */
    public int f13115o;

    public C0950mF(InterfaceC0447at interfaceC0447at, int i6, GF gf) {
        boolean z5;
        if (i6 > 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.M(z5);
        this.f13111k = interfaceC0447at;
        this.f13112l = i6;
        this.f13113m = gf;
        this.f13114n = new byte[1];
        this.f13115o = i6;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final Map a() {
        return this.f13111k.a();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final void b(Vz vz) {
        vz.getClass();
        this.f13111k.b(vz);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final long d(C1455xu c1455xu) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0469bE
    public final int e(byte[] bArr, int i6, int i7) {
        long max;
        int i8 = this.f13115o;
        InterfaceC0447at interfaceC0447at = this.f13111k;
        if (i8 == 0) {
            byte[] bArr2 = this.f13114n;
            if (interfaceC0447at.e(bArr2, 0, 1) != -1) {
                int i9 = (bArr2[0] & 255) << 4;
                if (i9 != 0) {
                    byte[] bArr3 = new byte[i9];
                    int i10 = i9;
                    int i11 = 0;
                    while (i10 > 0) {
                        int e = interfaceC0447at.e(bArr3, i11, i10);
                        if (e != -1) {
                            i11 += e;
                            i10 -= e;
                        }
                    }
                    while (i9 > 0) {
                        int i12 = i9 - 1;
                        if (bArr3[i12] != 0) {
                            break;
                        }
                        i9 = i12;
                    }
                    if (i9 > 0) {
                        C0660fo c0660fo = new C0660fo(i9, bArr3);
                        GF gf = this.f13113m;
                        if (!gf.f8326l) {
                            max = gf.f8323i;
                        } else {
                            max = Math.max(gf.f8327m.s(true), gf.f8323i);
                        }
                        long j6 = max;
                        int n2 = c0660fo.n();
                        OF of = gf.f8325k;
                        of.getClass();
                        of.a(c0660fo, n2, 0);
                        of.e(j6, 1, n2, 0, null);
                        gf.f8326l = true;
                    }
                }
                i8 = this.f13112l;
                this.f13115o = i8;
            }
            return -1;
        }
        int e4 = interfaceC0447at.e(bArr, i6, Math.min(i8, i7));
        if (e4 != -1) {
            this.f13115o -= e4;
        }
        return e4;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final Uri f() {
        return this.f13111k.f();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final void j() {
        throw new UnsupportedOperationException();
    }
}
