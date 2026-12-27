package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* renamed from: com.google.android.gms.internal.ads.ip, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0792ip implements Fp {

    /* renamed from: a, reason: collision with root package name */
    public final double f12550a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f12551b;

    public C0792ip(double d6, boolean z5) {
        this.f12550a = d6;
        this.f12551b = z5;
    }

    @Override // com.google.android.gms.internal.ads.Fp
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        Bundle g = K.g("device", bundle);
        bundle.putBundle("device", g);
        Bundle g5 = K.g("battery", g);
        g.putBundle("battery", g5);
        g5.putBoolean("is_charging", this.f12551b);
        g5.putDouble("battery_level", this.f12550a);
    }
}
