package com.google.android.gms.internal.ads;

import u1.AbstractC2145a;
import u1.C2150f;
import u1.C2153i;

/* loaded from: classes.dex */
public final class Sl extends AbstractC2145a {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f10230k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C2150f f10231l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f10232m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Vl f10233n;

    public Sl(Vl vl, String str, C2150f c2150f, String str2) {
        this.f10230k = str;
        this.f10231l = c2150f;
        this.f10232m = str2;
        this.f10233n = vl;
    }

    @Override // u1.AbstractC2145a
    public final void b(C2153i c2153i) {
        this.f10233n.L3(Vl.K3(c2153i), this.f10232m);
    }

    @Override // u1.AbstractC2145a
    public final void f() {
        this.f10233n.G3(this.f10230k, this.f10231l, this.f10232m);
    }
}
