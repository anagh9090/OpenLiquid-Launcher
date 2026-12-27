package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class Wg implements Un {

    /* renamed from: a, reason: collision with root package name */
    public final List f10838a;

    public Wg(List list) {
        this.f10838a = list;
    }

    @Override // com.google.android.gms.internal.ads.Un
    public final void s() {
        for (W2.a aVar : this.f10838a) {
            C0515ca c0515ca = new C0515ca(22);
            aVar.a(new Rv(0, aVar, c0515ca), Lv.f9260k);
        }
    }

    public Wg(Sg sg) {
        this.f10838a = Collections.singletonList(At.Q(sg));
    }
}
