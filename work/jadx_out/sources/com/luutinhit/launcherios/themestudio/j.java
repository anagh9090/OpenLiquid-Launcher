package com.luutinhit.launcherios.themestudio;

import O.InterfaceC0084q;
import O.p0;
import android.view.View;

/* loaded from: classes.dex */
public final /* synthetic */ class j implements InterfaceC0084q, G0.j {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f20484k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f20485l;

    public /* synthetic */ j(int i6, int i7) {
        this.f20484k = i6;
        this.f20485l = i7;
    }

    @Override // O.InterfaceC0084q
    public p0 j(View view, p0 p0Var) {
        int i6 = ThemeStudioActivity.f20401L0;
        H.b f6 = p0Var.f2283a.f(519);
        view.setPadding(this.f20484k + f6.f1411a, f6.f1412b, this.f20485l + f6.f1413c, f6.f1414d);
        return p0Var;
    }
}
