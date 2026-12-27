package com.google.android.gms.internal.ads;

import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes.dex */
public final class Kv extends Bv {

    /* renamed from: z, reason: collision with root package name */
    public Jv f9115z;

    @Override // com.google.android.gms.internal.ads.AbstractC1368vv
    public final void j() {
        Jv jv = this.f9115z;
        if (jv != null) {
            jv.g();
        }
    }

    @Override // com.google.android.gms.internal.ads.Bv
    public final void t(int i6, Object obj) {
    }

    @Override // com.google.android.gms.internal.ads.Bv
    public final void u() {
        Jv jv = this.f9115z;
        if (jv != null) {
            try {
                jv.f8960m.execute(jv);
            } catch (RejectedExecutionException e) {
                jv.f8961n.g(e);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Bv
    public final void w(int i6) {
        this.f7420v = null;
        if (i6 == 1) {
            this.f9115z = null;
        }
    }
}
