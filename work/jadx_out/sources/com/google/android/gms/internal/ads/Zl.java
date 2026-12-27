package com.google.android.gms.internal.ads;

import B1.C0031n;
import android.os.Bundle;

/* loaded from: classes.dex */
public final /* synthetic */ class Zl implements Gv {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11219a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0910lc f11220b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f11221c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f11222d;

    public /* synthetic */ Zl(Object obj, C0910lc c0910lc, int i6, int i7) {
        this.f11219a = i7;
        this.f11222d = obj;
        this.f11220b = c0910lc;
        this.f11221c = i6;
    }

    @Override // com.google.android.gms.internal.ads.Gv
    public final W2.a k(Object obj) {
        Bundle bundle;
        Bundle bundle2;
        switch (this.f11219a) {
            case 0:
                C0431ad c0431ad = (C0431ad) this.f11222d;
                C0910lc c0910lc = this.f11220b;
                if (c0910lc != null && (bundle = c0910lc.f12942w) != null) {
                    bundle.putBoolean("ls", true);
                }
                return At.Z(((Am) ((InterfaceC1342vC) c0431ad.f11335o).e()).H3(c0910lc, this.f11221c), new Yl(c0910lc, 0), (C0250Ad) c0431ad.f11333m);
            default:
                C0031n c0031n = (C0031n) this.f11222d;
                C0910lc c0910lc2 = this.f11220b;
                if (c0910lc2 != null && (bundle2 = c0910lc2.f12942w) != null) {
                    bundle2.putBoolean("ls", true);
                }
                return At.Z(((Am) ((InterfaceC1342vC) c0031n.f433p).e()).I3(c0910lc2, this.f11221c), new Yl(c0910lc2, 1), (C0250Ad) c0031n.f430m);
        }
    }
}
