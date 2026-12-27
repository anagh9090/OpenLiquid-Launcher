package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;

/* loaded from: classes.dex */
public final class Lp implements Fp {

    /* renamed from: a, reason: collision with root package name */
    public final String f9244a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9245b;

    /* renamed from: c, reason: collision with root package name */
    public final int f9246c;

    /* renamed from: d, reason: collision with root package name */
    public final int f9247d;
    public final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public final int f9248f;

    public Lp(String str, int i6, int i7, int i8, boolean z5, int i9) {
        this.f9244a = str;
        this.f9245b = i6;
        this.f9246c = i7;
        this.f9247d = i8;
        this.e = z5;
        this.f9248f = i9;
    }

    @Override // com.google.android.gms.internal.ads.Fp
    public final void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        boolean z5 = true;
        K.V(bundle, "carrier", this.f9244a, !TextUtils.isEmpty(r0));
        int i6 = this.f9245b;
        if (i6 == -2) {
            z5 = false;
        }
        if (z5) {
            bundle.putInt("cnt", i6);
        }
        bundle.putInt("gnt", this.f9246c);
        bundle.putInt("pt", this.f9247d);
        Bundle g = K.g("device", bundle);
        bundle.putBundle("device", g);
        Bundle g5 = K.g("network", g);
        g.putBundle("network", g5);
        g5.putInt("active_network_state", this.f9248f);
        g5.putBoolean("active_network_metered", this.e);
    }
}
