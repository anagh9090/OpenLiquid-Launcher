package com.luutinhit.launcher6;

import android.animation.ValueAnimator;
import android.view.View;

/* loaded from: classes.dex */
public final /* synthetic */ class C2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f16622k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f16623l;

    public /* synthetic */ C2(int i6, Object obj) {
        this.f16622k = i6;
        this.f16623l = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f16622k) {
            case 0:
                D2 d22 = (D2) this.f16623l;
                if (d22.f16680b != null && d22.f16693q) {
                    float animatedFraction = 1.0f - valueAnimator.getAnimatedFraction();
                    float f6 = animatedFraction * animatedFraction * animatedFraction;
                    float f7 = d22.f16695s;
                    float a6 = w3.a0.a(d22.f16699w, f7, f6, f7);
                    float f8 = d22.f16696t;
                    float a7 = w3.a0.a(d22.f16700x, f8, f6, f8);
                    float f9 = d22.f16697u;
                    float a8 = w3.a0.a(d22.f16701y, f9, f6, f9);
                    float f10 = d22.f16698v;
                    float a9 = w3.a0.a(d22.f16702z, f10, f6, f10);
                    float f11 = (f6 - 0.18f) / 0.42f;
                    float f12 = 0.0f;
                    if (f11 > 0.0f) {
                        f12 = Math.min(1.0f, f11);
                    }
                    float f13 = f12 * f12;
                    d22.f16680b.updateFrame(a6, a7, a8, a9, (3.0f - (f12 * 2.0f)) * f13 * 0.8f, (f6 * 0.42f) + 1.0f);
                    return;
                }
                return;
            default:
                V2 v22 = (V2) this.f16623l;
                v22.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i6 = 0; i6 < v22.f17396H; i6++) {
                    View view = v22.f17390B[i6];
                    if (view != null) {
                        float f14 = v22.f17394F[i6];
                        if (floatValue > f14) {
                            float f15 = (floatValue - f14) / 0.7580645f;
                            if (f15 >= 1.0f) {
                                if (view.getAlpha() != 1.0f) {
                                    view.setAlpha(1.0f);
                                }
                                if (view.getTranslationX() != 0.0f) {
                                    view.setTranslationX(0.0f);
                                }
                                if (view.getTranslationY() != 0.0f) {
                                    view.setTranslationY(0.0f);
                                }
                                if (view.getScaleX() != 1.0f) {
                                    view.setScaleX(1.0f);
                                }
                                if (view.getScaleY() != 1.0f) {
                                    view.setScaleY(1.0f);
                                }
                            } else {
                                float interpolation = 1.0f - V2.f17388N.getInterpolation(f15);
                                view.setTranslationX(v22.f17391C[i6] * interpolation);
                                view.setTranslationY(v22.f17392D[i6] * interpolation);
                                float f16 = ((v22.f17393E[i6] - 1.0f) * interpolation) + 1.0f;
                                view.setScaleX(f16);
                                view.setScaleY(f16);
                                float min = Math.min(1.0f, f15 * 1.85f);
                                view.setAlpha((3.0f - (min * 2.0f)) * min * min);
                            }
                        }
                    }
                }
                return;
        }
    }
}
