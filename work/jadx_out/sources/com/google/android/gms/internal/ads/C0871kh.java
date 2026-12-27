package com.google.android.gms.internal.ads;

import a2.C0162a;
import android.os.SystemClock;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.google.android.gms.internal.ads.kh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0871kh implements InterfaceC1487yi, Vh {

    /* renamed from: k, reason: collision with root package name */
    public final C0162a f12809k;

    /* renamed from: l, reason: collision with root package name */
    public final C0959mh f12810l;

    /* renamed from: m, reason: collision with root package name */
    public final Iq f12811m;

    /* renamed from: n, reason: collision with root package name */
    public final String f12812n;

    public C0871kh(C0162a c0162a, C0959mh c0959mh, Iq iq, String str) {
        this.f12809k = c0162a;
        this.f12810l = c0959mh;
        this.f12811m = iq;
        this.f12812n = str;
    }

    @Override // com.google.android.gms.internal.ads.Vh
    public final void a0() {
        String str = this.f12811m.f8778f;
        this.f12809k.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        C0959mh c0959mh = this.f12810l;
        ConcurrentHashMap concurrentHashMap = c0959mh.f13142c;
        String str2 = this.f12812n;
        Long l2 = (Long) concurrentHashMap.get(str2);
        if (l2 == null) {
            return;
        }
        concurrentHashMap.remove(str2);
        c0959mh.f13143d.put(str, Long.valueOf(elapsedRealtime - l2.longValue()));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1487yi
    public final void f() {
        this.f12809k.getClass();
        this.f12810l.f13142c.put(this.f12812n, Long.valueOf(SystemClock.elapsedRealtime()));
    }
}
