package com.luutinhit.launcher6;

import android.animation.ValueAnimator;

/* loaded from: classes.dex */
public final class K0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f17084k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ float f17085l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ N0 f17086m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ float f17087n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ float f17088o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ FolderIcon f17089p;

    public K0(FolderIcon folderIcon, boolean z5, float f6, N0 n02, float f7, float f8) {
        this.f17089p = folderIcon;
        this.f17084k = z5;
        this.f17085l = f6;
        this.f17086m = n02;
        this.f17087n = f7;
        this.f17088o = f8;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        boolean z5 = this.f17084k;
        FolderIcon folderIcon = this.f17089p;
        if (z5) {
            floatValue = 1.0f - floatValue;
            folderIcon.f16892W0.getIconView().setAlpha(floatValue);
        }
        N0 n02 = folderIcon.f16902g1;
        N0 n03 = this.f17086m;
        float f6 = n03.f17186a;
        float f7 = this.f17085l;
        n02.f17186a = w3.a0.a(f6, f7, floatValue, f7);
        float f8 = n03.f17187b;
        float f9 = this.f17087n;
        n02.f17187b = w3.a0.a(f8, f9, floatValue, f9);
        float f10 = n03.f17188c;
        float f11 = this.f17088o;
        n02.f17188c = w3.a0.a(f10, f11, floatValue, f11);
        folderIcon.postInvalidateOnAnimation();
    }
}
