package com.google.android.gms.internal.ads;

import android.os.SystemClock;

/* loaded from: classes.dex */
public final class CD implements InterfaceC0816jD {

    /* renamed from: k, reason: collision with root package name */
    public boolean f7450k;

    /* renamed from: l, reason: collision with root package name */
    public long f7451l;

    /* renamed from: m, reason: collision with root package name */
    public long f7452m;

    /* renamed from: n, reason: collision with root package name */
    public C0398Ya f7453n;

    public final void a(long j6) {
        this.f7451l = j6;
        if (this.f7450k) {
            this.f7452m = SystemClock.elapsedRealtime();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0816jD
    public final long b() {
        long j6 = this.f7451l;
        if (this.f7450k) {
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.f7452m;
            if (this.f7453n.f11040a == 1.0f) {
                return AbstractC1230sp.u(elapsedRealtime) + j6;
            }
            return (elapsedRealtime * r4.f11042c) + j6;
        }
        return j6;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0816jD
    public final void c(C0398Ya c0398Ya) {
        if (this.f7450k) {
            a(b());
        }
        this.f7453n = c0398Ya;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0816jD
    public final C0398Ya f() {
        return this.f7453n;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0816jD
    public final /* synthetic */ boolean i() {
        throw null;
    }
}
