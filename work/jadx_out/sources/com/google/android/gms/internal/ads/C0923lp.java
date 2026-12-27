package com.google.android.gms.internal.ads;

import a2.C0162a;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.google.android.gms.internal.ads.lp, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0923lp implements Gp {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f13025a = new AtomicReference();

    /* renamed from: b, reason: collision with root package name */
    public final C0162a f13026b;

    /* renamed from: c, reason: collision with root package name */
    public final Gp f13027c;

    /* renamed from: d, reason: collision with root package name */
    public final long f13028d;

    public C0923lp(Gp gp, long j6, C0162a c0162a) {
        this.f13026b = c0162a;
        this.f13027c = gp;
        this.f13028d = j6;
    }

    @Override // com.google.android.gms.internal.ads.Gp
    public final int b() {
        return this.f13027c.b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0017, code lost:
    
        if (r1.f12843b < android.os.SystemClock.elapsedRealtime()) goto L6;
     */
    @Override // com.google.android.gms.internal.ads.Gp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final W2.a e() {
        AtomicReference atomicReference = this.f13025a;
        C0879kp c0879kp = (C0879kp) atomicReference.get();
        if (c0879kp != null) {
            c0879kp.f12844c.getClass();
        }
        c0879kp = new C0879kp(this.f13027c.e(), this.f13028d, this.f13026b);
        atomicReference.set(c0879kp);
        return c0879kp.f12842a;
    }
}
