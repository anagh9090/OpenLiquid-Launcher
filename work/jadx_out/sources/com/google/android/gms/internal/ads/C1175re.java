package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.re, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1175re extends AbstractC1088pe {
    @Override // com.google.android.gms.internal.ads.AbstractC1088pe
    public final void j() {
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1088pe
    public final boolean q(String str) {
        String a6 = E1.f.a(str, "MD5");
        InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) this.f13556m.get();
        if (interfaceC0306Ie != null && a6 != null) {
            interfaceC0306Ie.y0(a6, this);
        }
        E1.k.h("VideoStreamNoopCache is doing nothing.");
        l(str, a6, "noop", "Noop cache is a noop.");
        return false;
    }
}
