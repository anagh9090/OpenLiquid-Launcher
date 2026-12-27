package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.hk, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0744hk implements Gv {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12384a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1500yv f12385b;

    public /* synthetic */ C0744hk(C1500yv c1500yv, int i6) {
        this.f12384a = i6;
        this.f12385b = c1500yv;
    }

    @Override // com.google.android.gms.internal.ads.Gv
    public final W2.a k(Object obj) {
        InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) obj;
        switch (this.f12384a) {
            case 0:
                if (interfaceC0306Ie != null && interfaceC0306Ie.u() != null) {
                    return this.f12385b;
                }
                throw new Xl(1, "Retrieve video view in html5 ad response failed.");
            default:
                if (interfaceC0306Ie != null) {
                    return this.f12385b;
                }
                throw new Xl(1, "Retrieve Web View from image ad response failed.");
        }
    }
}
