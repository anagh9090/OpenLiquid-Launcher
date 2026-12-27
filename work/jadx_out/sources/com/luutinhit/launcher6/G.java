package com.luutinhit.launcher6;

import android.animation.ValueAnimator;
import android.view.View;

/* loaded from: classes.dex */
public final class G implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f16921k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ L f16922l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f16923m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f16924n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f16925o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f16926p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ View f16927q;

    public /* synthetic */ G(L l2, int i6, int i7, int i8, int i9, View view, int i10) {
        this.f16921k = i10;
        this.f16922l = l2;
        this.f16923m = i6;
        this.f16924n = i7;
        this.f16925o = i8;
        this.f16926p = i9;
        this.f16927q = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f16921k) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f6 = 1.0f - floatValue;
                L l2 = this.f16922l;
                l2.f17107k = (int) ((this.f16924n * floatValue) + (this.f16923m * f6));
                l2.f17108l = (int) ((floatValue * this.f16926p) + (f6 * this.f16925o));
                this.f16927q.requestLayout();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f7 = 1.0f - floatValue2;
                L l5 = this.f16922l;
                l5.f17107k = (int) ((this.f16924n * floatValue2) + (this.f16923m * f7));
                l5.f17108l = (int) ((floatValue2 * this.f16926p) + (f7 * this.f16925o));
                this.f16927q.requestLayout();
                return;
        }
    }
}
