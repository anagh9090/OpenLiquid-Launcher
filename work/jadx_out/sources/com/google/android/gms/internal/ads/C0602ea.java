package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.ea, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0602ea implements InterfaceC0271Dd {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f12015k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0646fa f12016l;

    public /* synthetic */ C0602ea(C0646fa c0646fa, int i6) {
        this.f12015k = i6;
        this.f12016l = c0646fa;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0271Dd, com.google.android.gms.internal.ads.InterfaceC0881kr
    /* renamed from: b */
    public final void mo3b() {
        switch (this.f12015k) {
            case 0:
                this.f12016l.f12119n.o();
                return;
            default:
                com.google.android.gms.ads.internal.util.E.k("Rejecting reference for JS Engine.");
                boolean booleanValue = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.S6)).booleanValue();
                C0646fa c0646fa = this.f12016l;
                if (booleanValue) {
                    c0646fa.j("SdkJavascriptFactory.createNewReference.FailureCallback", new IllegalStateException("Unable to create JS engine reference."));
                    return;
                } else {
                    c0646fa.i();
                    return;
                }
        }
    }
}
