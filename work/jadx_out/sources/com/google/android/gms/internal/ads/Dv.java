package com.google.android.gms.internal.ads;

import java.util.Set;

/* loaded from: classes.dex */
public final class Dv extends Ct {
    @Override // com.google.android.gms.internal.ads.Ct
    public final void B(Bv bv, Set set) {
        synchronized (bv) {
            if (bv.f7939r == null) {
                bv.f7939r = set;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Ct
    public final int c(Bv bv) {
        int i6;
        synchronized (bv) {
            i6 = bv.f7940s - 1;
            bv.f7940s = i6;
        }
        return i6;
    }
}
