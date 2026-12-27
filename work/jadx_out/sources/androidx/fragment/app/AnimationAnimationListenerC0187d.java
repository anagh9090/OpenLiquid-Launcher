package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;

/* renamed from: androidx.fragment.app.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class AnimationAnimationListenerC0187d implements Animation.AnimationListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f6129k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ View f6130l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C0188e f6131m;

    public AnimationAnimationListenerC0187d(ViewGroup viewGroup, View view, C0188e c0188e) {
        this.f6129k = viewGroup;
        this.f6130l = view;
        this.f6131m = c0188e;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.f6129k.post(new A3.h(23, this));
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
