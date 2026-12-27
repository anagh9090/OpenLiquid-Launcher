package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: com.google.android.gms.internal.ads.rr, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1188rr {

    /* renamed from: d, reason: collision with root package name */
    public static final Tv f14022d = Tv.f10353l;

    /* renamed from: a, reason: collision with root package name */
    public final C0250Ad f14023a;

    /* renamed from: b, reason: collision with root package name */
    public final ScheduledExecutorService f14024b;

    /* renamed from: c, reason: collision with root package name */
    public final C1145qr f14025c;

    public C1188rr(C0250Ad c0250Ad, ScheduledExecutorService scheduledExecutorService, C1145qr c1145qr) {
        this.f14023a = c0250Ad;
        this.f14024b = scheduledExecutorService;
        this.f14025c = c1145qr;
    }

    public final Qq a(EnumC1057or enumC1057or, W2.a... aVarArr) {
        return new Qq(this, enumC1057or, Arrays.asList(aVarArr), 28);
    }

    public final C0679g6 b(W2.a aVar, Object obj) {
        return new C0679g6(this, obj, null, aVar, Collections.singletonList(aVar), aVar);
    }
}
