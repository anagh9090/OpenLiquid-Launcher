package com.luutinhit.launcher6.leftpage.widgets;

import O.InterfaceC0084q;
import android.view.KeyEvent;
import android.view.View;
import com.luutinhit.launcherios.themestudio.PopularThemesActivity;

/* loaded from: classes.dex */
public final /* synthetic */ class p0 implements InterfaceC0084q {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f18941k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f18942l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ KeyEvent.Callback f18943m;

    public /* synthetic */ p0(KeyEvent.Callback callback, int i6, int i7) {
        this.f18943m = callback;
        this.f18941k = i6;
        this.f18942l = i7;
    }

    @Override // O.InterfaceC0084q
    public O.p0 j(View view, O.p0 p0Var) {
        int i6 = PopularThemesActivity.f20371k0;
        PopularThemesActivity popularThemesActivity = (PopularThemesActivity) this.f18943m;
        H.b f6 = p0Var.f2283a.f(647);
        int i7 = f6.f1412b;
        popularThemesActivity.f20393b0 = i7;
        popularThemesActivity.f20392a0 = f6.f1414d;
        View view2 = popularThemesActivity.f20381P;
        int i8 = this.f18941k;
        view2.setPadding(f6.f1411a + i8, i7, i8 + f6.f1413c, this.f18942l);
        popularThemesActivity.I();
        return p0Var;
    }
}
