package com.luutinhit.launcher6;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.animation.Interpolator;

/* renamed from: com.luutinhit.launcher6.f0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1571f0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C1632o0 f18232k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Interpolator f18233l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Interpolator f18234m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ float f18235n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ float f18236o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ float f18237p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ float f18238q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ float f18239r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ float f18240s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ float f18241t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Rect f18242u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ Rect f18243v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ DragLayer f18244w;

    public C1571f0(DragLayer dragLayer, C1632o0 c1632o0, Interpolator interpolator, Interpolator interpolator2, float f6, float f7, float f8, float f9, float f10, float f11, float f12, Rect rect, Rect rect2) {
        this.f18244w = dragLayer;
        this.f18232k = c1632o0;
        this.f18233l = interpolator;
        this.f18234m = interpolator2;
        this.f18235n = f6;
        this.f18236o = f7;
        this.f18237p = f8;
        this.f18238q = f9;
        this.f18239r = f10;
        this.f18240s = f11;
        this.f18241t = f12;
        this.f18242u = rect;
        this.f18243v = rect2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float interpolation;
        float interpolation2;
        int scaleX;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        C1632o0 c1632o0 = this.f18232k;
        int measuredWidth = c1632o0.getMeasuredWidth();
        int measuredHeight = c1632o0.getMeasuredHeight();
        Interpolator interpolator = this.f18233l;
        if (interpolator == null) {
            interpolation = floatValue;
        } else {
            interpolation = interpolator.getInterpolation(floatValue);
        }
        Interpolator interpolator2 = this.f18234m;
        if (interpolator2 == null) {
            interpolation2 = floatValue;
        } else {
            interpolation2 = interpolator2.getInterpolation(floatValue);
        }
        float f6 = this.f18235n;
        float f7 = this.f18236o;
        float f8 = f6 * f7;
        float f9 = this.f18237p * f7;
        float f10 = 1.0f - floatValue;
        float f11 = (f8 * f10) + (this.f18238q * floatValue);
        float f12 = (f10 * f9) + (this.f18239r * floatValue);
        float a6 = w3.a0.a(1.0f, interpolation, this.f18241t, this.f18240s * interpolation);
        Rect rect = this.f18242u;
        float f13 = (((f9 - 1.0f) * measuredHeight) / 2.0f) + rect.top;
        Rect rect2 = this.f18243v;
        int round = (int) ((((f8 - 1.0f) * measuredWidth) / 2.0f) + rect.left + Math.round((rect2.left - r4) * interpolation2));
        int round2 = (int) (f13 + Math.round((rect2.top - f13) * interpolation2));
        DragLayer dragLayer = this.f18244w;
        View view = dragLayer.mAnchorView;
        if (view == null) {
            scaleX = 0;
        } else {
            scaleX = (int) (view.getScaleX() * (dragLayer.mAnchorViewInitialScrollX - dragLayer.mAnchorView.getScrollX()));
        }
        int scrollX = (round - dragLayer.mDropView.getScrollX()) + scaleX;
        int scrollY = round2 - dragLayer.mDropView.getScrollY();
        dragLayer.mDropView.setTranslationX(scrollX);
        dragLayer.mDropView.setTranslationY(scrollY);
        dragLayer.mDropView.setScaleX(f11);
        dragLayer.mDropView.setScaleY(f12);
        dragLayer.mDropView.setAlpha(a6);
    }
}
