package com.luutinhit.launcher6;

import android.animation.ValueAnimator;
import t3.C2133c;

/* renamed from: com.luutinhit.launcher6.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1639q implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f19073k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ float f19074l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ float f19075m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f19076n;

    public /* synthetic */ C1639q(Object obj, float f6, float f7, int i6) {
        this.f19073k = i6;
        this.f19076n = obj;
        this.f19074l = f6;
        this.f19075m = f7;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f19073k) {
            case 0:
                BlurScreenLayout blurScreenLayout = (BlurScreenLayout) this.f19076n;
                if (blurScreenLayout.f16542R == valueAnimator && blurScreenLayout.f16536L) {
                    blurScreenLayout.g((valueAnimator.getAnimatedFraction() * this.f19075m) + this.f19074l);
                    return;
                }
                return;
            case 1:
                H0 h02 = (H0) this.f19076n;
                if (!h02.f16959L && h02.f16951H == valueAnimator) {
                    h02.a((valueAnimator.getAnimatedFraction() * this.f19075m) + this.f19074l);
                    return;
                }
                return;
            default:
                C2133c c2133c = (C2133c) this.f19076n;
                if (!c2133c.f24136k && c2133c.g == valueAnimator) {
                    c2133c.c((valueAnimator.getAnimatedFraction() * this.f19075m) + this.f19074l);
                    return;
                }
                return;
        }
    }
}
