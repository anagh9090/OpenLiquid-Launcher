package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;

/* renamed from: com.google.android.gms.internal.ads.if, reason: invalid class name */
/* loaded from: classes.dex */
public final class Cif implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12510a;

    /* renamed from: b, reason: collision with root package name */
    public final C0651ff f12511b;

    public /* synthetic */ Cif(C0651ff c0651ff, int i6) {
        this.f12510a = i6;
        this.f12511b = c0651ff;
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f12510a) {
            case 0:
                WeakReference weakReference = this.f12511b.f12128d;
                Ct.C(weakReference);
                return weakReference;
            case 1:
                return new C0533cs(this.f12511b.f12126b, 2);
            case 2:
                C0651ff c0651ff = this.f12511b;
                return new A1.h(c0651ff.f12126b, c0651ff.f12125a);
            case 3:
                C0651ff c0651ff2 = this.f12511b;
                String w5 = A1.r.f67A.f70c.w(c0651ff2.f12126b, c0651ff2.f12125a.f1050k);
                Ct.C(w5);
                return w5;
            default:
                return Long.valueOf(this.f12511b.f12127c);
        }
    }
}
