package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.ze, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1527ze implements InterfaceC0447at {

    /* renamed from: k, reason: collision with root package name */
    public final C0708gs f15772k;

    /* renamed from: l, reason: collision with root package name */
    public final long f15773l;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC0447at f15774m;

    /* renamed from: n, reason: collision with root package name */
    public long f15775n;

    /* renamed from: o, reason: collision with root package name */
    public Uri f15776o;

    public C1527ze(C0708gs c0708gs, int i6, InterfaceC0447at interfaceC0447at) {
        this.f15772k = c0708gs;
        this.f15773l = i6;
        this.f15774m = interfaceC0447at;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final Map a() {
        return Nu.f9516q;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final void b(Vz vz) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final long d(C1455xu c1455xu) {
        C1455xu c1455xu2;
        long j6;
        long j7;
        this.f15776o = c1455xu.f15463a;
        C1455xu c1455xu3 = null;
        long j8 = c1455xu.f15466d;
        long j9 = c1455xu.f15465c;
        long j10 = this.f15773l;
        if (j9 >= j10) {
            c1455xu2 = null;
        } else {
            long j11 = j10 - j9;
            if (j8 != -1) {
                j11 = Math.min(j8, j11);
            }
            c1455xu2 = new C1455xu(c1455xu.f15463a, j9, j11);
        }
        long j12 = c1455xu.f15465c;
        if (j8 == -1 || j12 + j8 > j10) {
            long max = Math.max(j10, j12);
            if (j8 != -1) {
                j6 = Math.min(j8, (j12 + j8) - j10);
            } else {
                j6 = -1;
            }
            c1455xu3 = new C1455xu(c1455xu.f15463a, max, j6);
        }
        long j13 = 0;
        if (c1455xu2 != null) {
            j7 = this.f15772k.d(c1455xu2);
        } else {
            j7 = 0;
        }
        if (c1455xu3 != null) {
            j13 = this.f15774m.d(c1455xu3);
        }
        this.f15775n = j12;
        if (j7 == -1 || j13 == -1) {
            return -1L;
        }
        return j7 + j13;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0469bE
    public final int e(byte[] bArr, int i6, int i7) {
        int i8;
        long j6 = this.f15775n;
        long j7 = this.f15773l;
        if (j6 < j7) {
            int e = this.f15772k.e(bArr, i6, (int) Math.min(i7, j7 - j6));
            long j8 = this.f15775n + e;
            this.f15775n = j8;
            i8 = e;
            j6 = j8;
        } else {
            i8 = 0;
        }
        if (j6 >= j7) {
            int e4 = this.f15774m.e(bArr, i6 + i8, i7 - i8);
            int i9 = i8 + e4;
            this.f15775n += e4;
            return i9;
        }
        return i8;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final Uri f() {
        return this.f15776o;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final void j() {
        this.f15772k.j();
        this.f15774m.j();
    }
}
