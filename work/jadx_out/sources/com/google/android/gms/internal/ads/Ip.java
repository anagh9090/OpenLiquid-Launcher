package com.google.android.gms.internal.ads;

import B1.C0035p;
import android.os.Bundle;

/* loaded from: classes.dex */
public final class Ip implements Fp {

    /* renamed from: a, reason: collision with root package name */
    public final int f8772a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8773b;

    public Ip(int i6, int i7) {
        this.f8772a = i6;
        this.f8773b = i7;
    }

    @Override // com.google.android.gms.internal.ads.Fp
    public final void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        bundle.putInt("sessions_without_flags", this.f8772a);
        bundle.putInt("crashes_without_flags", this.f8773b);
        C0035p c0035p = C0035p.f435f;
        if (B1.r.f441d.f444c.f14216t) {
            bundle.putBoolean("did_reset", true);
        }
    }
}
