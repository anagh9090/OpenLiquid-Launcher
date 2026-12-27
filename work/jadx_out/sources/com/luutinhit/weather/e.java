package com.luutinhit.weather;

import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import androidx.constraintlayout.utils.widget.ImageFilterView;

/* loaded from: classes.dex */
public final class e implements Animation.AnimationListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ ImageFilterView f20874k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ TranslateAnimation f20875l;

    public e(ImageFilterView imageFilterView, TranslateAnimation translateAnimation) {
        this.f20874k = imageFilterView;
        this.f20875l = translateAnimation;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.f20874k.startAnimation(this.f20875l);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
