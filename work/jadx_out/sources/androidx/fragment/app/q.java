package androidx.fragment.app;

import O.ViewTreeObserverOnPreDrawListenerC0085s;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;

/* loaded from: classes.dex */
public final class q extends AnimationSet implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final ViewGroup f6218k;

    /* renamed from: l, reason: collision with root package name */
    public final View f6219l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6220m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f6221n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f6222o;

    public q(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.f6222o = true;
        this.f6218k = viewGroup;
        this.f6219l = view;
        addAnimation(animation);
        viewGroup.post(this);
    }

    @Override // android.view.animation.AnimationSet, android.view.animation.Animation
    public final boolean getTransformation(long j6, Transformation transformation) {
        this.f6222o = true;
        if (this.f6220m) {
            return !this.f6221n;
        }
        if (!super.getTransformation(j6, transformation)) {
            this.f6220m = true;
            ViewTreeObserverOnPreDrawListenerC0085s.a(this.f6218k, this);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z5 = this.f6220m;
        ViewGroup viewGroup = this.f6218k;
        if (!z5 && this.f6222o) {
            this.f6222o = false;
            viewGroup.post(this);
        } else {
            viewGroup.endViewTransition(this.f6219l);
            this.f6221n = true;
        }
    }

    @Override // android.view.animation.Animation
    public final boolean getTransformation(long j6, Transformation transformation, float f6) {
        this.f6222o = true;
        if (this.f6220m) {
            return !this.f6221n;
        }
        if (!super.getTransformation(j6, transformation, f6)) {
            this.f6220m = true;
            ViewTreeObserverOnPreDrawListenerC0085s.a(this.f6218k, this);
        }
        return true;
    }
}
