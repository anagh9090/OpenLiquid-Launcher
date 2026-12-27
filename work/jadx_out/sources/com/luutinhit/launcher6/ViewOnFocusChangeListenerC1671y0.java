package com.luutinhit.launcher6;

import android.view.View;

/* renamed from: com.luutinhit.launcher6.y0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnFocusChangeListenerC1671y0 implements View.OnFocusChangeListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ FocusIndicatorView f19629k;

    public ViewOnFocusChangeListenerC1671y0(FocusIndicatorView focusIndicatorView) {
        this.f19629k = focusIndicatorView;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z5) {
        if (z5) {
            int i6 = FocusIndicatorView.f16820s;
            FocusIndicatorView focusIndicatorView = this.f19629k;
            focusIndicatorView.c();
            focusIndicatorView.setAlpha(0.0f);
        }
    }
}
