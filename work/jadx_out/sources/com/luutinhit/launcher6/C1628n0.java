package com.luutinhit.launcher6;

import android.animation.ValueAnimator;

/* renamed from: com.luutinhit.launcher6.n0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1628n0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ float f19012k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ float f19013l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C1632o0 f19014m;

    public C1628n0(C1632o0 c1632o0, float f6, float f7) {
        this.f19014m = c1632o0;
        this.f19012k = f6;
        this.f19013l = f7;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        C1632o0 c1632o0 = this.f19014m;
        float f6 = c1632o0.f19041t;
        float f7 = c1632o0.f19042u;
        float f8 = (int) (-f6);
        c1632o0.f19041t = f6 + f8;
        float f9 = (int) (-f7);
        c1632o0.f19042u = f7 + f9;
        float f10 = this.f19013l;
        float f11 = this.f19012k;
        c1632o0.setScaleX(((f10 - f11) * floatValue) + f11);
        c1632o0.setScaleY(((f10 - f11) * floatValue) + f11);
        int i6 = C1632o0.f19020L;
        if (c1632o0.getParent() == null) {
            valueAnimator.cancel();
        } else {
            c1632o0.setTranslationX(c1632o0.getTranslationX() + f8);
            c1632o0.setTranslationY(c1632o0.getTranslationY() + f9);
        }
    }
}
