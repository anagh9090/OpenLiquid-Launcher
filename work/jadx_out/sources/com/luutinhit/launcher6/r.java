package com.luutinhit.launcher6;

import android.animation.ValueAnimator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
public final /* synthetic */ class r implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f19092k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ float f19093l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f19094m;

    public /* synthetic */ r(FrameLayout frameLayout, float f6, int i6) {
        this.f19092k = i6;
        this.f19094m = frameLayout;
        this.f19093l = f6;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f6 = this.f19093l;
        FrameLayout frameLayout = this.f19094m;
        switch (this.f19092k) {
            case 0:
                BlurScreenLayout blurScreenLayout = (BlurScreenLayout) frameLayout;
                if (blurScreenLayout.f16542R == valueAnimator && blurScreenLayout.f16536L) {
                    blurScreenLayout.g((1.0f - valueAnimator.getAnimatedFraction()) * f6);
                    return;
                }
                return;
            default:
                PathInterpolator pathInterpolator = Hotseat.f17031i1;
                Hotseat hotseat = (Hotseat) frameLayout;
                hotseat.getClass();
                hotseat.setTranslationY((1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue()) * f6);
                float min = Math.min(1.0f, valueAnimator.getAnimatedFraction() * 1.85f);
                hotseat.setAlpha((3.0f - (min * 2.0f)) * min * min);
                return;
        }
    }
}
