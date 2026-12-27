package com.luutinhit.launcher6;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* renamed from: com.luutinhit.launcher6.h2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC1581h2 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f18306k;

    public ViewTreeObserverOnGlobalLayoutListenerC1581h2(ViewGroup viewGroup) {
        this.f18306k = viewGroup;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ObjectAnimator c6;
        ViewGroup viewGroup = this.f18306k;
        viewGroup.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        if ("crop_bg_top_and_sides".equals(viewGroup.getTag())) {
            viewGroup.setTranslationY(-viewGroup.getMeasuredHeight());
            c6 = S1.a(viewGroup, "translationY", 0.0f);
        } else {
            viewGroup.setScaleX(0.0f);
            viewGroup.setScaleY(0.0f);
            c6 = S1.c(viewGroup, PropertyValuesHolder.ofFloat("scaleX", 1.0f), PropertyValuesHolder.ofFloat("scaleY", 1.0f));
        }
        c6.setDuration(250L);
        c6.setInterpolator(new G2());
        c6.start();
    }
}
