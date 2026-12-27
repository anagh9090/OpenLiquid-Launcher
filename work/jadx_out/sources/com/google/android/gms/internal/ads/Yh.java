package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.Set;

/* loaded from: classes.dex */
public final class Yh extends AbstractC1429xB implements InterfaceC0638f9 {

    /* renamed from: m, reason: collision with root package name */
    public final Bundle f11060m;

    public Yh(Set set) {
        super(set);
        this.f11060m = new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0638f9
    public final synchronized void K(String str, Bundle bundle) {
        this.f11060m.putAll(bundle);
        g1(new Rh(6));
    }
}
