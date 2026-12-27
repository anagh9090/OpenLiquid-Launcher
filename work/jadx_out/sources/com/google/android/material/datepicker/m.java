package com.google.android.material.datepicker;

import O.InterfaceC0084q;
import O.p0;
import android.view.View;

/* loaded from: classes.dex */
public final class m implements InterfaceC0084q {

    /* renamed from: k, reason: collision with root package name */
    public final View f16200k;

    /* renamed from: l, reason: collision with root package name */
    public int f16201l;

    /* renamed from: m, reason: collision with root package name */
    public int f16202m;

    public m(View view) {
        this.f16200k = view;
    }

    @Override // O.InterfaceC0084q
    public p0 j(View view, p0 p0Var) {
        int i6 = p0Var.f2283a.f(519).f1412b;
        View view2 = this.f16200k;
        int i7 = this.f16201l;
        if (i7 >= 0) {
            view2.getLayoutParams().height = i7 + i6;
            view2.setLayoutParams(view2.getLayoutParams());
        }
        view2.setPadding(view2.getPaddingLeft(), this.f16202m + i6, view2.getPaddingRight(), view2.getPaddingBottom());
        return p0Var;
    }

    public m(View view, int i6, int i7) {
        this.f16201l = i6;
        this.f16200k = view;
        this.f16202m = i7;
    }
}
