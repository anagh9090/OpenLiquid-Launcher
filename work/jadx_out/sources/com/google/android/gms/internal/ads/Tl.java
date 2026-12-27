package com.google.android.gms.internal.ads;

import u1.C2153i;

/* loaded from: classes.dex */
public final class Tl extends F1.b {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f10326c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f10327d;
    public final /* synthetic */ Vl e;

    public Tl(Vl vl, String str, String str2) {
        this.f10326c = str;
        this.f10327d = str2;
        this.e = vl;
    }

    @Override // u1.p
    public final void c(C2153i c2153i) {
        this.e.L3(Vl.K3(c2153i), this.f10327d);
    }

    @Override // u1.p
    public final /* bridge */ /* synthetic */ void f(Object obj) {
        String str = this.f10326c;
        String str2 = this.f10327d;
        this.e.G3(str, (F1.a) obj, str2);
    }
}
